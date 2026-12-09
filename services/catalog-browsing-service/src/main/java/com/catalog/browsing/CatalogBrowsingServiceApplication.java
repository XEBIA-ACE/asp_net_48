package com.catalog.browsing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Entrypoint for Catalog Browsing Service (SVC-001).
 *
 * <p>GAP DISCLOSURE: The repository root hosts legacy ASP.NET 4.8 sources. This scaffold
 * implements SVC-001 under {@code services/catalog-browsing-service/} using Java 21 and
 * Spring Boot 3.3 per the approved tech stack and C4 Java/Spring class contracts.
 * {@link DataSourceAutoConfiguration} is excluded so the service can boot locally without a
 * provisioned database; relational connections are managed via {@code DatabaseConnectionHelper}
 * from environment variables.
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@ConfigurationPropertiesScan
public class CatalogBrowsingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CatalogBrowsingServiceApplication.class, args);
    }
}
