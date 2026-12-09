package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * Envelope for paginated default product listing (OpenAPI: ProductListResponse).
 *
 * <p>GAP DISCLOSURE: C4 diagram listed {@code (items, totalCount, empty, error)} while
 * the OpenAPI 3.0.3 contract defines {@code (items, page, size, totalItems, totalPages, empty)}.
 * Per AGENTS.md section 9, this DTO follows the explicit OpenAPI contract.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductListResponse(
        List<ProductListItem> items,
        int page,
        int size,
        long totalItems,
        int totalPages,
        boolean empty
) {
}
