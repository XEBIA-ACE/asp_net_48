package com.catalog.browsing.domain.model;

import java.util.Objects;

/**
 * Value object representing a catalog section / category identifier (C4: CatalogSectionId).
 */
public final class CatalogSectionId {

    private final String value;

    public CatalogSectionId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CatalogSectionId value must not be blank");
        }
        this.value = value.trim();
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CatalogSectionId that)) {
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
