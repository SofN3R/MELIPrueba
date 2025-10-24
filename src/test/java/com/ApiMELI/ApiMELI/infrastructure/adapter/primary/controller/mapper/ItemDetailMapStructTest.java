package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.mapper;

import com.ApiMELI.ApiMELI.application.model.ItemDetailData;
import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import com.ApiMELI.ApiMELI.domain.VO.Rating;
import com.ApiMELI.ApiMELI.domain.model.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto.ItemDetailResponseDTO;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ItemDetailMapStructTest {

    ItemDetailMapStruct mapper = Mappers.getMapper(ItemDetailMapStruct.class);

    @Test
    void mapsItemDetailData_toDto() {
        UUID itemId = UUID.randomUUID();
        Category category = new Category(UUID.randomUUID(), "Tecnología", "desc");
        Seller seller = new Seller(UUID.randomUUID(), "Xiaomi", 1000, null, new Rating(4.2, 15000, 4), null);
        DeliveryInfo delivery = new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.TEN, "USD"), new Money(BigDecimal.ZERO, "USD"));
        Image img = new Image(UUID.randomUUID(), itemId, "http://example/img.png", "Alt", 1);
        ProductReview r = new ProductReview(UUID.randomUUID(), itemId, "user", "msg", new Rating(4.0, 2, 4), Instant.now());
        SpecialAttribute sa = new SpecialAttribute(UUID.randomUUID(), UUID.randomUUID(), "", "Pantalla", "120 Hz");
        AttributesView av = new AttributesView(UUID.randomUUID(), itemId, null, List.of(sa));
        ItemVariant variant = new ItemVariant(UUID.randomUUID(), av.getId(), "Azul", "M", "SKU-1", "10");

        ItemDetailData data = new ItemDetailData(
                itemId,
                "Xiaomi Redmi",
                new Money(BigDecimal.valueOf(100), "USD"),
                "desc",
                5,
                30,
                category,
                seller,
                delivery,
                List.of(img),
                List.of(r),
                av,
                List.of(variant)
        );

        ItemDetailResponseDTO dto = mapper.toDto(data);

        assertNotNull(dto);
        assertEquals(itemId, dto.itemId);
        assertEquals("Xiaomi Redmi", dto.displayName);
        assertEquals("USD", dto.price.currency);
        assertEquals(1, dto.images.size());
        assertEquals(1, dto.productReviews.size());
        assertEquals(1, dto.itemVariants.size());
        assertEquals("Pantalla", dto.attributeView.specialAttributesList.get(0).displayName);
    }
}