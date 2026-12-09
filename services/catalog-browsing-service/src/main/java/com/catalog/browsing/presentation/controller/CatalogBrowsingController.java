package com.catalog.browsing.presentation.controller;

import com.catalog.browsing.application.mapper.ProductListResultMapper;
import com.catalog.browsing.application.model.ProductListResult;
import com.catalog.browsing.application.service.CatalogBrowsingApplicationService;
import com.catalog.browsing.application.service.CatalogValidationService;
import com.catalog.browsing.domain.model.BrowsingContext;
import com.catalog.browsing.domain.model.CatalogSection;
import com.catalog.browsing.domain.model.PageRequest;
import com.catalog.browsing.infrastructure.config.CatalogServiceConfig;
import com.catalog.browsing.infrastructure.observability.CatalogLoggingAspect;
import com.catalog.browsing.presentation.context.AuthContextResolver;
import com.catalog.browsing.presentation.dto.CategoryListResponse;
import com.catalog.browsing.presentation.dto.ProductListResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Thin REST controller exposing public catalog browsing endpoints (C4: CatalogBrowsingController).
 *
 * <p>GAP DISCLOSURE: C4 diagram referenced paths {@code /catalog} and
 * {@code /catalog/sections/{sectionId}}, while OpenAPI 3.0.3 defines
 * {@code /api/catalog/v1/products/default} and {@code /api/catalog/v1/categories}.
 * Per AGENTS.md section 9, external endpoints strictly follow the OpenAPI contract.
 *
 * <p>GAP DISCLOSURE: ETag computation uses a SHA-256 hash of the serialized JSON response
 * payload as a simple, deterministic placeholder until versioned catalog revisions exist.
 */
@RestController
@RequestMapping(path = "/api/catalog/v1", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Catalog Browsing", description = "Public catalog browsing endpoints (SVC-001)")
public class CatalogBrowsingController {

    private final CatalogBrowsingApplicationService applicationService;
    private final CatalogValidationService validationService;
    private final ProductListResultMapper resultMapper;
    private final AuthContextResolver authContextResolver;
    private final CatalogServiceConfig serviceConfig;
    private final CatalogLoggingAspect loggingAspect;
    private final ObjectMapper objectMapper;

    public CatalogBrowsingController(
            CatalogBrowsingApplicationService applicationService,
            CatalogValidationService validationService,
            ProductListResultMapper resultMapper,
            AuthContextResolver authContextResolver,
            CatalogServiceConfig serviceConfig,
            CatalogLoggingAspect loggingAspect,
            ObjectMapper objectMapper) {
        this.applicationService = applicationService;
        this.validationService = validationService;
        this.resultMapper = resultMapper;
        this.authContextResolver = authContextResolver;
        this.serviceConfig = serviceConfig;
        this.loggingAspect = loggingAspect;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/products/default")
    @Operation(
            operationId = "getDefaultProductList",
            summary = "Get default product list for catalog entry point"
    )
    public ResponseEntity<ProductListResponse> getDefaultCatalogList(
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "size", required = false) Integer size,
            @RequestHeader(name = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch,
            HttpServletRequest httpRequest) {
        BrowsingContext context = authContextResolver.resolveContext(httpRequest);
        loggingAspect.logRequest("getDefaultCatalogList", context);

        PageRequest pageRequest = validationService.validatePagination(
                page,
                size,
                serviceConfig.getDefaultPageSize(),
                serviceConfig.getMaxPageSize()
        );

        ProductListResult result = applicationService.getDefaultProductList(context, pageRequest);
        ProductListResponse response = resultMapper.toResponse(result);
        return buildCacheableResponse(response, ifNoneMatch);
    }

    @GetMapping("/categories")
    @Operation(
            operationId = "listTopLevelCategories",
            summary = "List top-level catalog categories for navigation"
    )
    public ResponseEntity<CategoryListResponse> listTopLevelCategories(
            @RequestHeader(name = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch,
            HttpServletRequest httpRequest) {
        BrowsingContext context = authContextResolver.resolveContext(httpRequest);
        loggingAspect.logRequest("listTopLevelCategories", context);

        List<CatalogSection> sections = applicationService.getTopLevelCategories(context);
        CategoryListResponse response = resultMapper.toCategoryListResponse(sections);
        return buildCacheableResponse(response, ifNoneMatch);
    }

    private <T> ResponseEntity<T> buildCacheableResponse(T body, String ifNoneMatch) {
        String etag = computeEtag(body);
        CacheControl cacheControl = CacheControl
                .maxAge(serviceConfig.getCacheControlMaxAgeSeconds(), TimeUnit.SECONDS)
                .cachePublic();

        if (etagMatches(ifNoneMatch, etag)) {
            return ResponseEntity.status(HttpStatus.NOT_MODIFIED)
                    .eTag(etag)
                    .cacheControl(cacheControl)
                    .build();
        }

        return ResponseEntity.ok()
                .eTag(etag)
                .cacheControl(cacheControl)
                .body(body);
    }

    private String computeEtag(Object payload) {
        try {
            byte[] jsonBytes = objectMapper.writeValueAsBytes(payload);
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(jsonBytes);
            String shortHex = HexFormat.of().formatHex(hash).substring(0, 16);
            return "\"" + shortHex + "\"";
        } catch (JsonProcessingException | NoSuchAlgorithmException ex) {
            return "\"" + Integer.toHexString(payload.hashCode()) + "\"";
        }
    }

    private boolean etagMatches(String ifNoneMatch, String currentEtag) {
        if (ifNoneMatch == null || ifNoneMatch.isBlank()) {
            return false;
        }
        String normalizedCurrent = stripWeakPrefix(currentEtag);
        for (String candidate : ifNoneMatch.split(",")) {
            String trimmed = candidate.trim();
            if ("*".equals(trimmed) || stripWeakPrefix(trimmed).equals(normalizedCurrent)) {
                return true;
            }
        }
        return false;
    }

    private String stripWeakPrefix(String tag) {
        String value = tag.trim();
        if (value.startsWith("W/") || value.startsWith("w/")) {
            value = value.substring(2).trim();
        }
        return new String(value.getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
    }
}
