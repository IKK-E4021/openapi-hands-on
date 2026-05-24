package com.example.openapilab.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI openAPI() {
        return new OpenAPI()
            .openapi("3.2.0")
            .info(new Info()
                .title("ハンズオン タスク API")
                .description("実装を SSoT にしながら、Controller を薄く保つためのサンプルです。")
                .version("0.1.0"))
            .servers(List.of(
                new Server()
                    .url("http://localhost:8082")
                    .description("ローカル開発環境"),
                new Server()
                    .url("https://api.staging.example.com")
                    .description("ステージング環境"),
                new Server()
                    .url("https://api.example.com")
                    .description("本番環境")
            ))
            .components(new Components()
                .addSecuritySchemes("internalIdpBearer", bearerScheme(
                    "社内 IdP が発行する Bearer token です。",
                    "https://auth.internal.example.com",
                    "task-api"
                ))
                .addSecuritySchemes("partnerIdpBearer", bearerScheme(
                    "パートナー IdP が発行する Bearer token です。",
                    "https://login.partner.example.com",
                    "partner-task-api"
                )))
            .addSecurityItem(new SecurityRequirement().addList("internalIdpBearer"));
    }

    private SecurityScheme bearerScheme(String description, String issuer, String audience) {
        return new SecurityScheme()
            .type(SecurityScheme.Type.HTTP)
            .scheme("bearer")
            .bearerFormat("JWT")
            .description(description)
            .extensions(Map.of(
                "x-token-issuer", issuer,
                "x-audience", audience
            ));
    }
}
