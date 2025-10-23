package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.SpecialAttributeValue;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class Category {
    private final UUID id;
    private final String name;
    private final String description;
    private final List<SpecialAttributeValue> specialAttributesList;

    public Category(UUID id, String name, String description, List<SpecialAttributeValue> specialAttributesList) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.description = description;
        this.specialAttributesList = specialAttributesList == null ? List.of() : List.copyOf(specialAttributesList);
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<SpecialAttributeValue> getSpecialAttributesList() {
        return specialAttributesList;
    }
}
