package com.catalog.browsing.domain.model;

import java.util.Objects;

/**
 * Value object representing a product's display name (C4: ProductName).
 */
public final class ProductName {

    private final String value;

    public ProductName(String value) {
        this.value = value == null ? null : value.trim();
    }

    public String getValue() {
        return value;
    }

    public boolean isValid() {
        return value != null && !value.isBlank();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductName that)) {
            return false;
        }
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
