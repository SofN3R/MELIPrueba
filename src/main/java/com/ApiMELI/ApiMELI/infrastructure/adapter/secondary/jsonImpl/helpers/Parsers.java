package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers;

import com.ApiMELI.ApiMELI.domain.exception.ValidationException;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * Helper class to parse JSON strings.
 */
public class Parsers {
    private Parsers() {}

    public static UUID uuid(String s) {
        if (s == null) return null;
        try {
            return UUID.fromString(s);
        } catch (IllegalArgumentException ex) {
            throw new ValidationException("Invalid UUID format: '" + s + "'");
        }
    }

    public static LocalDate localDate(String s) {
        if (s == null) return null;
        try {
            return LocalDate.parse(s);
        } catch (Exception ex) {
            throw new ValidationException("Invalid LocalDate format: '" + s + "'");
        }
    }

    public static Instant instant(String s) {
        if (s == null) return null;
        try {
            return Instant.parse(s);
        } catch (Exception ex) {
            throw new ValidationException("Invalid Instant format: '" + s + "'");
        }
    }

    public static String requireNonBlank(String v, String field) {
        String t = Objects.requireNonNull(v, field + " must not be null").trim();
        if (t.isEmpty()) throw new IllegalArgumentException(field + " must not be blank");
        return t;
    }
}
