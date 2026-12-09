package com.catalog.browsing.domain.model;

import java.util.Collections;
import java.util.List;

/**
 * Aggregate representing a paginated product listing result (C4: ProductList).
 */
public class ProductList {

    private final List<Product> items;
    private final int totalCount;

    public ProductList(List<Product> items, int totalCount) {
        this.items = items == null ? List.of() : List.copyOf(items);
        this.totalCount = Math.max(0, totalCount);
    }

    public static ProductList empty() {
        return new ProductList(List.of(), 0);
    }

    public List<Product> getItems() {
        return Collections.unmodifiableList(items);
    }

    public int getTotalCount() {
        return totalCount;
    }

    public boolean hasProducts() {
        return !items.isEmpty();
    }

    public List<Product> renderableItems() {
        return items.stream()
                .filter(item -> item != null && item.isRenderableInList())
                .toList();
    }
}
