package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.model.*;
import com.ApiMELI.ApiMELI.domain.port.ItemRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.JsonDocs.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.Parsers;



import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.io.InputStream;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class InMemoryItemRepositoryImpl implements ItemRepository {

    // Cargador JSON
    private final JsonLoader loader = new JsonLoader();

    // “Tablas” en memoria
    private final Map<UUID, ItemDoc> itemsById;
    private final Map<UUID, CategoryDoc> categoriesById;
    private final Map<UUID, SellerDoc> sellersById;
    private final Map<UUID, List<ImageDoc>> imagesByItemId;
    private final Map<UUID, List<ProductReviewDoc>> reviewsByItemId;
    private final Map<UUID, AttributesViewDoc> attributesByItemId;

    public InMemoryItemRepositoryImpl() {
        this.itemsById = loader.loadList("/data/items.json", new TypeReference<List<ItemDoc>>() {})
                .stream().collect(Collectors.toMap(d -> UUID.fromString(d.id), d -> d));
        this.categoriesById = loader.loadList("/data/categories.json", new TypeReference<List<CategoryDoc>>() {})
                .stream().collect(Collectors.toMap(d -> UUID.fromString(d.id), d -> d));
        this.sellersById = loader.loadList("/data/sellers.json", new TypeReference<List<SellerDoc>>() {})
                .stream().collect(Collectors.toMap(d -> UUID.fromString(d.id), d -> d));
        this.imagesByItemId = loader.loadList("/data/images.json", new TypeReference<List<ImageDoc>>() {})
                .stream().collect(Collectors.groupingBy(d -> UUID.fromString(d.itemId)));
        this.reviewsByItemId = loader.loadList("/data/product-reviews.json", new TypeReference<List<ProductReviewDoc>>() {})
                .stream().collect(Collectors.groupingBy(d -> UUID.fromString(d.itemId)));
        this.attributesByItemId = loader.loadList("/data/attributes-view.json", new TypeReference<List<AttributesViewDoc>>() {})
                .stream().collect(Collectors.toMap(d -> UUID.fromString(d.id), d -> d));
    }

    @Override
    public Optional<Item> findById(UUID id) {
        ItemDoc doc = itemsById.get(id);
        if (doc == null) return Optional.empty();

        // Images List sorted by position
        List<Image> images = imagesByItemId.getOrDefault(id, List.of()).stream()
                .sorted(Comparator.comparingInt(img -> img.position))
                .map(DomainMappers::toDomainImage)
                .toList();

        // Reviews
        List<ProductReview> reviews = reviewsByItemId.getOrDefault(id, List.of()).stream()
                .map(DomainMappers::toDomainReview)
                .toList();

        // Delivery
        DeliveryInfo delivery = DomainMappers.toDomainDelivery(doc.delivery);

        // Attributes
        AttributesView attributes = DomainMappers.toDomainAttributesView(attributesByItemId.get(id));

        // Construir Item
        Item item = new Item(
                UUID.fromString(doc.id),
                UUID.fromString(doc.categoryId),
                UUID.fromString(doc.sellerId),
                Parsers.requireNonBlank(doc.name, "name"),
                DomainMappers.toDomainMoney(doc.price),
                doc.description,
                Math.max(doc.stock, 0),
                Math.max(doc.returnWindowDays, 0),
                delivery,
                images,
                reviews,
                attributes
        );

        return Optional.of(item);
    }

}
