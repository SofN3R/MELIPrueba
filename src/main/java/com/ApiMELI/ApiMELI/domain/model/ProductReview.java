package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.model.enums.RatingValue;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class ProductReview {
    private final UUID id;
    private final UUID itemId;
    private final UUID authorId;
    private final String message;
    private final RatingValue rating;
    private final Instant createdAt;

    public ProductReview(UUID id, UUID itemId, UUID authorId, String message, RatingValue rating, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.itemId = Objects.requireNonNull(itemId, "itemId must not be null");
        this.authorId = Objects.requireNonNull(authorId, "authorId must not be null");
        this.message = message;
        this.rating = Objects.requireNonNull(rating, "rating must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
    }

    public UUID getId() { return id; }
    public UUID getItemId() { return itemId; }
    public UUID getAuthorId() { return authorId; }
    public String getMessage() { return message; }
    public RatingValue getRating() { return rating; }
    public Instant getCreatedAt() { return createdAt; }
}
