package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Field-level validation or contextual error detail (OpenAPI: ErrorDetail).
 *
 * <p>GAP DISCLOSURE: The exported OpenAPI document in references/SVC-001.md was truncated
 * before ErrorDetail property definitions. Fields {@code field}, {@code code}, {@code message},
 * and optional {@code rejectedValue} follow standard REST validation detail contracts.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorDetail(
        String field,
        String code,
        String message,
        Object rejectedValue
) {
}
