package com.catalog.browsing.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Environment-driven relational database configuration properties.
 * Never embeds hardcoded URLs, credentials, or secrets.
 */
@ConfigurationProperties(prefix = "catalog.database")
public class DatabaseProperties {

    private String url = "";
    private String username = "";
    private String password = "";
    private String driverClassName = "org.postgresql.Driver";
    private int maxPoolSize = 10;
    private long connectionTimeoutMs = 5000L;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDriverClassName() {
        return driverClassName;
    }

    public void setDriverClassName(String driverClassName) {
        this.driverClassName = driverClassName;
    }

    public int getMaxPoolSize() {
        return maxPoolSize;
    }

    public void setMaxPoolSize(int maxPoolSize) {
        this.maxPoolSize = maxPoolSize;
    }

    public long getConnectionTimeoutMs() {
        return connectionTimeoutMs;
    }

    public void setConnectionTimeoutMs(long connectionTimeoutMs) {
        this.connectionTimeoutMs = connectionTimeoutMs;
    }

    public boolean isConfigured() {
        return url != null && !url.isBlank();
    }
}
