package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.Rating;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ProductReviewTest {

    @Test
    void constructs_withRequiredFields() {
        var pr = new ProductReview(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "user-1",
                "nice",
                new Rating(4.0, 1, 5),
                Instant.now()
        );
        assertNotNull(pr.getId());
        assertNotNull(pr.getItemId());
        assertEquals("user-1", pr.getAuthorId());
        assertEquals("nice", pr.getMessage());
        assertNotNull(pr.getRating());
        assertNotNull(pr.getCreatedAt());
    }

    @Test
    void requiredArgs_mustNotBeNull() {
        UUID id = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();
        assertThrows(NullPointerException.class, () ->
                new ProductReview(null, itemId, "a", "m", null, Instant.now()));
        assertThrows(NullPointerException.class, () ->
                new ProductReview(id, null, "a", "m", null, Instant.now()));
        assertThrows(NullPointerException.class, () ->
                new ProductReview(id, itemId, null, "m", null, Instant.now()));
        assertThrows(NullPointerException.class, () ->
                new ProductReview(id, itemId, "a", "m", null, Instant.now()));
        assertThrows(NullPointerException.class, () ->
                new ProductReview(id, itemId, "a", "m", null, null));
    }
}