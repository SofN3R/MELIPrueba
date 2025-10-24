package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.mapper;

import com.ApiMELI.ApiMELI.application.model.ItemDetailData;
import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Location;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import com.ApiMELI.ApiMELI.domain.VO.Rating;
import com.ApiMELI.ApiMELI.domain.model.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto.ItemDetailResponseDTO;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ItemDetailMapStruct {

    @Mapping(target = "itemId", source = "itemId")
    @Mapping(target = "displayName", source = "name")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "stock", source = "stock")
    @Mapping(target = "returnWindowDays", source = "returnWindowDays")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "seller", source = "seller")
    @Mapping(target = "deliveryInfo", source = "deliveryInfo")
    @Mapping(target = "images", source = "images")
    @Mapping(target = "productReviews", source = "reviews")
    @Mapping(target = "attributeView", source = "attributesView")
    @Mapping(target = "itemVariants", source = "itemVariants")

    ItemDetailResponseDTO toDto(ItemDetailData data);

    // Category -> CategoryDto
    @Mapping(target = "id", source = "id")
    @Mapping(target = "displayName", source = "name")
    ItemDetailResponseDTO.CategoryDto toCategoryDto(Category category);

    // Seller -> SellerDto
    @Mapping(target = "id", source = "id")
    @Mapping(target = "displayName", source = "name")
    @Mapping(target = "totalItemsSold", source = "totalSales")
    @Mapping(target = "location", source = "location") // Location -> LocationDto (default below)
    @Mapping(target = "sellerRating", source = "sellerRating") // Rating -> RatingDto (default below)
    @Mapping(target = "distinction", expression = "java(seller.getDistinction())")
    ItemDetailResponseDTO.SellerDto toSellerDto(Seller seller);

    // Money -> MoneyDto
    @Mapping(target = "amount", expression = "java(money.getAmount().toString())")
    @Mapping(target = "currency", source = "currencyCode")
    ItemDetailResponseDTO.MoneyDto toMoneyDto(Money money);

    // DeliveryInfo -> DeliveryInfoDto
    @Mapping(target = "estimatedDate", source = "estimatedDate")
    @Mapping(target = "shippingCost", source = "shippingCost")
    @Mapping(target = "importCost", source = "importCost")
    ItemDetailResponseDTO.DeliveryInfoDto toDeliveryDto(DeliveryInfo deliveryInfo);

    // Image -> ImageDto
    @Mapping(target = "url", source = "url")
    @Mapping(target = "altText", source = "altText")
    @Mapping(target = "position", source = "position")
    ItemDetailResponseDTO.ImageDto toImageDto(Image image);

    // ProductReview -> ProductReviewDto
    @Mapping(target = "id", source = "id")
    @Mapping(target = "itemId", source = "itemId")
    @Mapping(target = "authorUserId", source = "authorId")
    @Mapping(target = "message", source = "message")
    @Mapping(target = "ratingValue", source = "rating")
    @Mapping(target = "rating", source = "rating")
    @Mapping(target = "createdAt", source = "createdAt")
    ItemDetailResponseDTO.ProductReviewDto toProductReviewDto(ProductReview review);

    // Rating VO -> RatingDto
    default ItemDetailResponseDTO.RatingDto toRatingDto(Rating r) {
        if (r == null) return null;
        ItemDetailResponseDTO.RatingDto dto = new ItemDetailResponseDTO.RatingDto();
        dto.average = r.getAverage();
        dto.count = r.getCount();
        dto.ratingValue = r.getRatingValue();
        return dto;
    }

    // Helper Rating | Conversión Rating -> int para ratingValue
    default int map(Rating r) {
        return r == null ? 0 : r.getRatingValue();
    }

    // Location VO -> LocationDto
    default ItemDetailResponseDTO.SellerDto.LocationDto toLocationDto(Location l) {
        if (l == null) return null;
        ItemDetailResponseDTO.SellerDto.LocationDto dto = new ItemDetailResponseDTO.SellerDto.LocationDto();
        dto.country = l.getCountry();
        dto.city = l.getCity();
        return dto;
    }

    // AttributesView -> AttributeViewDto
    @Mapping(target = "id", source = "id")
    @Mapping(target = "itemId", source = "itemId")
    @Mapping(target = "generalAttributes", expression = "java(toGeneralDto(av))")
    @Mapping(target = "specialAttributesList", source = "specialAttributesList")
    ItemDetailResponseDTO.AttributeViewDto toAttributeViewDto(AttributesView av);

    // Helper para generalAttributes
    default ItemDetailResponseDTO.AttributeViewDto.GeneralAttributesDto toGeneralDto(AttributesView av) {
        ItemDetailResponseDTO.AttributeViewDto.GeneralAttributesDto g = new ItemDetailResponseDTO.AttributeViewDto.GeneralAttributesDto();
        if (av != null && av.getGnrAttributes() != null) {
            g.brand = av.getGnrAttributes().getBrand();
            g.model = av.getGnrAttributes().getModel();
            g.color = av.getGnrAttributes().getColor();
        }
        return g;
    }

    @Mapping(target = "id", source = "id")
    @Mapping(target = "categoryId", source = "categoryId")
    @Mapping(target = "displayName", source = "name")
    @Mapping(target = "value", source = "value")
    @Mapping(target = "unit", source = "unit")
    ItemDetailResponseDTO.AttributeViewDto.SpecialAttributeDto toSpecialAttributeDto(SpecialAttribute attr);

    // ItemVariant -> ItemVariantDto
    @Mapping(target = "id", source = "id")
    @Mapping(target = "attributeViewId", source = "attributeViewId")
    @Mapping(target = "color", source = "color")
    @Mapping(target = "size", source = "size")
    @Mapping(target = "sku", source = "sku")
    @Mapping(target = "stockVariant", source = "stockVariant")
    ItemDetailResponseDTO.ItemVariantDto toItemVariantDto(ItemVariant variant);
}