package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/*
 * Helper class to parse JSON strings.
 */
public class Parsers {
    private Parsers() {}

    public static UUID uuid(String s) { return s == null ? null : UUID.fromString(s); }
    public static LocalDate localDate(String s) { return s == null ? null : LocalDate.parse(s); }
    public static Instant instant(String s) { return s == null ? null : Instant.parse(s); }

    public static String requireNonBlank(String v, String field) {
        String t = Objects.requireNonNull(v, field + " must not be null").trim();
        if (t.isEmpty()) throw new IllegalArgumentException(field + " must not be blank");
        return t;
    }
}
