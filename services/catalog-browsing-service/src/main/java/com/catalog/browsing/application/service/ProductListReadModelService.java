package com.catalog.browsing.application.service;

import com.catalog.browsing.application.model.ProductListItemProjection;
import com.catalog.browsing.application.model.ProductListReadModel;
import com.catalog.browsing.application.port.CatalogCache;
import com.catalog.browsing.domain.model.BrowsingContext;
import com.catalog.browsing.domain.model.CatalogSection;
import com.catalog.browsing.domain.model.CatalogSectionId;
import com.catalog.browsing.domain.model.PageRequest;
import com.catalog.browsing.domain.model.Product;
import com.catalog.browsing.domain.model.ProductList;
import com.catalog.browsing.domain.repository.CatalogSectionRepository;
import com.catalog.browsing.domain.repository.ProductListRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Orchestrates cache-first reads and repository fallbacks for product listings and categories
 * (C4: ProductListReadModelService).
 */
@Service
public class ProductListReadModelService {

    private final ProductListRepository productListRepository;
    private final CatalogSectionRepository catalogSectionRepository;
    private final CatalogCache catalogCache;

    public ProductListReadModelService(
            ProductListRepository productListRepository,
            CatalogSectionRepository catalogSectionRepository,
            CatalogCache catalogCache) {
        this.productListRepository = productListRepository;
        this.catalogSectionRepository = catalogSectionRepository;
        this.catalogCache = catalogCache;
    }

    public ProductListReadModel fetchDefaultList(BrowsingContext context, PageRequest pageRequest) {
        String cacheKey = buildDefaultCacheKey(context, pageRequest);
        Optional<ProductListReadModel> cached = catalogCache.getDefaultList(cacheKey);
        if (cached.isPresent()) {
            return cached.get();
        }

        ProductList productList = productListRepository.findDefaultList(context, pageRequest);
        ProductListReadModel readModel = toReadModel(productList);
        catalogCache.putDefaultList(cacheKey, readModel);
        return readModel;
    }

    public ProductListReadModel fetchSectionList(
            CatalogSectionId sectionId,
            BrowsingContext context,
            PageRequest pageRequest) {
        if (!catalogSectionRepository.exists(sectionId)) {
            return ProductListReadModel.empty();
        }
        ProductList productList = productListRepository.findBySection(sectionId, context, pageRequest);
        return toReadModel(productList);
    }

    public List<CatalogSection> fetchTopLevelCategories(BrowsingContext context) {
        String cacheKey = "categories:root:" + context.getLocale();
        Optional<List<CatalogSection>> cached = catalogCache.getTopLevelCategories(cacheKey);
        if (cached.isPresent()) {
            return cached.get();
        }

        List<CatalogSection> categories = catalogSectionRepository.findRootCategories();
        catalogCache.putTopLevelCategories(cacheKey, categories);
        return categories;
    }

    private ProductListReadModel toReadModel(ProductList productList) {
        if (productList == null) {
            return ProductListReadModel.empty();
        }
        List<ProductListItemProjection> projections = productList.getItems().stream()
                .map(this::toProjection)
                .toList();
        return new ProductListReadModel(projections, productList.getTotalCount());
    }

    private ProductListItemProjection toProjection(Product product) {
        return new ProductListItemProjection(
                product.getId() == null ? null : product.getId().getValue(),
                product.getName() == null ? null : product.getName().getValue(),
                product.getPrimaryImage() == null ? null : product.getPrimaryImage().getValue(),
                product.getThumbnailImage() == null ? null : product.getThumbnailImage().getValue(),
                product.getShortDescription(),
                product.getPrice() == null ? null : product.getPrice().getAmount(),
                product.getPrice() == null ? null : product.getPrice().getCurrency(),
                product.getAvailability() == null ? null : product.getAvailability().getCode()
        );
    }

    private String buildDefaultCacheKey(BrowsingContext context, PageRequest pageRequest) {
        return "default:" + pageRequest.getPage() + ":" + pageRequest.getSize()
                + ":" + context.getLocale() + ":" + context.getCurrency();
    }
}
