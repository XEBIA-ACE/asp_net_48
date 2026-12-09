package com.catalog.browsing.infrastructure.client;

import java.math.BigDecimal;

/**
 * Canonical upstream product representation (C4: CanonicalProductDto).
 */
public record CanonicalProductDto(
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
