package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.AttributesView;
import com.ApiMELI.ApiMELI.domain.port.AttributesViewRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/*
 *  Class that implements the AttributesViewRepository interface.
 */
@Repository
public class AttributesViewRepositoryImpl implements AttributesViewRepository {
    @Override
    public Optional<AttributesView> findByItemId(UUID itemId) {
        return Optional.empty();
    }
}
