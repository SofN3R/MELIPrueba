package com.ApiMELI.ApiMELI.domain.port;

import com.ApiMELI.ApiMELI.domain.model.AttributesView;

import java.util.Optional;
import java.util.UUID;

public interface AttributesViewRepository {
    Optional<AttributesView> findById(UUID id);
    Optional<AttributesView> findByItemId(UUID itemId);
}
