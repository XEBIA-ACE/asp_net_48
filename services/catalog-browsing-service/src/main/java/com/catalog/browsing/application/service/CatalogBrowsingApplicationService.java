package com.catalog.browsing.application.service;

import com.catalog.browsing.application.model.CatalogError;
import com.catalog.browsing.application.model.ProductListItemProjection;
import com.catalog.browsing.application.model.ProductListReadModel;
import com.catalog.browsing.application.model.ProductListResult;
import com.catalog.browsing.application.port.CatalogDomainEventPublisher;
import com.catalog.browsing.application.port.CatalogMetricsCollector;
import com.catalog.browsing.domain.model.AvailabilityStatus;
import com.catalog.browsing.domain.model.BrowsingContext;
import com.catalog.browsing.domain.model.CatalogSection;
import com.catalog.browsing.domain.model.CatalogSectionId;
import com.catalog.browsing.domain.model.ImageUrl;
import com.catalog.browsing.domain.model.Money;
import com.catalog.browsing.domain.model.PageRequest;
import com.catalog.browsing.domain.model.Product;
import com.catalog.browsing.domain.model.ProductId;
import com.catalog.browsing.domain.model.ProductName;
import com.catalog.browsing.presentation.exception.CatalogAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Core application service coordinating catalog browsing use cases
 * (C4: CatalogBrowsingApplicationService).
 */
@Service
public class CatalogBrowsingApplicationService {

    private final ProductListReadModelService readModelService;
    private final CatalogValidationService validationService;
    private final CatalogErrorHandlingService errorHandlingService;
    private final CatalogMetricsCollector metricsCollector;
    private final CatalogDomainEventPublisher eventPublisher;

    public CatalogBrowsingApplicationService(
            ProductListReadModelService readModelService,
            CatalogValidationService validationService,
            CatalogErrorHandlingService errorHandlingService,
            CatalogMetricsCollector metricsCollector,
            CatalogDomainEventPublisher eventPublisher) {
        this.readModelService = readModelService;
        this.validationService = validationService;
        this.errorHandlingService = errorHandlingService;
        this.metricsCollector = metricsCollector;
        this.eventPublisher = eventPublisher;
    }

    public ProductListResult getDefaultProductList(BrowsingContext context, PageRequest pageRequest) {
        long startNanos = System.nanoTime();
        try {
            ProductListReadModel readModel = readModelService.fetchDefaultList(context, pageRequest);
            ProductListResult result = buildResult(readModel, pageRequest, context);
            metricsCollector.recordListLatency((System.nanoTime() - startNanos) / 1_000_000L);
            return result;
        } catch (CatalogAccessException ex) {
            eventPublisher.publishCatalogListError(context, ex.getErrorCode());
            throw ex;
        } catch (RuntimeException ex) {
            CatalogError error = errorHandlingService.handleBackendFailure(ex);
            eventPublisher.publishCatalogListError(context, error.code());
            throw new CatalogAccessException(error.code(), error.message(), error.retryable(), ex);
        }
    }

    public ProductListResult getSectionProductList(
            CatalogSectionId sectionId,
            BrowsingContext context,
            PageRequest pageRequest) {
        long startNanos = System.nanoTime();
        try {
            ProductListReadModel readModel = readModelService.fetchSectionList(sectionId, context, pageRequest);
            ProductListResult result = buildResult(readModel, pageRequest, context);
            metricsCollector.recordListLatency((System.nanoTime() - startNanos) / 1_000_000L);
            return result;
        } catch (CatalogAccessException ex) {
            eventPublisher.publishCatalogListError(context, ex.getErrorCode());
            throw ex;
        } catch (RuntimeException ex) {
            CatalogError error = errorHandlingService.handleBackendFailure(ex);
            eventPublisher.publishCatalogListError(context, error.code());
            throw new CatalogAccessException(error.code(), error.message(), error.retryable(), ex);
        }
    }

    public List<CatalogSection> getTopLevelCategories(BrowsingContext context) {
        try {
            return readModelService.fetchTopLevelCategories(context);
        } catch (CatalogAccessException ex) {
            throw ex;
        } catch (RuntimeException ex) {
            CatalogError error = errorHandlingService.handleBackendFailure(ex);
            throw new CatalogAccessException(error.code(), error.message(), error.retryable(), ex);
        }
    }

    private ProductListResult buildResult(
            ProductListReadModel readModel,
            PageRequest pageRequest,
            BrowsingContext context) {
        List<Product> rawProducts = readModel.items().stream()
                .map(this::toDomainProduct)
                .toList();

        CatalogError partialWarning = errorHandlingService.classifyPartialData(rawProducts);
        List<Product> renderableProducts = validationService.filterRenderable(rawProducts);

        boolean partialData = partialWarning != null || renderableProducts.size() < rawProducts.size();
        if (partialData) {
            metricsCollector.recordPartialDataEvent();
        }

        long totalItems = readModel.totalCount();
        int totalPages = totalItems == 0
                ? 0
                : (int) Math.ceil((double) totalItems / (double) pageRequest.getSize());
        boolean empty = totalItems == 0;

        if (empty) {
            metricsCollector.recordEmptyStateServed();
            eventPublisher.publishCatalogEmptyList(context);
        } else {
            eventPublisher.publishCatalogListViewed(context, renderableProducts.size());
        }

        return new ProductListResult(
                renderableProducts,
                pageRequest.getPage(),
                pageRequest.getSize(),
                totalItems,
                totalPages,
                empty,
                partialData,
                partialWarning
        );
    }

    private Product toDomainProduct(ProductListItemProjection projection) {
        ProductId productId = (projection.id() == null || projection.id().isBlank())
                ? null : new ProductId(projection.id());
        ProductName productName = new ProductName(projection.name());
        ImageUrl primaryImage = new ImageUrl(projection.imageUrl());
        ImageUrl thumbnailImage = new ImageUrl(projection.thumbnailUrl());
        Money price = (projection.priceAmount() == null && projection.priceCurrency() == null)
                ? null : new Money(projection.priceAmount(), projection.priceCurrency());
        AvailabilityStatus availability = projection.availabilityCode() == null
                ? null : new AvailabilityStatus(projection.availabilityCode());

        return new Product(
                productId,
                productName,
                primaryImage,
                thumbnailImage,
                projection.shortDescription(),
                price,
                availability,
                true
        );
    }
}
