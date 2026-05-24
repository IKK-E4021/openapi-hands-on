package com.example.openapilab.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "タスク作成リクエストです。")
public record CreateTaskRequest(
    @Schema(description = "タスクのタイトルです。", example = "Swagger UI の表示を確認する")
    @NotBlank
    @Size(max = 80)
    String title,

    @Schema(description = "タスクの詳細説明です。", example = "GET と POST の表示差分を確認する")
    @Size(max = 500)
    String description,

    @Schema(description = "タスクの優先度です。未指定の場合は medium として扱います。")
    TaskPriority priority,

    @Schema(description = "タスクに付けるラベルです。")
    @Size(max = 10)
    List<@Size(min = 1, max = 30) String> labels,

    @Schema(description = "タスクの期限日です。", example = "2026-06-01")
    @FutureOrPresent
    LocalDate dueDate
) {
}
