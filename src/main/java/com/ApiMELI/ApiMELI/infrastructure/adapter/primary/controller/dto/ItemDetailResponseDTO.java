package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * DTO for the Item detail use case.
 */
@Getter
@Setter
@Schema(name = "ItemDetailResponse", description = "Aggregated item detail view")
public class ItemDetailResponseDTO {
    @Schema(description = "Item identifier", example = "b5b65c9e-d3c1-4441-9423-19e9187c936d")
    public UUID itemId;

    @Schema(description = "Display name", example = "Xiaomi Redmi Note 14 16gb RAM Cámara 108mpx - Gris")
    public String displayName;

    @Schema(description = "Price")
    public MoneyDto price;

    @Schema(description = "Item description", example = "Diseño elegante y rendimiento potente...")
    public String description;

    @Schema(description = "Available stock", example = "25")
    public int stock;

    @Schema(description = "Return window in days", example = "30")
    public int returnWindowDays;

    @Schema(description = "Category")
    public CategoryDto category;

    @Schema(description = "Seller")
    public SellerDto seller;

    @Schema(description = "Delivery information")
    public DeliveryInfoDto deliveryInfo;

    @Schema(description = "Image gallery")
    public List<ImageDto> images;

    @Schema(description = "Customer reviews")
    public List<ProductReviewDto> productReviews;

    @Schema(description = "Attributes view")
    public AttributeViewDto attributeView;

    @Schema(description = "Available variants")
    public List<ItemVariantDto> itemVariants;

    @Schema(name = "Category")
    public static final class CategoryDto {
        @Schema(description = "Category id", example = "c5caeba6-b871-45a8-9112-25f81a90450a")
        public UUID id;
        @Schema(description = "Category display name", example = "Tecnología")
        public String displayName;
    }

    @Schema(name = "Seller")
    public static final class SellerDto {
        @Schema(description = "Seller id", example = "6c38ae8e-6f38-4aca-92d1-7a18e2b1d471")
        public UUID id;
        @Schema(description = "Seller display name", example = "Xiaomi")
        public String displayName;
        @Schema(description = "Total items sold", example = "15680")
        public int totalItemsSold;
        @Schema(description = "Rating summary")
        public RatingDto sellerRating;
        @Schema(description = "Distinction badge", example = "MercadoLíder Platinum")
        public String distinction;
        @Schema(description = "Seller location")
        public LocationDto location;

        @Schema(name = "Location")
        public static final class LocationDto {
            @Schema(example = "US") public String country;
            @Schema(example = "New York") public String city;
        }
    }

    @Schema(name = "DeliveryInfo")
    public static final class DeliveryInfoDto {
        @Schema(description = "Estimated delivery date", example = "2025-11-10")
        public LocalDate estimatedDate;
        public MoneyDto shippingCost;
        public MoneyDto importCost;
    }

    @Schema(name = "Money")
    public static final class MoneyDto {
        @Schema(example = "1350750") public String amount;
        @Schema(example = "COP") public String currency;
    }

    @Schema(name = "Image")
    public static final class ImageDto {
        @Schema(example = "https://images.pexels.com/photos/336948/pexels-photo-336948.jpeg")
        public String url;
        @Schema(example = "Side view") public String altText;
        @Schema(example = "0") public int position;
    }

    @Schema(name = "ProductReview")
    public static final class ProductReviewDto {
        @Schema(example = "3a45dcec-6e22-4b2c-8548-3041e2772654")
        public UUID id;
        public UUID itemId;
        @Schema(example = "99999999-9999-9999") public String authorUserId;
        @Schema(example = "La batería dura más de 20 días!") public String message;
        @Schema(description = "Rating value 1..5", example = "4") public int ratingValue;
        public RatingDto rating;
        public Instant createdAt;

    }

    @Schema(name = "Rating")
    public static final class RatingDto {
        @Schema(example = "4.2") public double average;
        @Schema(example = "15681") public int count;
        @Schema(example = "4") public int ratingValue;
    }

    @Schema(name = "AttributeView")
    public static final class AttributeViewDto {
        public UUID id;
        public UUID itemId;
        @Schema(description = "General attributes (brand, model, color)")
        public GeneralAttributesDto generalAttributes;
        @Schema(description = "List of special attributes")
        public List<SpecialAttributeDto> specialAttributesList;

        @Schema(name = "GeneralAttributes")
        public static final class GeneralAttributesDto {
            @Schema(example = "Xiaomi") public String brand;
            @Schema(example = "K6-N78") public String model;
            @Schema(example = "Gris") public String color;
        }

        @Schema(name = "SpecialAttribute")
        public static final class SpecialAttributeDto {
            public UUID id;
            public UUID categoryId;
            @Schema(example = "Pantalla") public String displayName;
            @Schema(example = "Tamaño: 6'65,Frecuencia: 120 Hz") public String value;
            public String unit;
        }
    }

    @Schema(name = "ItemVariant")
    public static final class ItemVariantDto {
        public UUID id;
        public UUID attributeViewId;
        @Schema(example = "Azul oscuro") public String color;
        @Schema(example = "M") public String size;
        @Schema(example = "ITEM-02-AZL-XM") public String sku;
        @Schema(example = "78") public String stockVariant;
    }
}
