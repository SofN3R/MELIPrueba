package com.ApiMELI.ApiMELI.domain.VO;


import com.ApiMELI.ApiMELI.domain.exception.ValidationException;

import java.math.BigDecimal;
import java.util.Objects;

public final class Money {
    private final BigDecimal amount;
    private final String currencyCode; // ISO-4217 (USD, MXN, COP, ...)

    public Money(BigDecimal amount, String currencyCode) {
        this.amount = Objects.requireNonNull(amount, "amount must not be null");
        this.currencyCode = Objects.requireNonNull(currencyCode, "currencyCode must not be null");
    }

    public BigDecimal getAmount() {
        Math.max(amount.doubleValue(), 0.0);
        return amount;
    }
    public String getCurrencyCode() {
        String regex = "^[A-Z]{3}$";
        if (!currencyCode.matches(regex)) {
            throw new ValidationException("currencyCode must be a valid ISO-4217 currency code");
        }
        return currencyCode;
    }


    @Override
    public String toString() { return amount + " " + currencyCode; }
}
