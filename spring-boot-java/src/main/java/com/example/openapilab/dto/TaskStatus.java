package com.example.openapilab.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "タスクの状態です。")
public enum TaskStatus {
    todo,
    doing,
    done
}
