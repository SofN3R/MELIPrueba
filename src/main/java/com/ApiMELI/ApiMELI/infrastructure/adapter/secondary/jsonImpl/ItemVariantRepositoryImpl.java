package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.Image;
import com.ApiMELI.ApiMELI.domain.model.ItemVariant;
import com.ApiMELI.ApiMELI.domain.port.ItemVariantRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.ItemVariantDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

/**
 *  Class that implements the ItemVariantRepositoryImpl interface.
 */
@Repository
public class ItemVariantRepositoryImpl implements ItemVariantRepository {

    private final Map<UUID, List<ItemVariant>> variantsByItem;

    public ItemVariantRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<ItemVariantDoc> docs = loader.loadList(
                "/data/item-variants.json",
                new TypeReference<List<ItemVariantDoc>>() {}
        );


        List<ItemVariant> all = docs.stream()
                .filter(Objects::nonNull)
                .map(DomainMappers::toDomainItemVariant)
                .toList();

        this.variantsByItem = all.stream()
                .collect(Collectors.groupingBy(ItemVariant::getAttributeViewId));
    }

    @Override
    public List<ItemVariant> findAllByAttributeViewId(UUID attributeViewId) {
        return new ArrayList<>(variantsByItem.getOrDefault(attributeViewId, List.of()));
    }


}
