package com.catalog.browsing.presentation.context;

import com.catalog.browsing.domain.model.BrowsingContext;
import com.catalog.browsing.presentation.exception.RestExceptionHandler;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Resolves {@link BrowsingContext} from incoming HTTP requests (C4: AuthContextResolver).
 * Anonymous-friendly: never enforces authentication and always falls back to a guest context.
 *
 * <p>GAP DISCLOSURE: Full JWT parsing / OIDC token verification against the Identity &amp; Auth
 * Edge is not implemented in this scaffold; presence of a Bearer token or X-User-Id header is
 * propagated as optional identity context without blocking guest browsing.
 */
@Component
public class AuthContextResolver {

    public BrowsingContext resolveContext(HttpServletRequest request) {
        if (request == null) {
            return BrowsingContext.guest(UUID.randomUUID().toString());
        }

        String requestId = request.getHeader(RestExceptionHandler.REQUEST_ID_HEADER);
        if (requestId == null || requestId.isBlank()) {
            requestId = UUID.randomUUID().toString();
        }

        String userId = request.getHeader("X-User-Id");
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        boolean authenticated = (userId != null && !userId.isBlank())
                || (authHeader != null && authHeader.regionMatches(true, 0, "Bearer ", 0, 7));

        String locale = request.getHeader(HttpHeaders.ACCEPT_LANGUAGE);
        if (locale != null && locale.contains(",")) {
            locale = locale.split(",")[0].trim();
        }
        String currency = request.getHeader("X-Currency");

        return new BrowsingContext(
                (userId == null || userId.isBlank()) ? null : userId.trim(),
                authenticated,
                locale,
                currency,
                requestId
        );
    }
}
