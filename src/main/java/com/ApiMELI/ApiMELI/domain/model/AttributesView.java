package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.GeneralAttributes;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class AttributesView {
    private final UUID id;
    private final UUID itemId;
    private final GeneralAttributes gnrAttributes; // General attributes (brand, model, color textual, etc.)
    private final List<SpecialAttribute> specialAttributesList; // Special attributes flattened as key->value

    public AttributesView(UUID id, UUID itemId, GeneralAttributes gnrAttributes, List<SpecialAttribute> specialAttributesList) {
        this.id = id;
        this.itemId = Objects.requireNonNull(itemId, "itemId must not be null");
        this.gnrAttributes = gnrAttributes;
        this.specialAttributesList = specialAttributesList;
    }

    public UUID getId() { return id; }
    public UUID getItemId() { return itemId; }
    public GeneralAttributes getGnrAttributes() { return gnrAttributes; }
    public List<SpecialAttribute> getSpecialAttributesList() { return specialAttributesList; }
}
