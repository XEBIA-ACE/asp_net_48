package com.catalog.browsing.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Value object representing a monetary amount and currency (C4: Money).
 */
public final class Money {

    private final BigDecimal amount;
    private final String currency;

    public Money(BigDecimal amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isZero() {
        return amount != null && amount.compareTo(BigDecimal.ZERO) == 0;
    }

    public boolean isValid() {
        return amount != null && amount.compareTo(BigDecimal.ZERO) >= 0
                && currency != null && !currency.isBlank();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Money that)) {
            return false;
        }
        return (amount == null ? that.amount == null
                : (that.amount != null && amount.compareTo(that.amount) == 0))
                && Objects.equals(currency, that.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount == null ? null : amount.stripTrailingZeros(), currency);
    }
}
