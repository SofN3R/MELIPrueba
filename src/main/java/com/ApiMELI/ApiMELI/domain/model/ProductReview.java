package com.ApiMELI.ApiMELI.domain.model;


import com.ApiMELI.ApiMELI.domain.VO.Rating;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class ProductReview {
    private final UUID id;
    private final UUID itemId;
    private final String authorId;
    private final String message;
    private final Rating rating;
    private final Instant createdAt;

    public ProductReview(UUID id, UUID itemId, String authorId, String message, Rating rating, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.itemId = Objects.requireNonNull(itemId, "itemId must not be null");
        this.authorId = Objects.requireNonNull(authorId, "authorId must not be null");
        this.message = message;
        this.rating = Objects.requireNonNull(rating, "rating must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
    }

    public UUID getId() { return id; }
    public UUID getItemId() { return itemId; }
    public String getAuthorId() { return authorId; }
    public String getMessage() { return message; }
    public Rating getRating() { return rating; }
    public Instant getCreatedAt() { return createdAt; }
}
