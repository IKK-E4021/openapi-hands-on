package com.example.openapilab.service

import com.example.openapilab.dto.CreateTaskRequest
import com.example.openapilab.dto.TaskListResponse
import com.example.openapilab.dto.TaskPriority
import com.example.openapilab.dto.TaskResponse
import com.example.openapilab.dto.TaskStatus
import org.springframework.stereotype.Service
import java.time.Instant
import java.util.Locale
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicLong

@Service
class TaskService {
    private val sequence = AtomicLong(3)
    private val tasks = CopyOnWriteArrayList(
        listOf(
            TaskResponse("task-001", "OpenAPI 3.2 を学ぶ", TaskStatus.todo, TaskPriority.medium, listOf("openapi"), Instant.parse("2026-05-24T00:00:00Z")),
            TaskResponse("task-002", "Swagger UI を確認する", TaskStatus.doing, TaskPriority.high, listOf("swagger-ui"), Instant.parse("2026-05-24T01:00:00Z")),
            TaskResponse("task-003", "単一 HTML を配布する", TaskStatus.done, TaskPriority.low, listOf("docs"), Instant.parse("2026-05-24T02:00:00Z"))
        )
    )

    fun listTasks(limit: Int, status: TaskStatus?, q: String?): TaskListResponse {
        val keyword = q?.lowercase(Locale.ROOT)
        val filtered = tasks.asSequence()
            .filter { task -> status == null || task.status == status }
            .filter { task -> keyword == null || task.title.lowercase(Locale.ROOT).contains(keyword) }
            .take(limit)
            .toList()
        return TaskListResponse(filtered)
    }

    fun createTask(request: CreateTaskRequest): TaskResponse {
        val task = TaskResponse(
            id = "task-%03d".format(sequence.incrementAndGet()),
            title = request.title,
            status = TaskStatus.todo,
            priority = request.priority ?: TaskPriority.medium,
            labels = request.labels.orEmpty(),
            createdAt = Instant.now()
        )
        tasks.add(task)
        return task
    }
}
