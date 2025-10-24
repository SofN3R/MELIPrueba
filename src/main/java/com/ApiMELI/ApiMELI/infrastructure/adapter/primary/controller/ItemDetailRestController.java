package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller;

import com.ApiMELI.ApiMELI.application.usecase.ItemDetailUseCase;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto.ItemDetailResponseDTO;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.mapper.ItemDetailMapStruct;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Tag(name = "Items", description = "items operations")
@RestController
@RequestMapping("/api/v1/item-detail")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ItemDetailRestController {

    private final ItemDetailUseCase useCase;
    private final ItemDetailMapStruct mapper;

    @Operation(
            summary = "Get item details by ID",
            description = "Returns the full details of the item aggregating category, seller, delivery, images, reviews, attributes and variants"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successful retrieval",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ItemDetailResponseDTO.class))
    )
    @ApiResponse(responseCode = "400", description = "Invalid ID format", content = @Content)
    @ApiResponse(responseCode = "404", description = "Item not found", content = @Content)
    @GetMapping("/{itemId}")
    public ResponseEntity<ItemDetailResponseDTO> getItemDetail(
            @Parameter(description = "Item UUID", example = "b5b65c9e-d3c1-4441-9423-19e9187c936d")
            @PathVariable("itemId") String itemId) {
        UUID id = UUID.fromString(itemId);
        return useCase.execute(id)
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
