package com.ApiMELI.ApiMELI.domain.port;

import com.ApiMELI.ApiMELI.domain.model.ProductReview;

import java.util.List;
import java.util.UUID;

public interface ReviewRepository {
    List<ProductReview> findAllByItemId(UUID itemId);
}
