package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.ProductReview;
import com.ApiMELI.ApiMELI.domain.port.ReviewRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.ProductReviewDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

/**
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
                .map(DomainMappers::toDomainReview)
                .toList();

        this.reviewsByItemId = all.stream()
                .collect(Collectors.groupingBy(ProductReview::getItemId));
    }

    @Override
    public List<ProductReview> findAllByItemId(UUID itemId) {
        if (itemId == null) return List.of();
        return reviewsByItemId.getOrDefault(itemId, List.of()).stream()
                .sorted(Comparator.comparing(ProductReview::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }


}
