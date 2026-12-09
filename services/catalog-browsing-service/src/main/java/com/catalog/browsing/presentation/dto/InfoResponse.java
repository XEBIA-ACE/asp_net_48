package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Service metadata response payload (OpenAPI: InfoResponse).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record InfoResponse(
        String serviceId,
        String serviceName,
        String version,
        String buildTime
) {
}
