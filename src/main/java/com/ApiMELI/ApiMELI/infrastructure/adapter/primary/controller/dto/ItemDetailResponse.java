package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto;


import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/*
 * DTO for the Item detail use case.
 */
@Getter
@Setter
public class ItemDetailResponse {
    public UUID idItem;
    public String name;
    public MoneyDto price;
    public String description;
    public int stock;
    public int returnWindowDays;

    public CategoryDto category;
    public SellerDto seller;
    public DeliveryInfoDto deliveryInfo;

    public List<ImageDto> images;
    public List<ProductReviewDto> productReviews;

    public AttributeViewDto attributeView;

    public List<ItemVariantDto> itemVariants;


    // Nested DTOs
    public static final class CategoryDto {
        public UUID id;
        public String displayName; // nombre a mostrar de la categoría
    }

    public static final class SellerDto {
        public UUID id;
        public String displayName;
        public int totalItemsSold;
        public RatingDto sellerRating; // VO de Rating expuesto
        public String distinction;
        public LocationDto location;

        public static final class LocationDto {
            public String country;
            public String city;
        }
    }

    public static final class DeliveryInfoDto {
        public LocalDate estimatedDate;
        public MoneyDto shippingCost;
        public MoneyDto importCost;
    }

    public static final class MoneyDto {
        public String amount;
        public String currency;
    }

    public static final class ImageDto {
        public String url;
        public String altText;
        public int position;
    }

    public static final class ProductReviewDto {
        public UUID id;
        public UUID authorUserId;
        public String message;
        public int ratingValue; // 1..5
        public RatingDto rating; // VO de Rating expuesto
        public Instant createdAt;


    }

    public static final class RatingDto {
        public double average;
        public int count;
        public int ratingValue;
    }

    public static final class AttributeViewDto {
        public UUID id; // identificador de la vista/atributos si aplica
        public GeneralAttributesDto generalAttributes;
        public List<SpecialAttributeValueDto> specialAttributesList;

        public static final class GeneralAttributesDto {
            public String brand;
            public String model;
            public String color;
        }

        public static final class SpecialAttributeValueDto {
            public UUID id;
            public UUID categoryId;
            public String displayName;
            public String value;
            public String unit;
        }
    }

    public static final class ItemVariantDto {
        public UUID id;
        public String color;
        public String size;
        public String sku;
        public String stockVariant;
    }
}
