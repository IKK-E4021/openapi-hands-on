package com.example.openapilab.controller

import com.example.openapilab.api.TaskApi
import com.example.openapilab.dto.CreateTaskRequest
import com.example.openapilab.dto.TaskListResponse
import com.example.openapilab.dto.TaskResponse
import com.example.openapilab.dto.TaskStatus
import com.example.openapilab.service.TaskService
import org.springframework.web.bind.annotation.RestController

@RestController
class TaskController(
    private val taskService: TaskService
) : TaskApi {

    override fun listTasks(limit: Int, status: TaskStatus?, q: String?): TaskListResponse =
        taskService.listTasks(limit, status, q)

    override fun createTask(request: CreateTaskRequest): TaskResponse =
        taskService.createTask(request)
}
