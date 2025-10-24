package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

/**
 * Helper class to load JSON resources.
 */
public class JsonLoader {
    private final ObjectMapper mapper;

    public JsonLoader() {
        this.mapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public <T> List<T> loadList(String resourcePath, TypeReference<List<T>> type) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) return List.of();
            return mapper.readValue(is, type);
        } catch (Exception e) {
            throw new IllegalStateException("Error reading " + resourcePath, e);
        }
    }

    public ObjectMapper mapper() { return mapper; }
}
