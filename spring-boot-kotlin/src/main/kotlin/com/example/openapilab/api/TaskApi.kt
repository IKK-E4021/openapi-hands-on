package com.example.openapilab.api

import com.example.openapilab.dto.CreateTaskRequest
import com.example.openapilab.dto.TaskListResponse
import com.example.openapilab.dto.TaskResponse
import com.example.openapilab.dto.TaskStatus
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.enums.ParameterIn
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.ExampleObject
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.Size
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import io.swagger.v3.oas.annotations.parameters.RequestBody as OpenApiRequestBody

@Tag(name = "Internal API", description = "社内 IdP が発行した Bearer token を必要とする API")
interface TaskApi {

    @Operation(
        operationId = "listTasks",
        summary = "[internalIdpBearer] タスク一覧を取得",
        description = "社内ユーザー向けのタスク一覧を返します。",
        security = [SecurityRequirement(name = "internalIdpBearer")],
        parameters = [
            Parameter(
                name = "limit",
                `in` = ParameterIn.QUERY,
                description = "返却するタスク数の上限です。",
                examples = [
                    ExampleObject(name = "default", summary = "デフォルト件数", value = "20"),
                    ExampleObject(name = "small", summary = "少なめに取得", value = "5")
                ]
            ),
            Parameter(
                name = "status",
                `in` = ParameterIn.QUERY,
                description = "指定した状態のタスクだけに絞り込みます。",
                examples = [
                    ExampleObject(name = "todo", summary = "未着手だけ", value = "todo"),
                    ExampleObject(name = "doing", summary = "進行中だけ", value = "doing")
                ]
            ),
            Parameter(
                name = "q",
                `in` = ParameterIn.QUERY,
                description = "タスクタイトルを部分一致で検索するキーワードです。",
                examples = [ExampleObject(name = "openapi", summary = "OpenAPI を含むタスク", value = "OpenAPI")]
            )
        ],
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "タスク一覧",
                content = [
                    Content(
                        mediaType = "application/json",
                        schema = Schema(implementation = TaskListResponse::class),
                        examples = [
                            ExampleObject(
                                name = "empty",
                                summary = "空の一覧",
                                value = "{\"data\":[]}"
                            ),
                            ExampleObject(
                                name = "multiple",
                                summary = "複数件返る場合",
                                value = "{\"data\":[{\"id\":\"task-001\",\"title\":\"OpenAPI 3.2 を学ぶ\",\"status\":\"todo\",\"priority\":\"medium\",\"createdAt\":\"2026-05-24T00:00:00Z\"},{\"id\":\"task-002\",\"title\":\"Swagger UI を確認する\",\"status\":\"doing\",\"priority\":\"high\",\"createdAt\":\"2026-05-24T01:00:00Z\"}]}"
                            )
                        ]
                    )
                ]
            )
        ]
    )
    @GetMapping("/tasks")
    fun listTasks(
        @RequestParam(defaultValue = "20") @Min(1) @Max(100) limit: Int,
        @RequestParam(required = false) status: TaskStatus?,
        @RequestParam(required = false) @Size(min = 1, max = 80) q: String?
    ): TaskListResponse

    @Operation(
        operationId = "createTask",
        summary = "[internalIdpBearer] タスクを作成",
        description = "社内ユーザー向けのタスクを新規作成します。",
        security = [SecurityRequirement(name = "internalIdpBearer")],
        requestBody = OpenApiRequestBody(
            description = "作成するタスクの内容です。",
            required = true,
            content = [
                Content(
                    mediaType = "application/json",
                    schema = Schema(implementation = CreateTaskRequest::class),
                    examples = [
                        ExampleObject(
                            name = "minimum",
                            summary = "最小構成",
                            value = "{\"title\":\"OpenAPI のリクエストボディを学ぶ\"}"
                        ),
                        ExampleObject(
                            name = "full",
                            summary = "詳細付き",
                            value = "{\"title\":\"Swagger UI の表示を確認する\",\"description\":\"GET と POST の表示差分を確認する\",\"priority\":\"high\",\"labels\":[\"openapi\",\"swagger-ui\"],\"dueDate\":\"2026-06-01\"}"
                        )
                    ]
                )
            ]
        ),
        responses = [
            ApiResponse(
                responseCode = "201",
                description = "作成されたタスク",
                content = [Content(mediaType = "application/json", schema = Schema(implementation = TaskResponse::class))]
            )
        ]
    )
    @PostMapping("/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    fun createTask(@Valid @RequestBody request: CreateTaskRequest): TaskResponse
}
