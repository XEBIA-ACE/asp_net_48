package com.catalog.browsing.application.service;

import com.catalog.browsing.domain.model.PageRequest;
import com.catalog.browsing.domain.model.Product;
import com.catalog.browsing.presentation.dto.ErrorDetail;
import com.catalog.browsing.presentation.exception.CatalogValidationException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Validates renderability of products and pagination query parameters (C4: CatalogValidationService).
 */
@Service
public class CatalogValidationService {

    /**
     * Returns true if a product meets minimum criteria for safe list rendering.
     * Missing optional attributes (image, price, availability) do not disqualify a product.
     */
    public boolean ensureRenderable(Product product) {
        return product != null && product.isRenderableInList();
    }

    /**
     * Filters out non-renderable products so partial-data lists can still be returned with HTTP 200.
     */
    public List<Product> filterRenderable(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return List.of();
        }
        return products.stream()
                .filter(this::ensureRenderable)
                .toList();
    }

    /**
     * Validates optional {@code page} and {@code size} query parameters against OpenAPI bounds
     * (page >= 1, default 1; 1 <= size <= 100, default 20).
     */
    public PageRequest validatePagination(Integer page, Integer size, int defaultSize, int maxSize) {
        int resolvedPage = page == null ? PageRequest.DEFAULT_PAGE : page;
        int resolvedSize = size == null ? defaultSize : size;
        int effectiveMaxSize = Math.min(maxSize, PageRequest.MAX_SIZE);

        List<ErrorDetail> errors = new ArrayList<>();
        if (resolvedPage < PageRequest.MIN_PAGE) {
            errors.add(new ErrorDetail(
                    "page",
                    "MIN_VALUE",
                    "Query parameter 'page' must be at least " + PageRequest.MIN_PAGE + ".",
                    resolvedPage
            ));
        }
        if (resolvedSize < PageRequest.MIN_SIZE || resolvedSize > effectiveMaxSize) {
            errors.add(new ErrorDetail(
                    "size",
                    "OUT_OF_RANGE",
                    "Query parameter 'size' must be between "
                            + PageRequest.MIN_SIZE + " and " + effectiveMaxSize + ".",
                    resolvedSize
            ));
        }

        if (!errors.isEmpty()) {
            throw new CatalogValidationException("Invalid pagination parameters.", errors);
        }

        return new PageRequest(resolvedPage, resolvedSize);
    }
}
