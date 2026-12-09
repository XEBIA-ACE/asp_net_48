package com.catalog.browsing.infrastructure.observability;

import com.catalog.browsing.application.model.CatalogError;
import com.catalog.browsing.domain.model.BrowsingContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Structured request logging aspect wrapping controller invocations (C4: CatalogLoggingAspect).
 *
 * <p>GAP DISCLOSURE: Uses SLF4J structured key-value log fields; full OpenTelemetry distributed
 * tracing exporter wiring is deferred until OTLP collector endpoints are provisioned.
 */
@Aspect
@Component
public class CatalogLoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(CatalogLoggingAspect.class);

    @Around("execution(* com.catalog.browsing.presentation.controller..*(..))")
    public Object aroundControllerMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        String handler = joinPoint.getSignature().toShortString();
        long startNanos = System.nanoTime();
        try {
            Object result = joinPoint.proceed();
            long durationMs = (System.nanoTime() - startNanos) / 1_000_000L;
            LOGGER.info("catalog_request_handled handler={} durationMs={} status=OK", handler, durationMs);
            return result;
        } catch (Throwable ex) {
            long durationMs = (System.nanoTime() - startNanos) / 1_000_000L;
            LOGGER.warn("catalog_request_failed handler={} durationMs={} exception={}",
                    handler, durationMs, ex.getClass().getSimpleName());
            throw ex;
        }
    }

    public void logRequest(String handler, BrowsingContext context) {
        LOGGER.info("catalog_browsing_request handler={} requestId={} authenticated={} locale={}",
                handler,
                context == null ? "unknown" : context.getRequestId(),
                context != null && context.isAuthenticated(),
                context == null ? "unknown" : context.getLocale());
    }

    public void logError(CatalogError error) {
        if (error != null) {
            LOGGER.warn("catalog_browsing_error code={} retryable={} safeFallback={} message={}",
                    error.code(), error.retryable(), error.safeFallback(), error.message());
        }
    }
}
