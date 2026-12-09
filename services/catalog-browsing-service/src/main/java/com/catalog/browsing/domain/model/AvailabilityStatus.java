package com.catalog.browsing.domain.model;

import java.util.Locale;
import java.util.Objects;

/**
 * Value object representing product availability semantics (C4: AvailabilityStatus).
 */
public final class AvailabilityStatus {

    public static final String IN_STOCK = "IN_STOCK";
    public static final String LOW_STOCK = "LOW_STOCK";
    public static final String OUT_OF_STOCK = "OUT_OF_STOCK";
    public static final String UNAVAILABLE = "UNAVAILABLE";

    private final String code;

    public AvailabilityStatus(String code) {
        this.code = (code == null || code.isBlank()) ? null : code.trim().toUpperCase(Locale.ROOT);
    }

    public String getCode() {
        return code;
    }

    public boolean isInStock() {
        return IN_STOCK.equals(code) || LOW_STOCK.equals(code);
    }

    public boolean isUnavailable() {
        return UNAVAILABLE.equals(code) || OUT_OF_STOCK.equals(code);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AvailabilityStatus that)) {
            return false;
        }
        return Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
