package com.example.openapilab.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.FutureOrPresent
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.time.LocalDate

@Schema(description = "タスク作成リクエストです。")
data class CreateTaskRequest(
    @field:Schema(description = "タスクのタイトルです。", example = "Swagger UI の表示を確認する")
    @field:NotBlank
    @field:Size(max = 80)
    val title: String,

    @field:Schema(description = "タスクの詳細説明です。", example = "GET と POST の表示差分を確認する")
    @field:Size(max = 500)
    val description: String?,

    @field:Schema(description = "タスクの優先度です。未指定の場合は medium として扱います。")
    val priority: TaskPriority?,

    @field:Schema(description = "タスクに付けるラベルです。")
    @field:Size(max = 10)
    val labels: List<@Size(min = 1, max = 30) String>?,

    @field:Schema(description = "タスクの期限日です。", example = "2026-06-01")
    @field:FutureOrPresent
    val dueDate: LocalDate?
)
