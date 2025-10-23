package com.ApiMELI.ApiMELI.application.model;

import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.model.*;

import java.util.List;
import java.util.Objects;

/**
 * Application model para el caso de uso de detalle de Item.
 * No es DTO ni entidad de dominio; solo agrupa datos de distintos puertos.
 */
public final class ItemDetailData {

    private final Item item;
    private final Category category;
    private final Seller seller;
    private final DeliveryInfo deliveryInfo;
    private final List<Image> images;
    private final List<ProductReview> reviews;
    private final AttributesView attributesView;
    private final List<ItemVariant> itemVariants;

    public ItemDetailData(Item item, Category category, Seller seller, DeliveryInfo deliveryInfo,
                          List<Image> images,
                          List<ProductReview> reviews,
                          AttributesView attributesView, List<ItemVariant> itemVariants) {
        this.item = Objects.requireNonNull(item, "item must not be null");
        this.category = category;
        this.seller = seller;
        this.deliveryInfo = deliveryInfo;
        this.images = images == null ? List.of() : List.copyOf(images);
        this.reviews = reviews == null ? List.of() : List.copyOf(reviews);
        this.attributesView = attributesView;
        this.itemVariants = itemVariants;
    }

    public Item getItem() { return item; }
    public List<Image> getImages() { return images; }
    public List<ProductReview> getReviews() { return reviews; }
    public AttributesView getAttributesView() { return attributesView; }
}