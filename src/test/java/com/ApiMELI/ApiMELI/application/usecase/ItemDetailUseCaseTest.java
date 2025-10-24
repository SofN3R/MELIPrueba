package com.ApiMELI.ApiMELI.application.usecase;

import com.ApiMELI.ApiMELI.application.model.ItemDetailData;
import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import com.ApiMELI.ApiMELI.domain.VO.Rating;
import com.ApiMELI.ApiMELI.domain.exception.InvariantViolationException;
import com.ApiMELI.ApiMELI.domain.exception.ValidationException;
import com.ApiMELI.ApiMELI.domain.model.*;
import com.ApiMELI.ApiMELI.domain.port.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemDetailUseCaseTest {

    ItemRepository itemRepo = mock(ItemRepository.class);
    CategoryRepository categoryRepo = mock(CategoryRepository.class);
    SellerRepository sellerRepo = mock(SellerRepository.class);
    ImageRepository imageRepo = mock(ImageRepository.class);
    ReviewRepository reviewRepo = mock(ReviewRepository.class);
    AttributesViewRepository attributesRepo = mock(AttributesViewRepository.class);
    ItemVariantRepository variantRepo = mock(ItemVariantRepository.class);

    ItemDetailUseCase useCase = new ItemDetailUseCase(
            itemRepo, categoryRepo, sellerRepo, imageRepo, reviewRepo, attributesRepo, variantRepo);

    @Test
    void returnsAggregatedData_whenAllPresent() {
        UUID itemId = UUID.randomUUID();
        UUID catId = UUID.randomUUID();
        UUID sellerId = UUID.randomUUID();
        UUID avId = UUID.randomUUID();

        var item = new Item(itemId, catId, sellerId, "Name",
                new Money(BigDecimal.valueOf(10), "USD"),
                "desc", 1, 30,
                new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD")));

        when(itemRepo.findById(itemId)).thenReturn(Optional.of(item));
        when(categoryRepo.findById(catId)).thenReturn(Optional.of(new Category(catId, "Category", "desc")));
        when(sellerRepo.findById(sellerId)).thenReturn(Optional.of(new Seller(sellerId, "Seller", 10, null, new Rating(4.5, 100, 5), null)));
        when(imageRepo.findAllByItemId(itemId)).thenReturn(List.of());
        when(reviewRepo.findAllByItemId(itemId)).thenReturn(List.of());
        when(attributesRepo.findByItemId(itemId)).thenReturn(Optional.of(new AttributesView(avId, itemId, null, List.of())));
        when(variantRepo.findAllByAttributeViewId(avId)).thenReturn(List.of());

        Optional<ItemDetailData> out = useCase.execute(itemId);

        assertTrue(out.isPresent());
        assertEquals(itemId, out.get().getItemId());
        assertEquals("Name", out.get().getName());
    }

    @Test
    void throwsWhenAttributesViewMissing() {
        UUID itemId = UUID.randomUUID();
        UUID catId = UUID.randomUUID();
        UUID sellerId = UUID.randomUUID();

        var item = new Item(itemId, catId, sellerId, "Name",
                new Money(BigDecimal.ONE, "USD"), "desc", 1, 15,
                new DeliveryInfo(LocalDate.now(), new Money(BigDecimal.ONE, "USD"), new Money(BigDecimal.ZERO, "USD")));

        when(itemRepo.findById(itemId)).thenReturn(Optional.of(item));
        when(categoryRepo.findById(catId)).thenReturn(Optional.of(new Category(catId, "Category", "desc")));
        when(sellerRepo.findById(sellerId)).thenReturn(Optional.of(new Seller(sellerId, "Seller", 10, null, new Rating(4.5, 100, 5), null)));
        when(attributesRepo.findByItemId(itemId)).thenReturn(Optional.empty());

        assertThrows(InvariantViolationException.class, () -> useCase.execute(itemId).get());
    }

    @Test
    void throwsValidationWhenIdNull() {
        assertThrows(ValidationException.class, () -> useCase.execute(null));
    }
}