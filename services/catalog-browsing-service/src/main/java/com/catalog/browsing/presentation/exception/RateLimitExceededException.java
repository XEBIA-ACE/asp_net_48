package com.catalog.browsing.presentation.exception;

/**
 * Thrown when an upstream gateway or downstream dependency signals rate limiting (HTTP 429).
 * Propagates {@code Retry-After} header value when available.
 */
public class RateLimitExceededException extends RuntimeException {

    private final String retryAfter;

    public RateLimitExceededException(String message, String retryAfter) {
        super(message);
        this.retryAfter = retryAfter;
    }

    public String getRetryAfter() {
        return retryAfter;
    }
}
