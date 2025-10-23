package com.ApiMELI.ApiMELI.domain.model;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class SpecialAttributeDefinition {
    private final UUID id;
    private final UUID categoryId;
    private final String key;          // e.g., "size", "fabricMaterial", "gender"
    private final String displayName;
    private final AttributeDataType dataType;
    private final String unit;         // optional: "cm", "GB"
    private final boolean required;

    public SpecialAttributeDefinition(UUID id,
                                       UUID categoryId,
                                       String key,
                                       String displayName,
                                       AttributeDataType dataType,
                                       String unit,
                                       boolean required,
                                       List<String> allowedValues) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.categoryId = Objects.requireNonNull(categoryId, "categoryId must not be null");
        this.key = Objects.requireNonNull(key, "key must not be null");
        this.displayName = Objects.requireNonNull(displayName, "displayName must not be null");
        this.dataType = Objects.requireNonNull(dataType, "dataType must not be null");
        this.unit = unit;
        this.required = required;
    }

    public UUID getId() { return id; }
    public UUID getCategoryId() { return categoryId; }
    public String getKey() { return key; }
    public String getDisplayName() { return displayName; }
    public AttributeDataType getDataType() { return dataType; }
    public String getUnit() { return unit; }
    public boolean isRequired() { return required; }

}
