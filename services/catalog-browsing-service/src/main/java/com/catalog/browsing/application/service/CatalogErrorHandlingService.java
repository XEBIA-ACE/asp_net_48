package com.catalog.browsing.application.service;

import com.catalog.browsing.application.model.CatalogError;
import com.catalog.browsing.domain.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Classifies backend failures and partial-data scenarios (C4: CatalogErrorHandlingService).
 *
 * <p>GAP DISCLOSURE: Full downstream error classification (timeouts, circuit breakers,
 * personalization fallback policies) is scaffolded as minimal logic and should be expanded
 * when canonical catalog and pricing integrations are wired.
 */
@Service
public class CatalogErrorHandlingService {

    public CatalogError handleBackendFailure(Throwable cause) {
        String message = cause != null && cause.getMessage() != null
                ? "Upstream catalog data source failure."
                : "Catalog data source unavailable.";
        return new CatalogError("SERVICE_UNAVAILABLE", message, true, false);
    }

    public CatalogError classifyPartialData(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return null;
        }
        boolean hasPartial = products.stream()
                .anyMatch(p -> p == null || !p.isRenderableInList()
                        || (p.getPrimaryImage() != null && p.getPrimaryImage().getValue() != null
                        && !p.getPrimaryImage().isPresentAndValid())
                        || (p.getPrice() != null && !p.getPrice().isValid()));
        if (!hasPartial) {
            return null;
        }
        return new CatalogError(
                "PARTIAL_CATALOG_DATA",
                "Some catalog items or optional fields were omitted due to incomplete upstream data.",
                false,
                true
        );
    }
}
