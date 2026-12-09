package com.catalog.browsing.domain.model;

import java.net.URI;
import java.util.Objects;

/**
 * Value object representing a product image URL (C4: ImageUrl).
 * May be absent or null; missing or malformed images are handled gracefully.
 */
public final class ImageUrl {

    private final String value;

    public ImageUrl(String value) {
        this.value = (value == null || value.isBlank()) ? null : value.trim();
    }

    public String getValue() {
        return value;
    }

    public boolean isPresentAndValid() {
        if (value == null) {
            return false;
        }
        try {
            URI uri = URI.create(value);
            String scheme = uri.getScheme();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                    && uri.getHost() != null;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ImageUrl that)) {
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
