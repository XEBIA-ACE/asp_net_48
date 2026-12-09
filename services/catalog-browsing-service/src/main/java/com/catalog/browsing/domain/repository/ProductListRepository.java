package com.catalog.browsing.domain.repository;

import com.catalog.browsing.domain.model.BrowsingContext;
import com.catalog.browsing.domain.model.CatalogSectionId;
import com.catalog.browsing.domain.model.PageRequest;
import com.catalog.browsing.domain.model.ProductList;

/**
 * Domain repository abstraction for read-optimized product listing queries (C4: ProductListRepository).
 */
public interface ProductListRepository {

    ProductList findDefaultList(BrowsingContext context, PageRequest pageRequest);

    ProductList findBySection(CatalogSectionId sectionId, BrowsingContext context, PageRequest pageRequest);
}
