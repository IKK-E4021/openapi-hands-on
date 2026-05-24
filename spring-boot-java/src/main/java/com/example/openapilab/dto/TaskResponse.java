package com.example.openapilab.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

@Schema(description = "タスク情報です。")
public record TaskResponse(
    @Schema(description = "タスク ID です。", example = "task-001")
    String id,

    @Schema(description = "タスクのタイトルです。", example = "OpenAPI 3.2 を学ぶ")
    String title,

    @Schema(description = "タスクの状態です。")
    TaskStatus status,

    @Schema(description = "タスクの優先度です。")
    TaskPriority priority,

    @Schema(description = "タスクに付与されたラベルです。")
    List<String> labels,

    @Schema(description = "タスクの作成日時です。", example = "2026-05-24T00:00:00Z")
    Instant createdAt
) {
}
