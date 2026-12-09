package com.catalog.browsing.domain.model;

/**
 * Encapsulates guest vs authenticated browsing context (C4: BrowsingContext).
 * Absence of user identity represents anonymous/guest browsing and never blocks catalog access.
 */
public final class BrowsingContext {

    private final String userId;
    private final boolean authenticated;
    private final String locale;
    private final String currency;
    private final String requestId;

    public BrowsingContext(
            String userId,
            boolean authenticated,
            String locale,
            String currency,
            String requestId) {
        this.userId = userId;
        this.authenticated = authenticated;
        this.locale = (locale == null || locale.isBlank()) ? "en-US" : locale;
        this.currency = (currency == null || currency.isBlank()) ? "USD" : currency;
        this.requestId = requestId;
    }

    public static BrowsingContext guest(String requestId) {
        return new BrowsingContext(null, false, "en-US", "USD", requestId);
    }

    public String getUserId() {
        return userId;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public String getLocale() {
        return locale;
    }

    public String getCurrency() {
        return currency;
    }

    public String getRequestId() {
        return requestId;
    }
}
