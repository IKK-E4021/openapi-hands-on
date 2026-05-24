package com.example.openapilab.config

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.SecurityRequirement
import io.swagger.v3.oas.models.security.SecurityScheme
import io.swagger.v3.oas.models.servers.Server
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun openAPI(): OpenAPI =
        OpenAPI()
            .openapi("3.2.0")
            .info(
                Info()
                    .title("ハンズオン タスク API")
                    .description("Kotlin 実装を SSoT にしながら、Controller を薄く保つためのサンプルです。")
                    .version("0.1.0")
            )
            .servers(
                listOf(
                    Server()
                        .url("http://localhost:8083")
                        .description("ローカル開発環境"),
                    Server()
                        .url("https://api.staging.example.com")
                        .description("ステージング環境"),
                    Server()
                        .url("https://api.example.com")
                        .description("本番環境")
                )
            )
            .components(
                Components()
                    .addSecuritySchemes(
                        "internalIdpBearer",
                        bearerScheme(
                            "社内 IdP が発行する Bearer token です。",
                            "https://auth.internal.example.com",
                            "task-api"
                        )
                    )
                    .addSecuritySchemes(
                        "partnerIdpBearer",
                        bearerScheme(
                            "パートナー IdP が発行する Bearer token です。",
                            "https://login.partner.example.com",
                            "partner-task-api"
                        )
                    )
            )
            .addSecurityItem(SecurityRequirement().addList("internalIdpBearer"))

    private fun bearerScheme(description: String, issuer: String, audience: String): SecurityScheme =
        SecurityScheme()
            .type(SecurityScheme.Type.HTTP)
            .scheme("bearer")
            .bearerFormat("JWT")
            .description(description)
            .extensions(
                mapOf(
                    "x-token-issuer" to issuer,
                    "x-audience" to audience
                )
            )
}
