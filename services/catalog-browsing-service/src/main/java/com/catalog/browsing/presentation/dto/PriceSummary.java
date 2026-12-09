package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

/**
 * Nested price summary for {@link ProductListItem} (OpenAPI: PriceSummary).
 *
 * <p>GAP DISCLOSURE: The exported OpenAPI document in references/SVC-001.md was truncated
 * before the PriceSummary property definitions. Fields {@code amount}, {@code currency},
 * and optional {@code formatted} are aligned with C4 {@code Money} and listing DTO conventions.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PriceSummary(
        BigDecimal amount,
        String currency,
        String formatted
) {
}
