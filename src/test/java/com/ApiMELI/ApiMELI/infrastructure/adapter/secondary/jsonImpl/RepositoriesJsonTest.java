package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.Category;
import com.ApiMELI.ApiMELI.domain.model.Image;
import com.ApiMELI.ApiMELI.domain.model.ProductReview;
import com.ApiMELI.ApiMELI.domain.model.SpecialAttribute;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RepositoriesJsonTest {

    CategoryRepositoryImpl categoryRepo = new CategoryRepositoryImpl();
    SellerRepositoryImpl sellerRepo = new SellerRepositoryImpl();
    ImageRepositoryImpl imageRepo = new ImageRepositoryImpl();
    ReviewRepositoryImpl reviewRepo = new ReviewRepositoryImpl();
    AttributesViewRepositoryImpl attributesRepo = new AttributesViewRepositoryImpl();
    ItemVariantRepositoryImpl variantRepo = new ItemVariantRepositoryImpl();
    SpecialAttributeRepositoryImpl spcRepo = new SpecialAttributeRepositoryImpl();
    ItemRepositoryImpl itemRepo = new ItemRepositoryImpl();

    @Test
    void category_findById_existing() {
        // Toma cualquier ID de categories.json conocido por tus datos
        UUID id = UUID.fromString("3f6ae89f-6a06-42b1-8e31-7d870df46467");
        Optional<Category> c = categoryRepo.findById(id);
        assertTrue(c.isPresent());
        assertEquals(id, c.get().getId());
    }

    @Test
    void images_sortedByPosition() {
        UUID itemId = UUID.fromString("b5b65c9e-d3c1-4441-9423-19e9187c936d");
        List<Image> images = imageRepo.findAllByItemId(itemId);
        assertFalse(images.isEmpty());
        for (int i = 1; i < images.size(); i++) {
            assertTrue(images.get(i - 1).getPosition() <= images.get(i).getPosition());
        }
    }

    @Test
    void reviews_sortedByDateDesc() {
        UUID itemId = UUID.fromString("08696e9b-8a19-44c8-a3a8-d781335851a3");
        List<ProductReview> reviews = reviewRepo.findAllByItemId(itemId);
        for (int i = 1; i < reviews.size(); i++) {
            assertTrue(reviews.get(i - 1).getCreatedAt().compareTo(reviews.get(i).getCreatedAt()) >= 0);
        }
    }

    @Test
    void attributesView_presentAndMissing() {
        UUID existingItem = UUID.fromString("b5b65c9e-d3c1-4441-9423-19e9187c936d");
        assertTrue(attributesRepo.findByItemId(existingItem).isPresent());

        UUID missing = UUID.randomUUID();
        assertTrue(attributesRepo.findByItemId(missing).isEmpty());
    }

    @Test
    void specialAttributes_byCategory() {
        UUID categoryId = UUID.fromString("3f6ae89f-6a06-42b1-8e31-7d870df46467");
        List<SpecialAttribute> list = spcRepo.findAllByCategoryId(categoryId);
        assertFalse(list.isEmpty());
        assertEquals(categoryId, list.get(0).getCategoryId());
    }

    @Test
    void item_findById_existing() {
        UUID itemId = UUID.fromString("b5b65c9e-d3c1-4441-9423-19e9187c936d");
        assertTrue(itemRepo.findById(itemId).isPresent());
    }

    @Test
    void item_findById_missing() {
        assertTrue(itemRepo.findById(UUID.randomUUID()).isEmpty());
    }
}