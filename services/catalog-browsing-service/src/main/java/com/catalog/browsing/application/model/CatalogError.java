package com.catalog.browsing.application.model;

/**
 * Internal error model used for graceful degradation and fallback classification (C4: CatalogError).
 */
public record CatalogError(
        String code,
        String message,
        boolean retryable,
        boolean safeFallback
) {
}
