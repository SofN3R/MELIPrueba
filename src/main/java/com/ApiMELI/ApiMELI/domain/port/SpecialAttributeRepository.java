package com.ApiMELI.ApiMELI.domain.port;

import com.ApiMELI.ApiMELI.domain.model.SpecialAttribute;

import java.util.List;
import java.util.UUID;

public interface SpecialAttributeRepository {
    List<SpecialAttribute> findAllByCategoryId(UUID categoryId);
}
