package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.GeneralAttributes;
import com.ApiMELI.ApiMELI.domain.VO.SpecialAttributeValue;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public final class AttributesView {
    private final UUID itemId;
    private final GeneralAttributes gnrAttributes; // General attributes (brand, model, color textual, etc.)
    private final List<SpecialAttributeValue> spcAttributes; // Special attributes flattened as key->value

    public AttributesView(UUID itemId, GeneralAttributes gnrAttributes, List<SpecialAttributeValue> spcAttributes) {
        this.itemId = Objects.requireNonNull(itemId, "itemId must not be null");
        this.gnrAttributes = gnrAttributes;
        this.spcAttributes = spcAttributes;
    }

    public UUID getItemId() { return itemId; }
    public GeneralAttributes getGnrAttributes() { return gnrAttributes; }
    public List<SpecialAttributeValue> getSpcAttributes() { return spcAttributes; }
}
