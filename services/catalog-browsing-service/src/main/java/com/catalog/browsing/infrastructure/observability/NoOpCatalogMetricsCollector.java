package com.catalog.browsing.infrastructure.observability;

import com.catalog.browsing.application.port.CatalogMetricsCollector;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Placeholder metrics collector implementing {@link CatalogMetricsCollector} (C4: CatalogMetricsCollector).
 *
 * <p>GAP DISCLOSURE: Emits structured debug logs in this scaffold. Wire Micrometer/Prometheus
 * counters and timers when observability exporters are configured in deployment environments.
 */
@Component
public class NoOpCatalogMetricsCollector implements CatalogMetricsCollector {

    private static final Logger LOGGER = LoggerFactory.getLogger(NoOpCatalogMetricsCollector.class);

    @Override
    public void recordListLatency(long durationMs) {
        LOGGER.debug("metric=catalog.list.latency durationMs={}", durationMs);
    }

    @Override
    public void recordPartialDataEvent() {
        LOGGER.debug("metric=catalog.list.partial_data count=1");
    }

    @Override
    public void recordEmptyStateServed() {
        LOGGER.debug("metric=catalog.list.empty_state count=1");
    }
}
