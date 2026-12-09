package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * Standardized API error response payload (OpenAPI: ErrorResponse).
 *
 * <p>GAP DISCLOSURE: C4 diagram listed {@code (code, message, retryable)} while the
 * OpenAPI specification and error handling contract define
 * {@code (timestamp, requestId, status, error, message, details)}.
 * OpenAPI contract takes precedence.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        String timestamp,
        String requestId,
        int status,
        String error,
        String message,
        List<ErrorDetail> details
) {
}
