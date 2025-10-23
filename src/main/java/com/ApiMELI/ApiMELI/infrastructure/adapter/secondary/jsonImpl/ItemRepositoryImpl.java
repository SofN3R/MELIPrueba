package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.VO.DeliveryInfo;
import com.ApiMELI.ApiMELI.domain.VO.Money;
import com.ApiMELI.ApiMELI.domain.model.*;
import com.ApiMELI.ApiMELI.domain.port.ItemRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.Parsers;



import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;


import java.util.*;
import java.util.stream.Collectors;

/*
 *  Class that implements the ItemRepositoryImpl interface.
 */
@Repository
public class ItemRepositoryImpl implements ItemRepository {

    // Cargador JSON
    private final JsonLoader loader = new JsonLoader();

    // “Tablas” en memoria
    private final Map<UUID, ItemDoc> itemsById;

    public ItemRepositoryImpl() {
        this.itemsById = loader.loadList("/data/items.json", new TypeReference<List<ItemDoc>>() {})
                .stream().collect(Collectors.toMap(d -> UUID.fromString(d.id), d -> d));
    }

    @Override
    public Optional<Item> findById(UUID id) {
        ItemDoc doc = itemsById.get(id);
        if (doc == null) return Optional.empty();

        // Delivery
        DeliveryInfo delivery = DomainMappers.toDomainDelivery(doc.delivery);

        // Money
        Money money = DomainMappers.toDomainMoney(doc.price);

        // Construir Item
        Item item = new Item(
                UUID.fromString(doc.id),
                UUID.fromString(doc.categoryId),
                UUID.fromString(doc.sellerId),
                Parsers.requireNonBlank(doc.name, "name"),
                money,
                doc.description,
                Math.max(doc.stock, 0),
                Math.max(doc.returnWindowDays, 0),
                delivery
        );

        return Optional.of(item);
    }

}
