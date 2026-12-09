package com.catalog.browsing.presentation.exception;

/**
 * Thrown when an explicitly protected upstream call rejects credentials (HTTP 401).
 * Not raised for anonymous browsing endpoints under default guest-friendly policy.
 */
public class UnauthorizedCatalogAccessException extends RuntimeException {

    public UnauthorizedCatalogAccessException(String message) {
        super(message);
    }
}
