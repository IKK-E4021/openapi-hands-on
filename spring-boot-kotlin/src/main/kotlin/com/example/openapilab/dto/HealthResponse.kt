package com.example.openapilab.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.Instant

@Schema(description = "ヘルスチェックの結果です。")
data class HealthResponse(
    @field:Schema(description = "API の状態です。", example = "ok")
    val status: String,

    @field:Schema(description = "確認日時です。", example = "2026-05-24T00:00:00Z")
    val checkedAt: Instant
)
