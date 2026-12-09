package com.catalog.browsing.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Environment-driven cache configuration properties (in-memory or Redis).
 *
 * <p>GAP DISCLOSURE: Redis client integration is scaffolded via configuration placeholders;
 * the active runtime adapter defaults to {@code InMemoryCatalogCacheAdapter}.
 */
@ConfigurationProperties(prefix = "catalog.cache")
public class CacheProperties {

    private String type = "in-memory";
    private String redisHost = "";
    private int redisPort = 6379;
    private String redisPassword = "";
    private int ttlSeconds = 60;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRedisHost() {
        return redisHost;
    }

    public void setRedisHost(String redisHost) {
        this.redisHost = redisHost;
    }

    public int getRedisPort() {
        return redisPort;
    }

    public void setRedisPort(int redisPort) {
        this.redisPort = redisPort;
    }

    public String getRedisPassword() {
        return redisPassword;
    }

    public void setRedisPassword(String redisPassword) {
        this.redisPassword = redisPassword;
    }

    public int getTtlSeconds() {
        return ttlSeconds;
    }

    public void setTtlSeconds(int ttlSeconds) {
        this.ttlSeconds = ttlSeconds;
    }
}
