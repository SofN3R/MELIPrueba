package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.Category;
import com.ApiMELI.ApiMELI.domain.VO.SpecialAttributeValue;
import com.ApiMELI.ApiMELI.domain.port.CategoryRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.JsonDocs.CategoryDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.*;
import java.util.stream.Collectors;

public class CategoryRepositoryImpl implements CategoryRepository {
    private final Map<UUID, Category> categoriesById;

    public CategoryRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<CategoryDoc> docs = loader.loadList("/data/categories.json", new TypeReference<List<CategoryDoc>>() {});
        // Si más adelante el JSON trae los especiales, mapea aquí; por ahora, lista vacía
        this.categoriesById = docs.stream().collect(Collectors.toMap(
                d -> UUID.fromString(d.id),
                d -> new Category(
                        UUID.fromString(d.id),
                        d.name,
                        d.description,
                        List.<SpecialAttributeValue>of()
                )
        ));
    }

    @Override
    public Optional<Category> findById(UUID id) {
        return Optional.ofNullable(categoriesById.get(id));
    }
}
