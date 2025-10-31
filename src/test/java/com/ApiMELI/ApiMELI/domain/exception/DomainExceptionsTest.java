package com.ApiMELI.ApiMELI.domain.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DomainExceptionsTest {

    @Test
    void validationException_messageAndCause() {
        ValidationException ex = new ValidationException("bad input");
        assertEquals("bad input", ex.getMessage());

        Throwable cause = new IllegalArgumentException("x");
        ValidationException ex2 = new ValidationException("bad input", cause);
        assertEquals("bad input", ex2.getMessage());
        assertEquals(cause, ex2.getCause());
    }

    @Test
    void invariantViolationException_messageAndCause() {
        InvariantViolationException ex = new InvariantViolationException("rule broken");
        assertEquals("rule broken", ex.getMessage());

        Throwable cause = new IllegalStateException("y");
        InvariantViolationException ex2 = new InvariantViolationException("rule broken", cause);
        assertEquals("rule broken", ex2.getMessage());
        assertEquals(cause, ex2.getCause());
    }
}