package com.catalog.browsing.infrastructure.messaging;

import com.catalog.browsing.application.port.CatalogDomainEventPublisher;
import com.catalog.browsing.domain.model.BrowsingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * No-op placeholder for future domain event publishing (C3: Catalog Domain Event Publisher).
 *
 * <p>GAP DISCLOSURE: Domain Event Bus (Kafka/RabbitMQ) integration is out of scope for this
 * scaffold; events are logged at debug level as placeholders.
 */
@Component
public class NoOpCatalogDomainEventPublisher implements CatalogDomainEventPublisher {

    private static final Logger LOGGER = LoggerFactory.getLogger(NoOpCatalogDomainEventPublisher.class);

    @Override
    public void publishCatalogListViewed(BrowsingContext context, int itemCount) {
        LOGGER.debug("event=CatalogListViewed requestId={} itemCount={}",
                context == null ? "unknown" : context.getRequestId(), itemCount);
    }

    @Override
    public void publishCatalogEmptyList(BrowsingContext context) {
        LOGGER.debug("event=CatalogEmptyList requestId={}",
                context == null ? "unknown" : context.getRequestId());
    }

    @Override
    public void publishCatalogListError(BrowsingContext context, String errorCode) {
        LOGGER.debug("event=CatalogListError requestId={} errorCode={}",
                context == null ? "unknown" : context.getRequestId(), errorCode);
    }
}
