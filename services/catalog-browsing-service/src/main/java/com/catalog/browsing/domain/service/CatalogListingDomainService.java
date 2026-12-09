package com.catalog.browsing.domain.service;

import com.catalog.browsing.domain.model.AvailabilityStatus;
import com.catalog.browsing.domain.model.BrowsingContext;
import com.catalog.browsing.domain.model.Product;

import java.util.List;

/**
 * Domain service encapsulating catalog listing rules for visibility, availability interpretation,
 * and list shaping (C3: Catalog Listing Domain Service).
 */
public class CatalogListingDomainService {

    public List<Product> applyVisibilityRules(List<Product> rawProducts, BrowsingContext context) {
        if (rawProducts == null || rawProducts.isEmpty()) {
            return List.of();
        }
        return rawProducts.stream()
                .filter(product -> product != null && product.isRenderableInList())
                .toList();
    }

    public AvailabilityStatus deriveAvailabilityStatus(AvailabilityStatus status) {
        if (status == null || status.getCode() == null) {
            return null;
        }
        return status;
    }

    public List<Product> shapeListingForDisplay(List<Product> domainProducts, BrowsingContext context) {
        return applyVisibilityRules(domainProducts, context);
    }
}
