package com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl;

import com.ApiMELI.ApiMELI.domain.model.Seller;
import com.ApiMELI.ApiMELI.domain.port.SellerRepository;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.jsonModel.JsonDocs.*;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.DomainMappers;
import com.ApiMELI.ApiMELI.infrastructure.adapter.secondary.jsonImpl.helpers.JsonLoader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

/**
 *  Class that implements the SellerRepositoryImpl interface.
 */
@Repository
public class SellerRepositoryImpl implements SellerRepository {

    private final Map<UUID, Seller> sellersById;

    public SellerRepositoryImpl() {
        JsonLoader loader = new JsonLoader();
        List<SellerDoc> docs = loader.loadList("/data/sellers.json", new TypeReference<List<SellerDoc>>() {});
        this.sellersById = docs.stream().collect(Collectors.toMap(
                d -> UUID.fromString(d.id),
                DomainMappers::toDomainSeller
        ));
    }

    @Override
    public Optional<Seller> findById(UUID id) {
        return Optional.ofNullable(sellersById.get(id));
    }


}