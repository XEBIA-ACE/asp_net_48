package com.catalog.browsing.application.port;

/**
 * Metrics port for recording browsing latency, partial data, and empty states (C4: CatalogMetricsCollector).
 */
public interface CatalogMetricsCollector {

    void recordListLatency(long durationMs);

    void recordPartialDataEvent();

    void recordEmptyStateServed();
}
