package com.example.openapilab.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "ヘルスチェックの結果です。")
public record HealthResponse(
    @Schema(description = "API の状態です。", example = "ok")
    String status,

    @Schema(description = "確認日時です。", example = "2026-05-24T00:00:00Z")
    Instant checkedAt
) {
}
