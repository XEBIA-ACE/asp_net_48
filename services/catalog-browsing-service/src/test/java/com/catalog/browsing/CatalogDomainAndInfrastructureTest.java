package com.catalog.browsing;

import com.catalog.browsing.application.model.ProductListReadModel;
import com.catalog.browsing.domain.model.AvailabilityStatus;
import com.catalog.browsing.domain.model.ImageUrl;
import com.catalog.browsing.domain.model.Money;
import com.catalog.browsing.domain.model.Product;
import com.catalog.browsing.domain.model.ProductId;
import com.catalog.browsing.domain.model.ProductList;
import com.catalog.browsing.domain.model.ProductName;
import com.catalog.browsing.infrastructure.cache.InMemoryCatalogCacheAdapter;
import com.catalog.browsing.infrastructure.config.CacheProperties;
import com.catalog.browsing.infrastructure.config.DatabaseConnectionHelper;
import com.catalog.browsing.infrastructure.config.DatabaseProperties;
import com.catalog.browsing.presentation.dto.ErrorResponse;
import com.catalog.browsing.presentation.exception.RateLimitExceededException;
import com.catalog.browsing.presentation.exception.RestExceptionHandler;
import com.catalog.browsing.presentation.exception.UnauthorizedCatalogAccessException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CatalogDomainAndInfrastructureTest {

    @Test
    void productListFiltersRenderableItemsAndReportsEmptyState() {
        Product renderable = new Product(
                new ProductId("p-1"),
                new ProductName("Item 1"),
                new ImageUrl("https://cdn.example.invalid/p1.png"),
                null,
                "Desc",
                new Money(new BigDecimal("10.00"), "USD"),
                new AvailabilityStatus("IN_STOCK"),
                true
        );
        Product hidden = new Product(
                new ProductId("p-2"),
                new ProductName("Hidden Item"),
                null,
                null,
                null,
                null,
                null,
                false
        );

        ProductList list = new ProductList(List.of(renderable, hidden), 2);
        assertThat(list.hasProducts()).isTrue();
        assertThat(list.renderableItems()).containsExactly(renderable);
        assertThat(ProductList.empty().hasProducts()).isFalse();
    }

    @Test
    void inMemoryCacheStoresRetrievesAndInvalidatesDefaultLists() {
        CacheProperties props = new CacheProperties();
        props.setTtlSeconds(60);
        InMemoryCatalogCacheAdapter cache = new InMemoryCatalogCacheAdapter(props);

        ProductListReadModel model = ProductListReadModel.empty();
        cache.putDefaultList("key-1", model);
        assertThat(cache.getDefaultList("key-1")).contains(model);

        cache.invalidateDefaultLists();
        assertThat(cache.getDefaultList("key-1")).isEmpty();
    }

    @Test
    void databaseConnectionHelperIsUnconfiguredByDefaultWithoutHardcodedUrl() {
        DatabaseProperties props = new DatabaseProperties();
        DatabaseConnectionHelper helper = new DatabaseConnectionHelper(props);

        assertThat(helper.isConfigured()).isFalse();
        assertThat(helper.getDataSource()).isEmpty();
    }

    @Test
    void restExceptionHandlerMaps401And429WithRetryAfterAnd500() {
        RestExceptionHandler handler = new RestExceptionHandler();
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader(RestExceptionHandler.REQUEST_ID_HEADER, "req-123");

        ResponseEntity<ErrorResponse> unauthorized = handler.handleUnauthorized(
                new UnauthorizedCatalogAccessException("Missing token"), request);
        assertThat(unauthorized.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(unauthorized.getBody()).isNotNull();
        assertThat(unauthorized.getBody().error()).isEqualTo("UNAUTHORIZED");
        assertThat(unauthorized.getBody().requestId()).isEqualTo("req-123");

        ResponseEntity<ErrorResponse> rateLimited = handler.handleRateLimit(
                new RateLimitExceededException("Too many requests", "30"), request);
        assertThat(rateLimited.getStatusCode()).isEqualTo(HttpStatus.TOO_MANY_REQUESTS);
        assertThat(rateLimited.getHeaders().getFirst(HttpHeaders.RETRY_AFTER)).isEqualTo("30");
        assertThat(rateLimited.getBody()).isNotNull();
        assertThat(rateLimited.getBody().error()).isEqualTo("TOO_MANY_REQUESTS");

        ResponseEntity<ErrorResponse> generic = handler.handleGenericError(
                new RuntimeException("boom"), request);
        assertThat(generic.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(generic.getBody()).isNotNull();
        assertThat(generic.getBody().error()).isEqualTo("INTERNAL_ERROR");
    }
}
