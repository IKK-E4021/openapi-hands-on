package com.example.openapilab.service;

import com.example.openapilab.dto.CreateTaskRequest;
import com.example.openapilab.dto.TaskListResponse;
import com.example.openapilab.dto.TaskPriority;
import com.example.openapilab.dto.TaskResponse;
import com.example.openapilab.dto.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final AtomicLong sequence = new AtomicLong(3);
    private final CopyOnWriteArrayList<TaskResponse> tasks = new CopyOnWriteArrayList<>(List.of(
        new TaskResponse("task-001", "OpenAPI 3.2 を学ぶ", TaskStatus.todo, TaskPriority.medium, List.of("openapi"), Instant.parse("2026-05-24T00:00:00Z")),
        new TaskResponse("task-002", "Swagger UI を確認する", TaskStatus.doing, TaskPriority.high, List.of("swagger-ui"), Instant.parse("2026-05-24T01:00:00Z")),
        new TaskResponse("task-003", "単一 HTML を配布する", TaskStatus.done, TaskPriority.low, List.of("docs"), Instant.parse("2026-05-24T02:00:00Z"))
    ));

    public TaskListResponse listTasks(int limit, TaskStatus status, String q) {
        String keyword = q == null ? null : q.toLowerCase(Locale.ROOT);
        List<TaskResponse> filtered = tasks.stream()
            .filter(task -> status == null || task.status() == status)
            .filter(task -> keyword == null || task.title().toLowerCase(Locale.ROOT).contains(keyword))
            .limit(limit)
            .toList();
        return new TaskListResponse(filtered);
    }

    public TaskResponse createTask(CreateTaskRequest request) {
        String id = "task-%03d".formatted(sequence.incrementAndGet());
        TaskResponse task = new TaskResponse(
            id,
            request.title(),
            TaskStatus.todo,
            request.priority() == null ? TaskPriority.medium : request.priority(),
            request.labels() == null ? List.of() : List.copyOf(request.labels()),
            Instant.now()
        );
        tasks.add(task);
        return task;
    }
}
