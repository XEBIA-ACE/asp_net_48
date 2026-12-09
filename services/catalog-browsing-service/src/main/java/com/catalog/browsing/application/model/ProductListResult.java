package com.catalog.browsing.application.model;

import com.catalog.browsing.domain.model.Product;

import java.util.List;

/**
 * Application-layer result envelope passed to {@code ProductListResultMapper} (C4: ProductListResult).
 */
public record ProductListResult(
        List<Product> items,
        int page,
        int size,
        long totalItems,
        int totalPages,
        boolean empty,
        boolean partialData,
        CatalogError warning
) {
    public ProductListResult {
        items = items == null ? List.of() : List.copyOf(items);
    }
}
