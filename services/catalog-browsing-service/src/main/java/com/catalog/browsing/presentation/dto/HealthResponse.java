package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Map;

/**
 * Health check response payload (OpenAPI: HealthResponse).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record HealthResponse(
        String status,
        String timestamp,
        Map<String, String> components
) {
}
