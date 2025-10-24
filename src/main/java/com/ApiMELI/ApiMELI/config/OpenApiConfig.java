package com.ApiMELI.ApiMELI.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiMeliOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Item detail API for MELI").version("0.0.1-SNAPSHOT"));
    }

    @Bean
    public GroupedOpenApi itemsApi() {
        return GroupedOpenApi.builder()
                .group("items")
                .packagesToScan("com.ApiMELI.ApiMELI.infrastructure.adapter.primary.controller")
                .pathsToMatch("/api/v1/item-detail/**")
                .build();
    }

}