package com.ApiMELI.ApiMELI.application.usecase;

import com.ApiMELI.ApiMELI.application.model.ItemDetailData;
import com.ApiMELI.ApiMELI.domain.exception.EntityNotFoundException;
import com.ApiMELI.ApiMELI.domain.exception.InvariantViolationException;
import com.ApiMELI.ApiMELI.domain.exception.ValidationException;
import com.ApiMELI.ApiMELI.domain.model.AttributesView;
import com.ApiMELI.ApiMELI.domain.model.Category;
import com.ApiMELI.ApiMELI.domain.model.Image;
import com.ApiMELI.ApiMELI.domain.model.ItemVariant;
import com.ApiMELI.ApiMELI.domain.model.ProductReview;
import com.ApiMELI.ApiMELI.domain.model.Seller;
import com.ApiMELI.ApiMELI.domain.port.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Application use case: retrieve an Item by its identifier.
 * Depends only on the domain port (ItemRepository), not on any concrete adapter.
 */
@Service
public final class ItemDetailUseCase {

    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final SellerRepository sellerRepository;
    private final ImageRepository imageRepository;
    private final ReviewRepository reviewRepository;
    private final AttributesViewRepository attributesViewRepository;
    private final ItemVariantRepository itemVariantRepository;

    public ItemDetailUseCase(ItemRepository itemRepository,
                             CategoryRepository categoryRepository,
                             SellerRepository sellerRepository,
                             ImageRepository imageRepository,
                             ReviewRepository reviewRepository,
                             AttributesViewRepository attributesViewRepository,
                             ItemVariantRepository itemVariantRepository) {
        this.itemRepository = itemRepository;
        this.categoryRepository = categoryRepository;
        this.sellerRepository = sellerRepository;
        this.imageRepository = imageRepository;
        this.reviewRepository = reviewRepository;
        this.attributesViewRepository = attributesViewRepository;
        this.itemVariantRepository = itemVariantRepository;
    }

    public Optional<ItemDetailData> execute(UUID itemId) {
        if (itemId == null) throw new ValidationException("id must not be null");
        return itemRepository.findById(itemId).map(item -> {
            Category category = categoryRepository.findById(item.getCategoryId()).orElseThrow(() -> new EntityNotFoundException("Category not found"));
            Seller seller = sellerRepository.findById(item.getSellerId()).orElseThrow(() -> new EntityNotFoundException("Seller not found"));

            // Related entities
            List<Image> images = imageRepository.findAllByItemId(itemId);
            List<ProductReview> reviews = reviewRepository.findAllByItemId(itemId);


            // if attributesView is null, fail
            AttributesView attributesView = attributesViewRepository.findByItemId(itemId).orElse(null);

            // if attributesView is null, then there are no variants
            UUID attributeViewId = attributesView != null ? attributesView.getId() : null;
            if (attributeViewId == null) {
                throw new InvariantViolationException("AttributesView not found for item " + itemId);
            }
            List<ItemVariant> variants = itemVariantRepository.findAllByAttributeViewId(attributeViewId);

            return new ItemDetailData(
                    item.getId(),
                    item.getName(),
                    item.getPrice(),
                    item.getDescription(),
                    item.getStock(),
                    item.getReturnWindowDays(),
                    category,
                    seller,
                    item.getDelivery(),
                    images,
                    reviews,
                    attributesView,
                    variants
            );
        });
    }
}
