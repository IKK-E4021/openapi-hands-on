package com.example.openapilab.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "タスク一覧レスポンスです。")
data class TaskListResponse(
    @field:Schema(description = "条件に一致したタスクの一覧です。")
    val data: List<TaskResponse>
)
