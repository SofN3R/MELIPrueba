package com.ApiMELI.ApiMELI.domain.model;

import java.util.UUID;

public final class SpecialAttribute {
    private final UUID id;
    private final UUID categoryId;
    private final String unit;
    private final String displayName;
    private final String value;

    public SpecialAttribute(UUID id, UUID categoryId, String unit, String displayName, String value) {
        this.id = id;
        this.categoryId = categoryId;
        this.unit = unit;
        this.displayName = displayName;
        this.value = value;
    }
    public UUID getId() { return id; }
    public UUID getCategoryId() { return categoryId; }
    public String getUnit() { return unit; }
    public String getDisplayName() { return displayName; }
    public String getValue() { return value; }
}
