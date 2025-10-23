package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers;

import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.GeneralAttributes;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import com.ApiMELI.ApiMELI.domain.VO.SpecialAttributeValue;
import com.ApiMELI.ApiMELI.domain.model.AttributesView;
import com.ApiMELI.ApiMELI.domain.model.Image;
import com.ApiMELI.ApiMELI.domain.model.ProductReview;
import com.ApiMELI.ApiMELI.domain.model.enums.RatingValue;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.InMemoryItemRepositoryImpl.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.JsonDocs.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.Parsers.*;

/*
 * Helper class to map domain objects from JSON to domain objects.
 */
public class DomainMappers {


    private DomainMappers() {}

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

    public static SpecialAttributeValue toDomainSpecialAttributeValue(SpecialAttributeDoc d) {
        if (d == null) return null;
        return new SpecialAttributeValue(
                requireNonBlank(d.name, "name"),
                requireNonBlank(d.value, "value")
        );
    }

    public static AttributesView toDomainAttributesView(AttributesViewDoc d) {
        if (d == null) return null;

        // General (VO)
        GeneralAttributes gnr = toDomainGeneralAttributes(d.generalAttributes);
        List<SpecialAttributeValue> spcList = new ArrayList<>();
        if (d.specialAttributes != null) {
            for (SpecialAttributeDoc sa : d.specialAttributes) {
                SpecialAttributeValue vo = toDomainSpecialAttributeValue(sa);
                if (vo != null) spcList.add(vo);
            }
        }

        return new AttributesView(
                uuid(d.itemId),
                gnr,
                spcList
        );

    }

    public static ProductReview toDomainReview(ProductReviewDoc d) {
        return new ProductReview(
                uuid(d.id),
                uuid(d.itemId),
                uuid(d.authorUserId),
                d.message,
                toRatingValue(d.productRating != null ? d.productRating.ratingValue : null),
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

    public static RatingValue toRatingValue(Integer v) {
        if (v == null) return RatingValue.ONE;
        return switch (v) {
            case 5 -> RatingValue.FIVE;
            case 4 -> RatingValue.FOUR;
            case 3 -> RatingValue.THREE;
            case 2 -> RatingValue.TWO;
            default -> RatingValue.ONE;
        };
    }
}
