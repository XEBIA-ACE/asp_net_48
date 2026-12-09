package com.catalog.browsing;

import com.catalog.browsing.application.port.CatalogCache;
import com.catalog.browsing.infrastructure.client.CanonicalCatalogResponse;
import com.catalog.browsing.infrastructure.client.CanonicalProductDto;
import com.catalog.browsing.infrastructure.client.CatalogDataSourceClient;
import com.catalog.browsing.presentation.exception.CatalogAccessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.reset;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CatalogBrowsingControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CatalogCache catalogCache;

    @SpyBean
    private CatalogDataSourceClient dataSourceClient;

    @BeforeEach
    void setUp() {
        catalogCache.invalidateDefaultLists();
        catalogCache.invalidateCategories();
        reset(dataSourceClient);
    }

    @Test
    void getDefaultProductsReturns200WithDtoAndCachingHeaders() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/catalog/v1/products/default"))
                .andExpect(status().isOk())
                .andExpect(header().exists(HttpHeaders.ETAG))
                .andExpect(header().string(HttpHeaders.CACHE_CONTROL, containsString("public")))
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.totalItems").value(3))
                .andExpect(jsonPath("$.totalPages").value(1))
                .andExpect(jsonPath("$.empty").value(false))
                .andExpect(jsonPath("$.items", hasSize(3)))
                .andExpect(jsonPath("$.items[0].id").value("prod-1001"))
                .andExpect(jsonPath("$.items[0].name").value("Wireless Noise-Cancelling Headphones"))
                .andExpect(jsonPath("$.items[0].price.amount").value(199.99))
                .andExpect(jsonPath("$.items[0].price.currency").value("USD"))
                .andExpect(jsonPath("$.items[0].availability.status").value("IN_STOCK"))
                .andExpect(jsonPath("$.items[0].availability.inStock").value(true))
                .andReturn();

        String etag = result.getResponse().getHeader(HttpHeaders.ETAG);

        mockMvc.perform(get("/api/catalog/v1/products/default")
                        .header(HttpHeaders.IF_NONE_MATCH, etag))
                .andExpect(status().isNotModified())
                .andExpect(header().string(HttpHeaders.ETAG, etag))
                .andExpect(header().string(HttpHeaders.CACHE_CONTROL, containsString("public")));
    }

    @Test
    void getDefaultProductsWithZeroProductsReturns200AndEmptyTrue() throws Exception {
        doReturn(new CanonicalCatalogResponse(List.of(), 0))
                .when(dataSourceClient).fetchDefaultProducts(any());

        mockMvc.perform(get("/api/catalog/v1/products/default"))
                .andExpect(status().isOk())
                .andExpect(header().exists(HttpHeaders.ETAG))
                .andExpect(header().exists(HttpHeaders.CACHE_CONTROL))
                .andExpect(jsonPath("$.items", hasSize(0)))
                .andExpect(jsonPath("$.totalItems").value(0))
                .andExpect(jsonPath("$.totalPages").value(0))
                .andExpect(jsonPath("$.empty").value(true));
    }

    @Test
    void getDefaultProductsHandlesPartialDataGracefullyWith200() throws Exception {
        List<CanonicalProductDto> partialItems = List.of(
                new CanonicalProductDto(
                        "prod-valid",
                        "Valid Product",
                        "not-a-valid-url",
                        null,
                        "Has malformed image URL which should be omitted.",
                        new BigDecimal("49.99"),
                        "USD",
                        "IN_STOCK"
                ),
                new CanonicalProductDto(
                        "prod-invalid",
                        "   ",
                        null,
                        null,
                        "Missing name, should be filtered out.",
                        null,
                        null,
                        null
                )
        );
        doReturn(new CanonicalCatalogResponse(partialItems, 2))
                .when(dataSourceClient).fetchDefaultProducts(any());

        mockMvc.perform(get("/api/catalog/v1/products/default"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items", hasSize(1)))
                .andExpect(jsonPath("$.items[0].id").value("prod-valid"))
                .andExpect(jsonPath("$.items[0].name").value("Valid Product"))
                .andExpect(jsonPath("$.items[0].imageUrl").doesNotExist());
    }

    @Test
    void getDefaultProductsWithInvalidPaginationReturns400WithErrorDetails() throws Exception {
        mockMvc.perform(get("/api/catalog/v1/products/default")
                        .param("page", "0")
                        .param("size", "101"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.timestamp", notNullValue()))
                .andExpect(jsonPath("$.requestId", notNullValue()))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                .andExpect(jsonPath("$.details", hasSize(2)))
                .andExpect(jsonPath("$.details[0].field").value("page"))
                .andExpect(jsonPath("$.details[1].field").value("size"));
    }

    @Test
    void getDefaultProductsWithNonNumericPageReturns400() throws Exception {
        mockMvc.perform(get("/api/catalog/v1/products/default")
                        .param("page", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                .andExpect(jsonPath("$.details[0].field").value("page"));
    }

    @Test
    void getDefaultProductsWhenUpstreamUnavailableReturns503() throws Exception {
        doThrow(new CatalogAccessException("SERVICE_UNAVAILABLE", "Upstream down", true, null))
                .when(dataSourceClient).fetchDefaultProducts(any());

        mockMvc.perform(get("/api/catalog/v1/products/default"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value(503))
                .andExpect(jsonPath("$.error").value("SERVICE_UNAVAILABLE"))
                .andExpect(jsonPath("$.timestamp", notNullValue()))
                .andExpect(jsonPath("$.requestId", notNullValue()));
    }

    @Test
    void getCategoriesReturns200WithCachingHeadersAndSupportsConditionalGet() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/catalog/v1/categories"))
                .andExpect(status().isOk())
                .andExpect(header().exists(HttpHeaders.ETAG))
                .andExpect(header().string(HttpHeaders.CACHE_CONTROL, containsString("public")))
                .andExpect(jsonPath("$.items", hasSize(3)))
                .andExpect(jsonPath("$.totalItems").value(3))
                .andExpect(jsonPath("$.empty").value(false))
                .andExpect(jsonPath("$.items[0].id").value("cat-electronics"))
                .andReturn();

        String etag = result.getResponse().getHeader(HttpHeaders.ETAG);

        mockMvc.perform(get("/api/catalog/v1/categories")
                        .header(HttpHeaders.IF_NONE_MATCH, etag))
                .andExpect(status().isNotModified())
                .andExpect(header().string(HttpHeaders.ETAG, etag));
    }

    @Test
    void getHealthReturns200WithStatusUp() throws Exception {
        mockMvc.perform(get("/api/catalog/v1/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.timestamp", notNullValue()))
                .andExpect(jsonPath("$.components.application").value("UP"));
    }

    @Test
    void getInfoReturns200WithServiceMetadata() throws Exception {
        mockMvc.perform(get("/api/catalog/v1/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.serviceId").value("SVC-001"))
                .andExpect(jsonPath("$.serviceName").value("Catalog Browsing Service"))
                .andExpect(jsonPath("$.version").value("1.0.0"));
    }
}
