package com.catalog.browsing.application.model;

import java.util.List;

/**
 * Read-optimized model for product listing views (C4: ProductListReadModel).
 */
public record ProductListReadModel(
        List<ProductListItemProjection> items,
        int totalCount
) {
    public ProductListReadModel {
        items = items == null ? List.of() : List.copyOf(items);
        totalCount = Math.max(0, totalCount);
    }

    public static ProductListReadModel empty() {
        return new ProductListReadModel(List.of(), 0);
    }
}
