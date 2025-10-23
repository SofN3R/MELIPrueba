package com.ApiMELI.ApiMELI.domain.model;

import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Money;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class Item {
    private final UUID id;
    private final UUID categoryId;
    private final UUID sellerId;
    private final String name;
    private final Money price;
    private final String description;
    private final int stock;
    private final int returnWindowDays;
    private final DeliveryInfo delivery;

    // Aggregations / projections
    private final List<Image> images;
    private final List<ProductReview> reviews;
    private final AttributesView attributes;

    public Item(UUID id,
                UUID categoryId,
                UUID sellerId,
                String name,
                Money price,
                String description,
                int stock,
                int returnWindowDays,
                DeliveryInfo delivery,
                List<Image> images,
                List<ProductReview> reviews,
                AttributesView attributes) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.categoryId = Objects.requireNonNull(categoryId, "categoryId must not be null");
        this.sellerId = Objects.requireNonNull(sellerId, "sellerId must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.price = Objects.requireNonNull(price, "price must not be null");
        this.description = description;
        this.stock = Math.max(stock, 0);
        this.returnWindowDays = Math.max(returnWindowDays, 0);
        this.delivery = delivery;
        this.images = images == null ? List.of() : List.copyOf(images);
        this.reviews = reviews == null ? List.of() : List.copyOf(reviews);
        this.attributes = attributes;
    }

    public UUID getId() { return id; }
    public UUID getCategoryId() { return categoryId; }
    public UUID getSellerId() { return sellerId; }
    public String getName() { return name; }
    public Money getPrice() { return price; }
    public String getDescription() { return description; }
    public int getStock() { return stock; }
    public int getReturnWindowDays() { return returnWindowDays; }
    public DeliveryInfo getDelivery() { return delivery; }
    public List<Image> getImages() { return images; }
    public List<ProductReview> getReviews() { return reviews; }
    public AttributesView getAttributes() { return attributes; }




}
