package com.ApiMELI.ApiMELI.domain.vo;

import com.ApiMELI.ApiMELI.domain.VO.Money;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    void constructs_withValidValues() {
        Money m = new Money(BigDecimal.TEN, "USD");
        assertEquals(BigDecimal.TEN, m.getAmount());
        assertEquals("USD", m.getCurrencyCode());
    }

    @Test
    void amount_canBeZero_butNotNull() {
        Money m = new Money(BigDecimal.ZERO, "EUR");
        assertEquals(BigDecimal.ZERO, m.getAmount());
        assertEquals("EUR", m.getCurrencyCode());
        assertThrows(NullPointerException.class, () -> new Money(null, "EUR"));
    }

    @Test
    void currency_mustNotBeNull() {
        assertThrows(NullPointerException.class, () -> new Money(BigDecimal.ONE, null));
    }

    @Test
    void equalsAndHashCode_contract() {
        Money a = new Money(BigDecimal.ONE, "USD");
        Money b = new Money(BigDecimal.ONE, "USD");
        Money c = new Money(BigDecimal.TEN, "USD");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }

    @Test
    void toString_containsAmountAndCurrency() {
        Money m = new Money(BigDecimal.valueOf(12), "COP");
        String s = m.toString();
        assertTrue(s.contains("12"));
        assertTrue(s.toUpperCase().contains("COP"));
    }
}