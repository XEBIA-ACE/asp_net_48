package com.catalog.browsing.infrastructure.persistence;

import com.catalog.browsing.domain.model.AvailabilityStatus;
import com.catalog.browsing.domain.model.BrowsingContext;
import com.catalog.browsing.domain.model.CatalogSectionId;
import com.catalog.browsing.domain.model.ImageUrl;
import com.catalog.browsing.domain.model.Money;
import com.catalog.browsing.domain.model.PageRequest;
import com.catalog.browsing.domain.model.Product;
import com.catalog.browsing.domain.model.ProductId;
import com.catalog.browsing.domain.model.ProductList;
import com.catalog.browsing.domain.model.ProductName;
import com.catalog.browsing.domain.repository.ProductListRepository;
import com.catalog.browsing.infrastructure.client.CanonicalCatalogRequest;
import com.catalog.browsing.infrastructure.client.CanonicalCatalogResponse;
import com.catalog.browsing.infrastructure.client.CanonicalProductDto;
import com.catalog.browsing.infrastructure.client.CatalogDataSourceClient;
import com.catalog.browsing.infrastructure.client.PricingAvailabilityClient;
import com.catalog.browsing.infrastructure.config.DatabaseConnectionHelper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Concrete Spring repository implementation of {@link ProductListRepository}
 * (C4: JpaProductListRepositoryImpl).
 *
 * <p>GAP DISCLOSURE: Uses {@link CatalogDataSourceClient} placeholder and holds a reference to
 * {@link DatabaseConnectionHelper} for future SQL/ORM read-projection queries. No catalog SQL
 * schema or migrations are included in this scaffold per AGENTS.md section 7.
 */
@Repository
public class JpaProductListRepositoryImpl implements ProductListRepository {

    private final CatalogDataSourceClient dataSourceClient;
    private final PricingAvailabilityClient pricingAvailabilityClient;
    private final DatabaseConnectionHelper databaseConnectionHelper;

    public JpaProductListRepositoryImpl(
            CatalogDataSourceClient dataSourceClient,
            PricingAvailabilityClient pricingAvailabilityClient,
            DatabaseConnectionHelper databaseConnectionHelper) {
        this.dataSourceClient = dataSourceClient;
        this.pricingAvailabilityClient = pricingAvailabilityClient;
        this.databaseConnectionHelper = databaseConnectionHelper;
    }

    @Override
    public ProductList findDefaultList(BrowsingContext context, PageRequest pageRequest) {
        CanonicalCatalogRequest request = new CanonicalCatalogRequest(
                pageRequest.getPage(),
                pageRequest.getSize(),
                context.getLocale(),
                context.getCurrency()
        );
        CanonicalCatalogResponse response = dataSourceClient.fetchDefaultProducts(request);
        List<Product> products = response.items().stream()
                .map(this::mapToDomainProduct)
                .toList();
        List<Product> enriched = pricingAvailabilityClient.enrich(products);
        return new ProductList(enriched, response.totalCount());
    }

    @Override
    public ProductList findBySection(
            CatalogSectionId sectionId,
            BrowsingContext context,
            PageRequest pageRequest) {
        CanonicalCatalogRequest request = new CanonicalCatalogRequest(
                pageRequest.getPage(),
                pageRequest.getSize(),
                context.getLocale(),
                context.getCurrency()
        );
        CanonicalCatalogResponse response = dataSourceClient.fetchSectionProducts(
                sectionId.getValue(),
                request
        );
        List<Product> products = response.items().stream()
                .map(this::mapToDomainProduct)
                .toList();
        List<Product> enriched = pricingAvailabilityClient.enrich(products);
        return new ProductList(enriched, response.totalCount());
    }

    public boolean isDatabaseConfigured() {
        return databaseConnectionHelper.isConfigured();
    }

    private Product mapToDomainProduct(CanonicalProductDto dto) {
        ProductId id = (dto.id() == null || dto.id().isBlank()) ? null : new ProductId(dto.id());
        ProductName name = new ProductName(dto.name());
        ImageUrl primaryImage = new ImageUrl(dto.imageUrl());
        ImageUrl thumbnailImage = new ImageUrl(dto.thumbnailUrl());
        Money price = (dto.priceAmount() == null && dto.priceCurrency() == null)
                ? null : new Money(dto.priceAmount(), dto.priceCurrency());
        AvailabilityStatus availability = dto.availabilityCode() == null
                ? null : new AvailabilityStatus(dto.availabilityCode());

        return new Product(
                id,
                name,
                primaryImage,
                thumbnailImage,
                dto.shortDescription(),
                price,
                availability,
                true
        );
    }
}
