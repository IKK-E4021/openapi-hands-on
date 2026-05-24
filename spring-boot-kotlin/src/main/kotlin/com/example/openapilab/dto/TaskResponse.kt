package com.example.openapilab.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.Instant

@Schema(description = "タスク情報です。")
data class TaskResponse(
    @field:Schema(description = "タスク ID です。", example = "task-001")
    val id: String,

    @field:Schema(description = "タスクのタイトルです。", example = "OpenAPI 3.2 を学ぶ")
    val title: String,

    @field:Schema(description = "タスクの状態です。")
    val status: TaskStatus,

    @field:Schema(description = "タスクの優先度です。")
    val priority: TaskPriority,

    @field:Schema(description = "タスクに付与されたラベルです。")
    val labels: List<String>,

    @field:Schema(description = "タスクの作成日時です。", example = "2026-05-24T00:00:00Z")
    val createdAt: Instant
)
