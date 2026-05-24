package com.example.openapilab.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "タスク一覧レスポンスです。")
public record TaskListResponse(
    @Schema(description = "条件に一致したタスクの一覧です。")
    List<TaskResponse> data
) {
}
