package com.ApiMELI.ApiMELI.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class ItemVariant {
    private final UUID id;
    private final UUID attributeViewId;
    private final String color;
    private final String size;
    private final String sku;
    private final String stockVariant;

    public ItemVariant(UUID id, UUID attributeViewId, String color, String size, String sku, String stockVariant) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.attributeViewId = attributeViewId;
        this.color = trimOrNull(color);
        this.size = trimOrNull(size);
        this.sku = sku;
        this.stockVariant = stockVariant;
    }

    public UUID getId() { return id; }
    public UUID getAttributeViewId() { return attributeViewId; }
    public String getColor() { return color; }
    public String getSize() { return size; }
    public String getSku() { return sku; }
    public String getStockVariant() { return stockVariant; }

    private static String trimOrNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() ? null : t;
    }

}
