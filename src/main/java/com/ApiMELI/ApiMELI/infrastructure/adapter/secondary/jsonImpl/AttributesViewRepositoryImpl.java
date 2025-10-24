package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.VO.GeneralAttributes;
import com.ApiMELI.ApiMELI.domain.model.AttributesView;
import com.ApiMELI.ApiMELI.domain.model.SpecialAttribute;
import com.ApiMELI.ApiMELI.domain.port.AttributesViewRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.AttributesViewDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.GeneralAttributesDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.SpecialAttributeDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

/**
 *  Class that implements the AttributesViewRepository interface.
 */
@Repository
public class AttributesViewRepositoryImpl implements AttributesViewRepository {
    private final Map<UUID, AttributesView> byItemId;
    private final Map<UUID, AttributesView> attributeById;

    public AttributesViewRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<AttributesViewDoc> docs = loader.loadList(
                "/data/attributes-view.json",
                new TypeReference<List<AttributesViewDoc>>() {}
        );

        this.byItemId = docs.stream()
                .filter(Objects::nonNull)
                .map(DomainMappers::toDomainAttributesView)
                .collect(Collectors.toMap(AttributesView::getItemId, av -> av, (a, b) -> a));
        this.attributeById = docs.stream()
                .map(DomainMappers::toDomainAttributesView)
                .collect(Collectors.toMap(AttributesView::getId, av -> av, (a, b) -> a));
    }

    @Override
    public Optional<AttributesView> findById(UUID id) {
        return Optional.ofNullable(attributeById.get(id));
    }

    @Override
    public Optional<AttributesView> findByItemId(UUID itemId) {
        if (itemId == null) return Optional.empty();
        return Optional.ofNullable(byItemId.get(itemId));
    }

}
