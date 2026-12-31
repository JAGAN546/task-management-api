
package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.CreateTaskRequest;
import com.example.taskmanagement.dto.TaskResponse;
import com.example.taskmanagement.dto.UpdateTaskStatusRequest;
import com.example.taskmanagement.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // This tells Spring that the class handles REST requests and returns response data, usually JSON.
@RequestMapping("/api/tasks") // Defines the common URL for all endpoints in this controller.
public class TaskController {

    private final TaskService taskService;

    // Constructor injection
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // 1. Create a new task
    @PostMapping // We use POST when creating a new task.
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody CreateTaskRequest request) {

        TaskResponse response =
                taskService.createTask(request.getTitle());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 2. Get all tasks
    @GetMapping // Handles GET requests.
    public ResponseEntity<List<TaskResponse>> getAllTasks() {

        List<TaskResponse> tasks = taskService.getAllTasks();

        return ResponseEntity.ok(tasks);
    }

    // 3. Get task by ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
            @PathVariable Long id) { // @PathVariable-Extracts the ID from the URL.

        TaskResponse response = taskService.getTaskById(id);

        return ResponseEntity.ok(response);
    }

    // 4. Update task status
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskStatusRequest request) { // @RequestBody Converts incoming JSON into a Java object.
// @Valid Triggers the validation rules we defined in our DTO.
        TaskResponse response =
                taskService.updateTaskStatus(id, request.getStatus());

        return ResponseEntity.ok(response);
    }

    // 5. Delete task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id) {

        taskService.deleteTask(id);

        return ResponseEntity.noContent().build();
    }
}
