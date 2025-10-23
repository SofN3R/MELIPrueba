package com.ApiMELI.ApiMELI.domain.port;

import com.ApiMELI.ApiMELI.domain.model.Seller;

import java.util.Optional;
import java.util.UUID;

public interface SellerRepository {
    Optional<Seller> findById(UUID id);
}
