package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * Envelope for top-level catalog categories (OpenAPI: CategoryListResponse).
 *
 * <p>GAP DISCLOSURE: The exported OpenAPI document in references/SVC-001.md was truncated
 * before the CategoryListResponse schema definition. Minimal envelope fields {@code items},
 * {@code totalItems}, and {@code empty} are aligned with {@link ProductListResponse}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CategoryListResponse(
        List<Category> items,
        int totalItems,
        boolean empty
) {
}
