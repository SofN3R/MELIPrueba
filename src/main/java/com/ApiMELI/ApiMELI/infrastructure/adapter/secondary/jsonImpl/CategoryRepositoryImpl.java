package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.Category;
import com.ApiMELI.ApiMELI.domain.port.CategoryRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.CategoryDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

/**
 *  Class that implements the CategoryRepositoryImpl interface.
 */
@Repository
public class CategoryRepositoryImpl implements CategoryRepository {
    private final Map<UUID, Category> categoriesById;

    public CategoryRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<CategoryDoc> docs = loader.loadList("/data/categories.json", new TypeReference<List<CategoryDoc>>() {});
        this.categoriesById = docs.stream().collect(Collectors.toMap(
                d -> UUID.fromString(d.id),
                DomainMappers::toDomainCategory
        ));
    }

    @Override
    public Optional<Category> findById(UUID id) {
        return Optional.ofNullable(categoriesById.get(id));
    }
}
