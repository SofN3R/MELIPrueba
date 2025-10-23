package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.ProductReview;
import com.ApiMELI.ApiMELI.domain.model.enums.RatingValue;
import com.ApiMELI.ApiMELI.domain.port.ReviewRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.ProductReviewDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

/*
 *  Class that implements the ReviewRepositoryImpl interface.
 */
@Repository
public class ReviewRepositoryImpl implements ReviewRepository {
    private final Map<UUID, List<ProductReview>> reviewsByItemId;

    public ReviewRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<ProductReviewDoc> docs = loader.loadList("/data/product-reviews.json",
                new TypeReference<List<ProductReviewDoc>>() {});

        List<ProductReview> all = docs.stream()
                .filter(Objects::nonNull)
                .map(this::toDomain)
                .toList();

        this.reviewsByItemId = all.stream()
                .collect(Collectors.groupingBy(ProductReview::getItemId));
    }

    @Override
    public List<ProductReview> findAllByItemId(UUID itemId) {
        if (itemId == null) return List.of();
        // Puedes ordenar por createdAt descendente, si lo deseas
        return reviewsByItemId.getOrDefault(itemId, List.of()).stream()
                .sorted(Comparator.comparing(ProductReview::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    private ProductReview toDomain(ProductReviewDoc d) {
        UUID id = UUID.fromString(d.id);
        UUID itemId = UUID.fromString(d.itemId);
        UUID authorId = UUID.fromString(d.authorUserId);
        String message = d.message;
        RatingValue rating = toRatingValue(d.productRating != null ? d.productRating.ratingValue : null);
        Instant createdAt = d.createdAt != null ? Instant.parse(d.createdAt) : Instant.EPOCH;
        return new ProductReview(id, itemId, authorId, message, rating, createdAt);
    }

    private RatingValue toRatingValue(Integer v) {
        if (v == null) return RatingValue.ONE;
        return switch (v) {
            case 5 -> RatingValue.FIVE;
            case 4 -> RatingValue.FOUR;
            case 3 -> RatingValue.THREE;
            case 2 -> RatingValue.TWO;
            default -> RatingValue.ONE;
        };
    }
}
