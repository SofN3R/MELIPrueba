package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.exception.InvariantViolationException;
import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ItemTest {

    private Item build(int stock, int returnDays, DeliveryInfo delivery) {
        return new Item(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Name",
                new Money(BigDecimal.TEN, "USD"),
                "desc",
                stock,
                returnDays,
                delivery
        );
    }

    @Test
    void getters_returnValues_whenInvariantsHold() {
        var delivery = new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD"));
        Item item = build(5, 30, delivery);

        assertEquals("Name", item.getName());
        assertEquals(5, item.getStock());
        assertEquals(30, item.getReturnWindowDays());
        assertEquals("USD", item.getPrice().getCurrencyCode());
        assertEquals(delivery, item.getDelivery());
    }

    @Test
    void stock_zeroOrNegative_throwsOnGetter() {
        Item itemZero = build(0, 10, new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD")));
        assertThrows(InvariantViolationException.class, itemZero::getStock);

        Item itemNeg = build(-3, 10, new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD")));
        assertThrows(InvariantViolationException.class, itemNeg::getStock);
    }

    @Test
    void returnWindowDays_zeroOrNegative_throwsOnGetter() {
        Item itemZero = build(5, 0, new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD")));
        assertThrows(InvariantViolationException.class, itemZero::getReturnWindowDays);

        Item itemNeg = build(5, -7, new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD")));
        assertThrows(InvariantViolationException.class, itemNeg::getReturnWindowDays);
    }

    @Test
    void delivery_null_throwsOnGetter() {
        Item item = build(5, 10, null);
        assertThrows(InvariantViolationException.class, item::getDelivery);
    }

    @Test
    void required_constructorArgs_mustNotBeNull() {
        UUID id = UUID.randomUUID();
        UUID cat = UUID.randomUUID();
        UUID seller = UUID.randomUUID();
        Money price = new Money(BigDecimal.ONE, "USD");
        DeliveryInfo delivery = new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD"));

        assertThrows(NullPointerException.class, () -> new Item(null, cat, seller, "n", price, null, 1, 1, delivery));
        assertThrows(NullPointerException.class, () -> new Item(id, null, seller, "n", price, null, 1, 1, delivery));
        assertThrows(NullPointerException.class, () -> new Item(id, cat, null, "n", price, null, 1, 1, delivery));
        assertThrows(NullPointerException.class, () -> new Item(id, cat, seller, null, price, null, 1, 1, delivery));
        assertThrows(NullPointerException.class, () -> new Item(id, cat, seller, "n", null, null, 1, 1, delivery));
    }
}