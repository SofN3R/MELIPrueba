package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.GeneralAttributes;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class AttributesView {
    private final UUID itemId;
    private final GeneralAttributes gnrAttributes; // General attributes (brand, model, color textual, etc.)
    private final List<SpecialAttribute> spcAttributes; // Special attributes flattened as key->value

    public AttributesView(UUID itemId, GeneralAttributes gnrAttributes, List<SpecialAttribute> spcAttributes) {
        this.itemId = Objects.requireNonNull(itemId, "itemId must not be null");
        this.gnrAttributes = gnrAttributes;
        this.spcAttributes = spcAttributes;
    }

    public UUID getItemId() { return itemId; }
    public GeneralAttributes getGnrAttributes() { return gnrAttributes; }
    public List<SpecialAttribute> getSpcAttributes() { return spcAttributes; }
}
