package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.SpecialAttribute;
import com.ApiMELI.ApiMELI.domain.port.SpecialAttributeRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

/**
 *  Class that implements the SpecialAttributeRepositoryImpl interface.
 */
@Repository
public class SpecialAttributeRepositoryImpl implements SpecialAttributeRepository {

    private final Map<UUID, List<SpecialAttribute>> byCategoryId;

    public SpecialAttributeRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<SpecialAttributeDoc> docs = loader.loadList(
                "/data/special-attributes.json",
                new TypeReference<List<SpecialAttributeDoc>>() {}
        );

        List<SpecialAttribute> all = docs.stream()
                .filter(Objects::nonNull)
                .map(DomainMappers::toDomainSpecialAttribute)
                .toList();

        this.byCategoryId = all.stream()
                .collect(Collectors.groupingBy(SpecialAttribute::getCategoryId));
    }

    @Override
    public List<SpecialAttribute> findAllByCategoryId(UUID categoryId) {
        if (categoryId == null) return List.of();
        return byCategoryId.getOrDefault(categoryId, List.of());
    }

}
