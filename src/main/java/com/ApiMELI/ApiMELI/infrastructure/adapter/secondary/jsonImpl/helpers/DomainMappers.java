package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers;

import com.ApiMELI.ApiMELI.domain.VO.*;
import com.ApiMELI.ApiMELI.domain.model.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.Parsers.*;

/**
 * Helper class to map domain objects from JSON to domain objects.
 */
public class DomainMappers {


    private DomainMappers() {}


    public static Seller toDomainSeller(SellerDoc d) {
        Location location = toLocation(d.location);
        Rating rating = toDomainRating(d.sellerRating);
        return new Seller(
                uuid(d.id),
                d.name,
                d.totalItemsSold != null ? d.totalItemsSold : 0,
                location,
                rating,
                null // distinction se calcula desde Seller.getDistinction()
        );
    }

    public static Category toDomainCategory(CategoryDoc d) {
        return new Category(
                uuid(d.id),
                d.name,
                d.description
        );
    }

    public static Image toDomainImage(ImageDoc d) {
        return new Image(
                uuid(d.id),
                uuid(d.itemId),
                requireNonBlank(d.url, "url"),
                d.altText,
                Math.max(d.position, 0)
        );
    }


    public static GeneralAttributes toDomainGeneralAttributes(GeneralAttributesDoc d) {
        if (d == null) return new GeneralAttributes(null, null, null);
        return new GeneralAttributes(
                d.brand == null ? null : d.brand.trim(),
                d.color == null ? null : d.color.trim(),
                d.model == null ? null : d.model.trim()
        );
    }

    public static SpecialAttribute toDomainSpecialAttribute(SpecialAttributeDoc d) {
        return getSpecialAttribute(d);
    }

    public static SpecialAttribute getSpecialAttribute(SpecialAttributeDoc d) {
        return new SpecialAttribute(
                uuid(d.id),
                uuid(d.categoryId),
                d.unit,
                d.name,
                d.value);
    }

    public static AttributesView toDomainAttributesView(AttributesViewDoc d) {
        // General (VO)
        GeneralAttributes gnr = toDomainGeneralAttributes(d.generalAttributes);
        List<SpecialAttribute> spcList = new ArrayList<>();
        if (d.specialAttributes != null) {
            for (SpecialAttributeDoc sa : d.specialAttributes) {
                SpecialAttribute spc = toDomainSpecialAttribute(sa);
                spcList.add(spc);
            }
        }
        return new AttributesView(
                uuid(d.id),
                uuid(d.itemId),
                gnr,
                spcList
        );

    }

    public static ItemVariant toDomainItemVariant(ItemVariantDoc d) {
        return new ItemVariant(
                uuid(d.id),
                uuid(d.attributeViewId),
                d.color,
                d.size,
                d.sku,
                d.stockVariant
        );
    }

    public static ProductReview toDomainReview(ProductReviewDoc d) {
        return new ProductReview(
                uuid(d.id),
                uuid(d.itemId),
                d.authorUserId,
                d.message,
                toDomainRating(d.rating),
                instant(d.createdAt)
        );
    }

    public static Money toDomainMoney(MoneyDoc m) {
        if (m == null) return null;
        return new Money(new BigDecimal(requireNonBlank(m.amount, "amount")),
                requireNonBlank(m.currency, "currency"));
    }

    public static DeliveryInfo toDomainDelivery(DeliveryInfoDoc d) {
        if (d == null) return null;
        return new DeliveryInfo(
                localDate(d.estimatedDate),
                toDomainMoney(d.shippingCost),
                toDomainMoney(d.importCost)
        );
    }


    private static Location toLocation(LocationDoc l) {
        if (l == null) return null;
        return new Location(
                l.country,
                l.region,
                l.city,
                l.address
        );
    }

    private static Rating toDomainRating(RatingDoc r) {
        if (r == null) return new Rating(0.0, 0, 0);
        int ratingValue;
        try {
            // ratingValue puede venir null o como String en algunos JSON
            if (r.ratingValue == null) {
                ratingValue = 0;
            } else {
                ratingValue = r.ratingValue;
            }
        } catch (Exception ignore) {
            ratingValue = 0;
        }
        double avg = r.average == null ? 0.0 : r.average;
        int cnt = r.count == null ? 0 : r.count;
        return new Rating(avg, cnt, ratingValue);
    }


}
