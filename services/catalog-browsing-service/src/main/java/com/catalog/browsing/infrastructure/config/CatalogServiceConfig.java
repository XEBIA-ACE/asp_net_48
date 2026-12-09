package com.catalog.browsing.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Environment-driven service configuration (C4: CatalogServiceConfig).
 */
@ConfigurationProperties(prefix = "catalog.service")
public class CatalogServiceConfig {

    private String serviceId = "SVC-001";
    private String serviceName = "Catalog Browsing Service";
    private String version = "1.0.0";
    private String buildTime = "";
    private int defaultPageSize = 20;
    private int maxPageSize = 100;
    private int cacheTtlSeconds = 60;
    private int cacheControlMaxAgeSeconds = 60;

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getBuildTime() {
        return buildTime;
    }

    public void setBuildTime(String buildTime) {
        this.buildTime = buildTime;
    }

    public int getDefaultPageSize() {
        return defaultPageSize;
    }

    public void setDefaultPageSize(int defaultPageSize) {
        this.defaultPageSize = defaultPageSize;
    }

    public int getMaxPageSize() {
        return maxPageSize;
    }

    public void setMaxPageSize(int maxPageSize) {
        this.maxPageSize = maxPageSize;
    }

    public int getCacheTtlSeconds() {
        return cacheTtlSeconds;
    }

    public void setCacheTtlSeconds(int cacheTtlSeconds) {
        this.cacheTtlSeconds = cacheTtlSeconds;
    }

    public int getCacheControlMaxAgeSeconds() {
        return cacheControlMaxAgeSeconds;
    }

    public void setCacheControlMaxAgeSeconds(int cacheControlMaxAgeSeconds) {
        this.cacheControlMaxAgeSeconds = cacheControlMaxAgeSeconds;
    }
}
