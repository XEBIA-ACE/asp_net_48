package com.catalog.browsing.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Springdoc OpenAPI configuration aligned with SVC-001 OpenAPI 3.0.3 contract.
 */
@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI catalogBrowsingOpenApi(CatalogServiceConfig config) {
        return new OpenAPI()
                .info(new Info()
                        .title("Catalog Browsing Service API")
                        .version(config.getVersion())
                        .description("REST API for basic product catalog browsing capabilities, "
                                + "including default product listing and category navigation."))
                .components(new Components()
                        .addSecuritySchemes("bearerJwt", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Optional Bearer JWT issued by Identity & Auth Edge.")));
    }
}
