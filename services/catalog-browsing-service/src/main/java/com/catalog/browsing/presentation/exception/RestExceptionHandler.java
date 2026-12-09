package com.catalog.browsing.presentation.exception;

import com.catalog.browsing.presentation.dto.ErrorDetail;
import com.catalog.browsing.presentation.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Centralized REST exception handler mapping exceptions to OpenAPI {@link ErrorResponse} payloads
 * (C4: RestExceptionHandler).
 */
@RestControllerAdvice
public class RestExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(RestExceptionHandler.class);
    public static final String REQUEST_ID_HEADER = "X-Request-Id";

    @ExceptionHandler(CatalogValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationError(
            CatalogValidationException ex,
            HttpServletRequest request) {
        ErrorResponse body = buildErrorResponse(
                request,
                HttpStatus.BAD_REQUEST,
                "BAD_REQUEST",
                ex.getMessage(),
                ex.getDetails()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request) {
        String fieldName = ex.getName();
        ErrorDetail detail = new ErrorDetail(
                fieldName,
                "INVALID_TYPE",
                "Parameter '" + fieldName + "' must be a valid integer.",
                ex.getValue()
        );
        ErrorResponse body = buildErrorResponse(
                request,
                HttpStatus.BAD_REQUEST,
                "BAD_REQUEST",
                "Invalid query parameter.",
                List.of(detail)
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(UnauthorizedCatalogAccessException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorized(
            UnauthorizedCatalogAccessException ex,
            HttpServletRequest request) {
        ErrorResponse body = buildErrorResponse(
                request,
                HttpStatus.UNAUTHORIZED,
                "UNAUTHORIZED",
                ex.getMessage(),
                null
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
    }

    @ExceptionHandler(RateLimitExceededException.class)
    public ResponseEntity<ErrorResponse> handleRateLimit(
            RateLimitExceededException ex,
            HttpServletRequest request) {
        ErrorResponse body = buildErrorResponse(
                request,
                HttpStatus.TOO_MANY_REQUESTS,
                "TOO_MANY_REQUESTS",
                ex.getMessage(),
                null
        );
        ResponseEntity.BodyBuilder builder = ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS);
        if (ex.getRetryAfter() != null && !ex.getRetryAfter().isBlank()) {
            builder.header(HttpHeaders.RETRY_AFTER, ex.getRetryAfter());
        }
        return builder.body(body);
    }

    @ExceptionHandler(CatalogAccessException.class)
    public ResponseEntity<ErrorResponse> handleCatalogError(
            CatalogAccessException ex,
            HttpServletRequest request) {
        LOGGER.warn("Catalog data source unavailable [requestId={}]: {}", resolveRequestId(request), ex.getMessage());
        ErrorResponse body = buildErrorResponse(
                request,
                HttpStatus.SERVICE_UNAVAILABLE,
                ex.getErrorCode() == null || ex.getErrorCode().isBlank()
                        ? "SERVICE_UNAVAILABLE" : ex.getErrorCode(),
                "Catalog data source is temporarily unavailable. Please retry.",
                null
        );
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericError(
            Exception ex,
            HttpServletRequest request) {
        LOGGER.error("Unexpected error handling catalog request [requestId={}]", resolveRequestId(request), ex);
        ErrorResponse body = buildErrorResponse(
                request,
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_ERROR",
                "An unexpected internal error occurred.",
                null
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    private ErrorResponse buildErrorResponse(
            HttpServletRequest request,
            HttpStatus status,
            String errorCode,
            String message,
            List<ErrorDetail> details) {
        return new ErrorResponse(
                Instant.now().toString(),
                resolveRequestId(request),
                status.value(),
                errorCode,
                message,
                details
        );
    }

    private String resolveRequestId(HttpServletRequest request) {
        if (request != null) {
            String header = request.getHeader(REQUEST_ID_HEADER);
            if (header != null && !header.isBlank()) {
                return header.trim();
            }
        }
        return UUID.randomUUID().toString();
    }
}
