package com.ApiMELI.ApiMELI.application.usecase;

import com.ApiMELI.ApiMELI.domain.model.Item;
import com.ApiMELI.ApiMELI.domain.port.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Application use case: retrieve an Item by its identifier.
 * Depends only on the domain port (ItemRepository), not on any concrete adapter.
 */
@RequiredArgsConstructor
@Service
public final class ItemDetailUseCase {

    private final ItemRepository itemRepository;

    public Optional<Item> execute(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("id must not be null");
        }
        return itemRepository.findById(id);
    }
}
