package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Nested availability summary for {@link ProductListItem} (OpenAPI: AvailabilitySummary).
 *
 * <p>GAP DISCLOSURE: The exported OpenAPI document in references/SVC-001.md was truncated
 * before the AvailabilitySummary property definitions. Fields {@code status}, {@code inStock},
 * and optional {@code label} align with C4 {@code AvailabilityStatus}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AvailabilitySummary(
        String status,
        Boolean inStock,
        String label
) {
}
