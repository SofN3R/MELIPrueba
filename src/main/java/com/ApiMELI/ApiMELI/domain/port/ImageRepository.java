package com.ApiMELI.ApiMELI.domain.port;

import com.ApiMELI.ApiMELI.domain.model.Image;

import java.util.List;
import java.util.UUID;

public interface ImageRepository {
    List<Image> findAllByItemId(UUID itemId);
}
