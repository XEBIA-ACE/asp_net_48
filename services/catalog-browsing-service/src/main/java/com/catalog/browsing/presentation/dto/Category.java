package com.catalog.browsing.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Top-level catalog category DTO (OpenAPI: Category).
 *
 * <p>GAP DISCLOSURE: The exported OpenAPI document in references/SVC-001.md was truncated
 * before the Category schema definition. Fields {@code id}, {@code name}, {@code slug},
 * {@code description}, and {@code displayOrder} are aligned with C4 {@code CatalogSection}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Category(
        String id,
        String name,
        String slug,
        String description,
        Integer displayOrder
) {
}
