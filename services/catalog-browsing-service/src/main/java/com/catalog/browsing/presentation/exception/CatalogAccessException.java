package com.catalog.browsing.presentation.exception;

/**
 * Thrown when the canonical catalog data source or category data source is unavailable (HTTP 503).
 */
public class CatalogAccessException extends RuntimeException {

    private final String errorCode;
    private final boolean retryable;

    public CatalogAccessException(String errorCode, String message, boolean retryable, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.retryable = retryable;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public boolean isRetryable() {
        return retryable;
    }
}
