
package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.TaskResponse;
import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.TaskStatus;
import com.example.taskmanagement.exception.TaskNotFoundException;
import com.example.taskmanagement.repository.TaskRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Enables Mockito integration with JUnit 5
class TaskServiceTest {

    @Mock // 	Creates a fake repository
    private TaskRepository taskRepository;

    @InjectMocks // Injects the mock into TaskService
    private TaskService taskService;

    private Task task;

    @BeforeEach // Runs before every test method
    void setUp() {

        task = new Task();

        task.setId(1L);
        task.setTitle("Learn Spring Boot");
        task.setStatus(TaskStatus.TODO);
        task.setCreatedAt(LocalDateTime.now());
    }

    // Test 1: Create task
    @Test // Identifies an automated test
    void shouldCreateTaskSuccessfully() {

        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> {
                    Task savedTask = invocation.getArgument(0);
                    savedTask.setId(1L);
                    return savedTask;
                });

        TaskResponse response =
                taskService.createTask("Learn Spring Boot");

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Learn Spring Boot", response.getTitle());
        assertEquals(TaskStatus.TODO, response.getStatus());

        verify(taskRepository, times(1))
                .save(any(Task.class));
    }

    // Test 2: Get all tasks
    @Test
    void shouldReturnAllTasks() {

        when(taskRepository.findAll())
                .thenReturn(List.of(task));

        List<TaskResponse> response =
                taskService.getAllTasks();

        assertEquals(1, response.size());
        assertEquals("Learn Spring Boot",
                response.get(0).getTitle());

        verify(taskRepository, times(1)).findAll();
    }

    // Test 3: Get task by ID
    @Test
    void shouldReturnTaskById() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        TaskResponse response =
                taskService.getTaskById(1L);

        assertEquals(1L, response.getId());
        assertEquals("Learn Spring Boot", response.getTitle());

        verify(taskRepository).findById(1L);
    }

    // Test 4: Task not found
    @Test
    void shouldThrowExceptionWhenTaskNotFound() {

        when(taskRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.getTaskById(100L)
        );
    }

    // Test 5: Update task status
    @Test
    void shouldUpdateTaskStatus() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        when(taskRepository.save(task))
                .thenReturn(task);

        TaskResponse response =
                taskService.updateTaskStatus(
                        1L,
                        TaskStatus.COMPLETED
                );

        assertEquals(TaskStatus.COMPLETED,
                response.getStatus());

        verify(taskRepository).save(task);
    }

    // Test 6: Delete task
    @Test
    void shouldDeleteTaskSuccessfully() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        taskService.deleteTask(1L);

        verify(taskRepository).delete(task);
    }
}
