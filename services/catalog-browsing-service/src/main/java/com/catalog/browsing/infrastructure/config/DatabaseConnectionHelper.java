package com.catalog.browsing.infrastructure.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

/**
 * Relational database connection helper configured strictly via environment variables
 * ({@code CATALOG_DB_URL}, {@code CATALOG_DB_USERNAME}, {@code CATALOG_DB_PASSWORD}).
 *
 * <p>GAP DISCLOSURE: Schema migrations and catalog SQL tables are intentionally excluded from
 * this scaffold per AGENTS.md section 7. When {@code CATALOG_DB_URL} is unset, this helper
 * remains uninitialized so local/test runs do not require a live PostgreSQL/MySQL instance.
 */
@Component
public class DatabaseConnectionHelper {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseConnectionHelper.class);

    private final DatabaseProperties properties;
    private volatile HikariDataSource dataSource;

    public DatabaseConnectionHelper(DatabaseProperties properties) {
        this.properties = properties;
    }

    public boolean isConfigured() {
        return properties.isConfigured();
    }

    public Optional<DataSource> getDataSource() {
        if (!properties.isConfigured()) {
            return Optional.empty();
        }
        if (dataSource == null) {
            synchronized (this) {
                if (dataSource == null) {
                    dataSource = createDataSource();
                }
            }
        }
        return Optional.of(dataSource);
    }

    public Connection openConnection() throws SQLException {
        DataSource ds = getDataSource()
                .orElseThrow(() -> new SQLException(
                        "Catalog database is not configured. Set CATALOG_DB_URL via environment."));
        return ds.getConnection();
    }

    private HikariDataSource createDataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(properties.getUrl());
        config.setUsername(properties.getUsername());
        config.setPassword(properties.getPassword());
        config.setDriverClassName(properties.getDriverClassName());
        config.setMaximumPoolSize(properties.getMaxPoolSize());
        config.setConnectionTimeout(properties.getConnectionTimeoutMs());
        config.setPoolName("catalog-browsing-hikari");
        LOGGER.info("Initialized Catalog DB HikariDataSource pool (maxPoolSize={})", properties.getMaxPoolSize());
        return new HikariDataSource(config);
    }

    @PreDestroy
    public void close() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}
