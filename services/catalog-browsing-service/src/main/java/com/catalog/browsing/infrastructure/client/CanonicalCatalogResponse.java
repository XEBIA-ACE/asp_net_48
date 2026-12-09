package com.catalog.browsing.infrastructure.client;

import java.util.List;

/**
 * Canonical upstream catalog response (C4: CanonicalCatalogResponse).
 */
public record CanonicalCatalogResponse(
        List<CanonicalProductDto> items,
        int totalCount
) {
    public CanonicalCatalogResponse {
        items = items == null ? List.of() : List.copyOf(items);
        totalCount = Math.max(0, totalCount);
    }
}
