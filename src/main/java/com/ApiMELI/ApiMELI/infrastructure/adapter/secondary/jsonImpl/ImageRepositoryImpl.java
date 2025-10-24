package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.Image;
import com.ApiMELI.ApiMELI.domain.port.ImageRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.ImageDoc;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

/**
 *  Class that implements the ImageRepositoryImpl interface.
 */
@Repository
public class ImageRepositoryImpl implements ImageRepository {
    private final Map<UUID, List<Image>> imagesByItemId;

    public ImageRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<ImageDoc> docs = loader.loadList("/data/images.json", new TypeReference<List<ImageDoc>>() {});

        //Map to domain and group by itemId
        List<Image> all = docs.stream()
                .filter(Objects::nonNull)
                .map(DomainMappers::toDomainImage)
                .toList();

        this.imagesByItemId = all.stream()
                .collect(Collectors.groupingBy(Image::getItemId));
    }

    @Override
    public List<Image> findAllByItemId(UUID itemId) {
        if (itemId == null) return List.of();
        //Return images sorted by position
        return imagesByItemId.getOrDefault(itemId, List.of())
                .stream()
                .sorted(Comparator.comparingInt(Image::getPosition))
                .collect(Collectors.toList());
    }

}
