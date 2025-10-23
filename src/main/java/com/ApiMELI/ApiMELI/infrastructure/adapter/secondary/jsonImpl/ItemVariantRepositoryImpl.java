package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.ItemVariant;
import com.ApiMELI.ApiMELI.domain.port.ItemVariantRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/*
 *  Class that implements the ItemVariantRepositoryImpl interface.
 */
@Repository
public class ItemVariantRepositoryImpl implements ItemVariantRepository {
    @Override
    public List<ItemVariant> findAllByItemId(UUID itemId) {
        return List.of();
    }
}
