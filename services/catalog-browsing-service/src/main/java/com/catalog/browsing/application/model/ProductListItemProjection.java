package com.catalog.browsing.application.model;

import java.math.BigDecimal;

/**
 * Read-optimized projection item for cached product lists (C4: ProductListItemProjection).
 */
public record ProductListItemProjection(
        String id,
        String name,
        String imageUrl,
        String thumbnailUrl,
        String shortDescription,
        BigDecimal priceAmount,
        String priceCurrency,
        String availabilityCode
) {
}
