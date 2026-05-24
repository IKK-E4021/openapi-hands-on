package com.example.openapilab.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "タスクの優先度です。")
enum class TaskPriority {
    low,
    medium,
    high
}
