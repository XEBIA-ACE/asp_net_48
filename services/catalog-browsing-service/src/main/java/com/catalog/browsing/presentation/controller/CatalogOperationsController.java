package com.catalog.browsing.presentation.controller;

import com.catalog.browsing.infrastructure.config.CatalogServiceConfig;
import com.catalog.browsing.infrastructure.config.DatabaseConnectionHelper;
import com.catalog.browsing.presentation.dto.HealthResponse;
import com.catalog.browsing.presentation.dto.InfoResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Operational endpoints for service health and metadata
 * ({@code GET /api/catalog/v1/health} and {@code GET /api/catalog/v1/info}).
 */
@RestController
@RequestMapping(path = "/api/catalog/v1", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Operations", description = "Health and service info endpoints (SVC-001)")
public class CatalogOperationsController {

    private final CatalogServiceConfig serviceConfig;
    private final DatabaseConnectionHelper databaseConnectionHelper;

    public CatalogOperationsController(
            CatalogServiceConfig serviceConfig,
            DatabaseConnectionHelper databaseConnectionHelper) {
        this.serviceConfig = serviceConfig;
        this.databaseConnectionHelper = databaseConnectionHelper;
    }

    @GetMapping("/health")
    @Operation(operationId = "health", summary = "Service health check")
    public ResponseEntity<HealthResponse> health() {
        // GAP DISCLOSURE: Performs a lightweight self-check in this scaffold.
        // Deep relational database ping and Redis cache health checks should be added
        // once backing infrastructure is provisioned.
        Map<String, String> components = new LinkedHashMap<>();
        components.put("application", "UP");
        components.put("database", databaseConnectionHelper.isConfigured() ? "CONFIGURED" : "NOT_CONFIGURED");
        components.put("cache", "UP");

        boolean healthy = "UP".equals(components.get("application"));
        HealthResponse body = new HealthResponse(
                healthy ? "UP" : "DOWN",
                Instant.now().toString(),
                components
        );

        return ResponseEntity
                .status(healthy ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE)
                .body(body);
    }

    @GetMapping("/info")
    @Operation(operationId = "info", summary = "Service information")
    public ResponseEntity<InfoResponse> info() {
        String buildTime = serviceConfig.getBuildTime();
        InfoResponse body = new InfoResponse(
                serviceConfig.getServiceId(),
                serviceConfig.getServiceName(),
                serviceConfig.getVersion(),
                (buildTime == null || buildTime.isBlank()) ? null : buildTime
        );
        return ResponseEntity.ok(body);
    }
}
