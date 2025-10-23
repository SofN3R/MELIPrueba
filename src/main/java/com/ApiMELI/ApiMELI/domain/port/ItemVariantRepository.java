package com.ApiMELI.ApiMELI.domain.port;

import com.ApiMELI.ApiMELI.domain.model.ItemVariant;

import java.util.List;
import java.util.UUID;

public interface ItemVariantRepository {
    List<ItemVariant> findAllByItemId(UUID itemId);
}
