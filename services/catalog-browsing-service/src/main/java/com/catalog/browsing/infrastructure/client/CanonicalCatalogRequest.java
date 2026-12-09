package com.catalog.browsing.infrastructure.client;

/**
 * Request model for querying the canonical catalog data source (C4: CanonicalCatalogRequest).
 */
public record CanonicalCatalogRequest(
        int page,
        int size,
        String locale,
        String currency
) {
}
