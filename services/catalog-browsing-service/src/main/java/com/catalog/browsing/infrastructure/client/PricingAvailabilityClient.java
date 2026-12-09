package com.catalog.browsing.infrastructure.client;

import com.catalog.browsing.domain.model.Product;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Optional enrichment client for shared pricing and availability alignment
 * (C4: PricingAvailabilityClient).
 *
 * <p>GAP DISCLOSURE: No-op pass-through placeholder in this scaffold. Replace with real
 * pricing/availability integration when feature F-07 is implemented.
 */
@Component
public class PricingAvailabilityClient {

    public List<Product> enrich(List<Product> products) {
        return products == null ? List.of() : products;
    }
}
