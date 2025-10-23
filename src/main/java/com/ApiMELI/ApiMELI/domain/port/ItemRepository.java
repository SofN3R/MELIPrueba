package com.ApiMELI.ApiMELI.domain.port;

import com.ApiMELI.ApiMELI.domain.model.Item;
import java.util.Optional;
import java.util.UUID;

/**
 * Domain Port: Repository abstraction for Items.
 * Keeps the domain independent of any storage technology.
 */
public interface ItemRepository {
    Optional<Item> findById(UUID id);
}
