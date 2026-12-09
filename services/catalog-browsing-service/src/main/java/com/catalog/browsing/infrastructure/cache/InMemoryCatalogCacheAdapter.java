package com.catalog.browsing.infrastructure.cache;

import com.catalog.browsing.application.model.ProductListReadModel;
import com.catalog.browsing.application.port.CatalogCache;
import com.catalog.browsing.domain.model.CatalogSection;
import com.catalog.browsing.infrastructure.config.CacheProperties;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory TTL cache adapter implementing {@link CatalogCache} (C4: CatalogCache / C3: Catalog Cache Adapter).
 *
 * <p>GAP DISCLOSURE: Backed by a local {@link ConcurrentHashMap} for this scaffold.
 * Environment placeholders for Redis ({@code CATALOG_CACHE_TYPE}, {@code CATALOG_REDIS_HOST},
 * {@code CATALOG_REDIS_PORT}, {@code CATALOG_REDIS_PASSWORD}) are exposed in {@link CacheProperties}
 * for drop-in Redis adapter wiring in future work.
 */
@Component
public class InMemoryCatalogCacheAdapter implements CatalogCache {

    private final CacheProperties cacheProperties;
    private final Map<String, CacheEntry<ProductListReadModel>> productListStore = new ConcurrentHashMap<>();
    private final Map<String, CacheEntry<List<CatalogSection>>> categoryStore = new ConcurrentHashMap<>();

    public InMemoryCatalogCacheAdapter(CacheProperties cacheProperties) {
        this.cacheProperties = cacheProperties;
    }

    @Override
    public Optional<ProductListReadModel> getDefaultList(String cacheKey) {
        CacheEntry<ProductListReadModel> entry = productListStore.get(cacheKey);
        if (entry == null || entry.isExpired()) {
            productListStore.remove(cacheKey);
            return Optional.empty();
        }
        return Optional.of(entry.value());
    }

    @Override
    public void putDefaultList(String cacheKey, ProductListReadModel value) {
        if (cacheKey == null || value == null) {
            return;
        }
        Instant expiresAt = Instant.now().plusSeconds(Math.max(1, cacheProperties.getTtlSeconds()));
        productListStore.put(cacheKey, new CacheEntry<>(value, expiresAt));
    }

    @Override
    public Optional<List<CatalogSection>> getTopLevelCategories(String cacheKey) {
        CacheEntry<List<CatalogSection>> entry = categoryStore.get(cacheKey);
        if (entry == null || entry.isExpired()) {
            categoryStore.remove(cacheKey);
            return Optional.empty();
        }
        return Optional.of(entry.value());
    }

    @Override
    public void putTopLevelCategories(String cacheKey, List<CatalogSection> categories) {
        if (cacheKey == null || categories == null) {
            return;
        }
        Instant expiresAt = Instant.now().plusSeconds(Math.max(1, cacheProperties.getTtlSeconds()));
        categoryStore.put(cacheKey, new CacheEntry<>(List.copyOf(categories), expiresAt));
    }

    @Override
    public void invalidateDefaultLists() {
        productListStore.clear();
    }

    @Override
    public void invalidateCategories() {
        categoryStore.clear();
    }

    private record CacheEntry<T>(T value, Instant expiresAt) {
        boolean isExpired() {
            return Instant.now().isAfter(expiresAt);
        }
    }
}
