// Java
package com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller;

import com.ApiMELI.ApiMELI.application.model.ItemDetailData;
import com.ApiMELI.ApiMELI.application.usecase.ItemDetailUseCase;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.ItemDetailRestController;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.dto.ItemDetailResponseDTO;
import com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller.mapper.ItemDetailMapStruct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ItemDetailRestControllerTest {

    @Mock ItemDetailUseCase useCase;
    @Mock ItemDetailMapStruct mapper;

    @InjectMocks
    ItemDetailRestController controller;

    MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void getItemDetail_ok() throws Exception {
        String id = "b5b65c9e-d3c1-4441-9423-19e9187c936d";
        ItemDetailData data = mock(ItemDetailData.class);

        var dto = new ItemDetailResponseDTO();
        dto.itemId = UUID.fromString(id);

        when(useCase.execute(UUID.fromString(id))).thenReturn(Optional.of(data));
        when(mapper.toDto(any())).thenReturn(dto);

        mvc.perform(get("/api/v1/item-detail/{itemId}", id).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.itemId").value(id));
    }

    @Test
    void getItemDetail_notFound() throws Exception {
        String id = "08696e9b-8a19-44c8-a3a8-d781335851a3";
        when(useCase.execute(UUID.fromString(id))).thenReturn(Optional.empty());

        mvc.perform(get("/api/v1/item-detail/{itemId}", id))
                .andExpect(status().isNotFound());
    }
}