package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.mapper;

import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import com.ApiMELI.ApiMELI.domain.VO.Rating;
import com.ApiMELI.ApiMELI.domain.model.AttributesView;
import com.ApiMELI.ApiMELI.domain.model.Image;
import com.ApiMELI.ApiMELI.domain.model.Item;
import com.ApiMELI.ApiMELI.domain.model.ProductReview;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto.ItemDetailResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ItemDetailMapStruct {

    @Mapping(target = "idItem", source = "id")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "deliveryInfo", source = "delivery")
    @Mapping(target = "images", source = "images")
    @Mapping(target = "productReviews", source = "reviews")
    @Mapping(target = "attributeView", source = "attributes")
    @Mapping(target = "category.id", source = "categoryId")
    @Mapping(target = "category.displayName", ignore = true)
    @Mapping(target = "seller.id", source = "sellerId")
    @Mapping(target = "seller.displayName", ignore = true)
    @Mapping(target = "seller.totalItemsSold", ignore = true)
    @Mapping(target = "seller.sellerRating", ignore = true)
    @Mapping(target = "seller.distinction", ignore = true)
    @Mapping(target = "seller.location", ignore = true)
    @Mapping(target = "itemVariants", ignore = true)
    ItemDetailResponse toDto(Item item);

    // Money -> MoneyDto
    @Mapping(target = "amount", expression = "java(money.getAmount().toString())")
    @Mapping(target = "currency", source = "currencyCode")
    ItemDetailResponse.MoneyDto toDto(Money money);

    // DeliveryInfo -> DeliveryInfoDto
    @Mapping(target = "estimatedDate", source = "estimatedDate")
    @Mapping(target = "shippingCost", source = "shippingCost")
    @Mapping(target = "importCost", source = "importCost")
    ItemDetailResponse.DeliveryInfoDto toDto(DeliveryInfo deliveryInfo);

    // Image -> ImageDto
    @Mapping(target = "url", source = "url")
    @Mapping(target = "altText", source = "altText")
    @Mapping(target = "position", source = "position")
    ItemDetailResponse.ImageDto toDto(Image image);

    // ProductReview -> ProductReviewDto
    @Mapping(target = "id", source = "id")
    @Mapping(target = "authorUserId", source = "authorId")
    @Mapping(target = "message", source = "message")
    @Mapping(target = "ratingValue", expression = "java(review.getRating().getValue())")
    @Mapping(target = "rating", ignore = true)
    @Mapping(target = "createdAt", source = "createdAt")
    ItemDetailResponse.ProductReviewDto toDto(ProductReview review);

    // Rating VO -> RatingDto
    default ItemDetailResponse.RatingDto toDto(Rating r) {
        if (r == null) return null;
        ItemDetailResponse.RatingDto dto = new ItemDetailResponse.RatingDto();
        dto.average = r.getAverage();
        dto.count = r.getCount();
        dto.ratingValue = r.getRatingValue();
        return dto;
    }

    // AttributesView -> AttributeViewDto
    @Mapping(target = "id", source = "itemId")
    @Mapping(target = "generalAttributes", expression = "java(toDtoGeneral(av))")
    @Mapping(target = "specialAttributesList", ignore = true)
    ItemDetailResponse.AttributeViewDto toDto(AttributesView av);

    // Helper para generalAttributes
    default ItemDetailResponse.AttributeViewDto.GeneralAttributesDto toDtoGeneral(AttributesView av) {
        ItemDetailResponse.AttributeViewDto.GeneralAttributesDto g = new ItemDetailResponse.AttributeViewDto.GeneralAttributesDto();
        if (av != null && av.getGnrAttributes() != null) {
            g.brand = av.getGnrAttributes().getBrand();
            g.model = av.getGnrAttributes().getModel();
            g.color = av.getGnrAttributes().getColor();
        }
        return g;
    }
}