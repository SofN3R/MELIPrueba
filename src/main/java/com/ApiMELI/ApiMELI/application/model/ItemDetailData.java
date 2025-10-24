package com.ApiMELI.ApiMELI.application.model;

import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import com.ApiMELI.ApiMELI.domain.model.*;

import java.util.List;
import java.util.UUID;

/**
 * Application model para el caso de uso de detalle de Item.
 * No es DTO ni entidad de dominio; solo agrupa datos de distintos puertos.
 */
public final class ItemDetailData {

    private final UUID itemId;
    private final String name;
    private final Money price;
    private final String description;
    private final int stock;
    private final int returnWindowDays;
    private final Category category;
    private final Seller seller;
    private final DeliveryInfo deliveryInfo;
    private final List<Image> images;
    private final List<ProductReview> reviews;
    private final AttributesView attributesView;
    private final List<ItemVariant> itemVariants;

    public ItemDetailData(UUID itemId, String name, Money price, String description, int stock, int returnWindowDays, Category category, Seller seller, DeliveryInfo deliveryInfo,
                          List<Image> images,
                          List<ProductReview> reviews,
                          AttributesView attributesView, List<ItemVariant> itemVariants) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
        this.returnWindowDays = returnWindowDays;
        this.category = category;
        this.seller = seller;
        this.deliveryInfo = deliveryInfo;
        this.images = images == null ? List.of() : List.copyOf(images);
        this.reviews = reviews == null ? List.of() : List.copyOf(reviews);
        this.attributesView = attributesView;
        this.itemVariants = itemVariants;
    }

    public UUID getItemId() { return itemId; }
    public String getName() { return name; }
    public Money getPrice() { return price; }
    public String getDescription() { return description; }
    public int getStock() { return stock; }
    public int getReturnWindowDays() { return returnWindowDays; }
    public Category getCategory() { return category; }
    public Seller getSeller() { return seller; }
    public DeliveryInfo getDeliveryInfo() { return deliveryInfo; }
    public List<Image> getImages() { return images; }
    public List<ProductReview> getReviews() { return reviews; }
    public AttributesView getAttributesView() { return attributesView; }
    public List<ItemVariant> getItemVariants() { return itemVariants; }
}