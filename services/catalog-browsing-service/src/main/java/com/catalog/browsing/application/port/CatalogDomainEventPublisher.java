package com.catalog.browsing.application.port;

import com.catalog.browsing.domain.model.BrowsingContext;

/**
 * Event publishing port for future event-driven integration (C3: Catalog Domain Event Publisher).
 */
public interface CatalogDomainEventPublisher {

    void publishCatalogListViewed(BrowsingContext context, int itemCount);

    void publishCatalogEmptyList(BrowsingContext context);

    void publishCatalogListError(BrowsingContext context, String errorCode);
}
