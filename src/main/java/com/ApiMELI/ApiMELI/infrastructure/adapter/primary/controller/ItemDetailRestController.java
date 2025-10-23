package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller;

import com.ApiMELI.ApiMELI.application.usecase.ItemDetailUseCase;
import com.ApiMELI.ApiMELI.domain.model.Item;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto.ItemDetailResponse;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.mapper.ItemDetailMapStruct;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/item-detail")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ItemDetailRestController {

    private final ItemDetailUseCase useCase;
    private final ItemDetailMapStruct mapper;

    @GetMapping("/{itemId}")
    public ResponseEntity<ItemDetailResponse> getItemDetail(@PathVariable("itemId") String itemId) {
        UUID id = UUID.fromString(itemId);
        return useCase.execute(id)
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
