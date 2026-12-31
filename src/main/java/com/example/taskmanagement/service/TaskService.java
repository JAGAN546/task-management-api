
package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.TaskResponse;
import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.TaskStatus;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.exception.TaskNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Create task
    public TaskResponse createTask(String title) {

        Task task = new Task();

        task.setTitle(title);
        task.setStatus(TaskStatus.TODO);

        Task savedTask = taskRepository.save(task);

        return TaskResponse.fromEntity(savedTask);
    }

    // Get all tasks
    public List<TaskResponse> getAllTasks() {

        return taskRepository.findAll()
                .stream()
                .map(TaskResponse::fromEntity)
                .toList();
    }

    // Get task by ID
    public TaskResponse getTaskById(Long id) {

        Task task = findTask(id);

        return TaskResponse.fromEntity(task);
    }

    // Update task status
    public TaskResponse updateTaskStatus(Long id, TaskStatus status) {

        Task task = findTask(id);

        task.setStatus(status);

        Task updatedTask = taskRepository.save(task);

        return TaskResponse.fromEntity(updatedTask);
    }

    // Delete task
    public void deleteTask(Long id) {

        Task task = findTask(id);

        taskRepository.delete(task);
    }

    // Common method to find task
    private Task findTask(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found with id: " + id
                        ));
    }
}
