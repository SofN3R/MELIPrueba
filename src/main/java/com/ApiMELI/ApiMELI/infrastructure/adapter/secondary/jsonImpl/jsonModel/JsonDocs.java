package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel;

import java.util.List;

/*
 * This class is used to store the JSON documents.
 */
public final class JsonDocs {

    public static final class ItemDoc {
        public String id;
        public String categoryId;
        public String sellerId;
        public String name;
        public MoneyDoc price;
        public String description;
        public Integer stock;
        public Integer returnWindowDays;
        public DeliveryInfoDoc delivery;
    }

    public static final class CategoryDoc {
        public String id;
        public String name;
        public String description;
    }

    public static final class SellerDoc {
        public String id;
        public String name;
        public Integer totalItemsSold;
        public LocationDoc location;
        public RatingDoc sellerRating;
    }

    public static final class DeliveryInfoDoc {
        public String estimatedDate;
        public MoneyDoc shippingCost;
        public MoneyDoc importCost;
    }

    public static final class RatingDoc {
        public Integer ratingValue;
    }

    public static final class LocationDoc {
        public String country;
        public String region;
        public String city;
        public String address;
    }

     public static final class MoneyDoc {
        public String amount;
        public String currency;
    }

     public static final class ImageDoc {
        public String id;
        public String itemId;
        public String url;
        public String altText;
        public int position;
    }

     public static final class ItemVariantDoc {
        public String id;
        public String attributeViewId; // FK hacia attributes-view.id
        public String color;
        public String size;
        public String sku;
        public String stockVariant;
    }

     public static final class ProductReviewDoc {
        public String id;
        public String itemId;
        public String authorUserId;
        public String message;
        public RatingDoc productRating; // 1..5
        public String createdAt;    // ISO-8601 (Instant)
    }

     public static final class AttributesViewDoc {
        public String id;                 // id del attributes view (opcional)
        public String itemId;             // FK al item
        public GeneralAttributesDoc generalAttributes;      // { brand, model, color }
        public List<SpecialAttributeDoc> specialAttributes; // lista de atributos especiales
    }

     public static final class GeneralAttributesDoc {
        public String brand;
        public String model;
        public String color;
    }

     public static final class SpecialAttributeDoc {
        public String id;
        public String categoryId;
        public String name;
        public String value;
        public String unit;
    }

     public JsonDocs() {}
}
