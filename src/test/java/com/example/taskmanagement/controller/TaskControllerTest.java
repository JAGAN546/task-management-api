package com.example.taskmanagement.controller;
import com.example.taskmanagement.dto.TaskResponse;
import com.example.taskmanagement.entity.TaskStatus;
import com.example.taskmanagement.exception.TaskNotFoundException;
import com.example.taskmanagement.service.TaskService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    // Test 1: Create task
    @Test
    void shouldCreateTask() throws Exception {

        TaskResponse response = new TaskResponse(
                1L,
                "Learn Spring Boot",
                TaskStatus.TODO,
                LocalDateTime.now()
        );

        when(taskService.createTask("Learn Spring Boot"))
                .thenReturn(response);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                          "title": "Learn Spring Boot"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title")
                        .value("Learn Spring Boot"))
                .andExpect(jsonPath("$.status").value("TODO"));
    }

    // Test 2: Get all tasks
    @Test
    void shouldGetAllTasks() throws Exception {

        TaskResponse response = new TaskResponse(
                1L,
                "Learn Spring Boot",
                TaskStatus.TODO,
                LocalDateTime.now()
        );

        when(taskService.getAllTasks())
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title")
                        .value("Learn Spring Boot"));
    }

    // Test 3: Invalid task title
    @Test
    void shouldRejectEmptyTitle() throws Exception {

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                          "title": ""
                        }
                        """))
                .andExpect(status().isBadRequest());

        verify(taskService, never())
                .createTask(anyString());
    }

    // Test 4: Update task status
    @Test
    void shouldUpdateTaskStatus() throws Exception {

        TaskResponse response = new TaskResponse(
                1L,
                "Learn Spring Boot",
                TaskStatus.COMPLETED,
                LocalDateTime.now()
        );

        when(taskService.updateTaskStatus(
                1L, TaskStatus.COMPLETED))
                .thenReturn(response);

        mockMvc.perform(patch("/api/tasks/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                          "status": "COMPLETED"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                        .value("COMPLETED"));
    }

    // Test 5: Delete task
    @Test
    void shouldDeleteTask() throws Exception {

        doNothing().when(taskService).deleteTask(1L);

        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isNoContent());

        verify(taskService).deleteTask(1L);
    }

    @Test
    void shouldGetTaskById() throws Exception {

        TaskResponse response = new TaskResponse(
                1L,
                "Learn Spring Boot",
                TaskStatus.TODO,
                LocalDateTime.now()
        );

        when(taskService.getTaskById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title")
                        .value("Learn Spring Boot"));
    }

    @Test
    void shouldReturn404WhenTaskNotFound() throws Exception {

        when(taskService.getTaskById(100L))
                .thenThrow(
                        new TaskNotFoundException(
                                "Task not found with id: 100"
                        )
                );

        mockMvc.perform(get("/api/tasks/100"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Task not found with id: 100"));
    }
}
