package com.catalog.browsing.application.port;

import com.catalog.browsing.application.model.ProductListReadModel;
import com.catalog.browsing.domain.model.CatalogSection;

import java.util.List;
import java.util.Optional;

/**
 * Cache port abstracting in-memory or Redis cache access (C4: CatalogCache / C3: Catalog Cache Adapter).
 */
public interface CatalogCache {

    Optional<ProductListReadModel> getDefaultList(String cacheKey);

    void putDefaultList(String cacheKey, ProductListReadModel value);

    Optional<List<CatalogSection>> getTopLevelCategories(String cacheKey);

    void putTopLevelCategories(String cacheKey, List<CatalogSection> categories);

    void invalidateDefaultLists();

    void invalidateCategories();
}
