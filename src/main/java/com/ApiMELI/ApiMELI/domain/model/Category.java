package com.ApiMELI.ApiMELI.domain.model;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class Category {
    private final UUID id;
    private final String name;
    private final String description;

    public Category(UUID id, String name, String description) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.description = description;

    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
}
