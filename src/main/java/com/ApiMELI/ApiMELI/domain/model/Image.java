package com.ApiMELI.ApiMELI.domain.model;

import java.util.Objects;
import java.util.UUID;

public final class Image {
    private final UUID id;
    private final UUID itemId;
    private final String url;
    private final String altText;
    private final int position;

    public Image(UUID id, UUID itemId, String url, String altText, int position) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.itemId = Objects.requireNonNull(itemId, "itemId must not be null");
        this.url = Objects.requireNonNull(url, "url must not be null");
        this.altText = altText;
        this.position = position;
    }

    public UUID getId() { return id; }
    public UUID getItemId() { return itemId; }
    public String getUrl() { return url; }
    public String getAltText() { return altText; }
    public int getPosition() { return position; }
}
