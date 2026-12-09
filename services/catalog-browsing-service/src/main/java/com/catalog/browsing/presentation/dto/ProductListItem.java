package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * DTO optimized for product listing views (OpenAPI: ProductListItem).
 * Required: {@code id}, {@code name}. Optional/nullable: {@code imageUrl},
 * {@code thumbnailUrl}, {@code shortDescription}, {@code price}, {@code availability}.
 *
 * <p>GAP DISCLOSURE: C4 diagram named this {@code ProductListItemDto} with flat string
 * price/availability fields; OpenAPI specifies {@code ProductListItem} with nested
 * {@link PriceSummary} and {@link AvailabilitySummary}. OpenAPI contract takes precedence.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductListItem(
        String id,
        String name,
        String imageUrl,
        String thumbnailUrl,
        String shortDescription,
        PriceSummary price,
        AvailabilitySummary availability
) {
}
