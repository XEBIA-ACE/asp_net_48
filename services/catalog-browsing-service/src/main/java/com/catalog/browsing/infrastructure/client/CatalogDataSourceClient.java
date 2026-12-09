package com.catalog.browsing.infrastructure.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Client for querying the canonical catalog data source (C4: CatalogDataSourceClient).
 *
 * <p>GAP DISCLOSURE: Placeholder in-memory stub implementation for the SCAFFOLD-SVC-001
 * baseline. Replace with HTTP/REST or database-backed canonical catalog integration using
 * {@code CATALOG_UPSTREAM_BASE_URL} in subsequent feature stories.
 */
@Component
public class CatalogDataSourceClient {

    private static final List<CanonicalProductDto> SAMPLE_PRODUCTS = List.of(
            new CanonicalProductDto(
                    "prod-1001",
                    "Wireless Noise-Cancelling Headphones",
                    "https://cdn.example.invalid/products/prod-1001.jpg",
                    "https://cdn.example.invalid/products/prod-1001-thumb.jpg",
                    "Over-ear Bluetooth headphones with active noise cancellation.",
                    new BigDecimal("199.99"),
                    "USD",
                    "IN_STOCK"
            ),
            new CanonicalProductDto(
                    "prod-1002",
                    "Mechanical Keyboard",
                    "https://cdn.example.invalid/products/prod-1002.jpg",
                    "https://cdn.example.invalid/products/prod-1002-thumb.jpg",
                    "Compact tactile mechanical keyboard with USB-C connectivity.",
                    new BigDecimal("129.50"),
                    "USD",
                    "IN_STOCK"
            ),
            new CanonicalProductDto(
                    "prod-1003",
                    "Ergonomic Office Chair",
                    null,
                    null,
                    "Adjustable lumbar support chair for daily desk work.",
                    new BigDecimal("349.00"),
                    "USD",
                    "LOW_STOCK"
            )
    );

    private final String upstreamBaseUrl;

    public CatalogDataSourceClient(
            @Value("${catalog.upstream.base-url:}") String upstreamBaseUrl) {
        this.upstreamBaseUrl = upstreamBaseUrl;
    }

    public String getUpstreamBaseUrl() {
        return upstreamBaseUrl;
    }

    public CanonicalCatalogResponse fetchDefaultProducts(CanonicalCatalogRequest request) {
        // GAP DISCLOSURE: Returns paginated placeholder data until canonical upstream is integrated.
        int fromIndex = Math.max(0, (request.page() - 1) * request.size());
        if (fromIndex >= SAMPLE_PRODUCTS.size()) {
            return new CanonicalCatalogResponse(List.of(), SAMPLE_PRODUCTS.size());
        }
        int toIndex = Math.min(SAMPLE_PRODUCTS.size(), fromIndex + request.size());
        return new CanonicalCatalogResponse(
                SAMPLE_PRODUCTS.subList(fromIndex, toIndex),
                SAMPLE_PRODUCTS.size()
        );
    }

    public CanonicalCatalogResponse fetchSectionProducts(
            String sectionId,
            CanonicalCatalogRequest request) {
        // GAP DISCLOSURE: Placeholder delegates to default sample listing for scaffold verification.
        return fetchDefaultProducts(request);
    }
}
