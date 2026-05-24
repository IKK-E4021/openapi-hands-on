package com.example.openapilab.controller;

import com.example.openapilab.api.TaskApi;
import com.example.openapilab.dto.CreateTaskRequest;
import com.example.openapilab.dto.TaskListResponse;
import com.example.openapilab.dto.TaskResponse;
import com.example.openapilab.dto.TaskStatus;
import com.example.openapilab.service.TaskService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController implements TaskApi {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @Override
    public TaskListResponse listTasks(int limit, TaskStatus status, String q) {
        return taskService.listTasks(limit, status, q);
    }

    @Override
    public TaskResponse createTask(CreateTaskRequest request) {
        return taskService.createTask(request);
    }
}
