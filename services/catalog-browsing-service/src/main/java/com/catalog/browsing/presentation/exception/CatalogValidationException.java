package com.catalog.browsing.presentation.exception;

import com.catalog.browsing.presentation.dto.ErrorDetail;

import java.util.List;

/**
 * Thrown when incoming query parameters fail validation (HTTP 400).
 */
public class CatalogValidationException extends RuntimeException {

    private final List<ErrorDetail> details;

    public CatalogValidationException(String message, List<ErrorDetail> details) {
        super(message);
        this.details = details == null ? List.of() : List.copyOf(details);
    }

    public List<ErrorDetail> getDetails() {
        return details;
    }
}
