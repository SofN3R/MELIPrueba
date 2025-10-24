package com.ApiMELI.ApiMELI.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class SpecialAttribute {
    private final UUID id;
    private final UUID categoryId;
    private final String unit;
    private final String name;
    private final String value;

    public SpecialAttribute(UUID id, UUID categoryId, String unit, String name, String value) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.categoryId = Objects.requireNonNull(categoryId, "categoryId must not be null");
        this.unit = unit;
        this.name = name;
        this.value = value;
    }
    public UUID getId() { return id; }
    public UUID getCategoryId() { return categoryId; }
    public String getUnit() { return unit; }
    public String getName() { return name; }
    public String getValue() { return value; }
}
