package com.example.taskmanagement.integration;

import com.example.taskmanagement.dto.TaskResponse;
import com.example.taskmanagement.entity.TaskStatus;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class TaskIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateAndRetrieveTask() throws Exception {

        // Step 1: Create task
        mockMvc.perform(post("/api/tasks")
                        .contentType(APPLICATION_JSON)
                        .content("""
                        {
                          "title": "Integration Testing"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title")
                        .value("Integration Testing"))
                .andExpect(jsonPath("$.status")
                        .value("TODO"));

        // Step 2: Retrieve all tasks
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title")
                        .value("Integration Testing"));
    }

    @Test
    void shouldUpdateTaskStatus() throws Exception {

        // Create a task first
        String response = mockMvc.perform(post("/api/tasks")
                        .contentType(APPLICATION_JSON)
                        .content("""
                            {
                              "title": "Learn Java"
                            }
                            """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Extract generated task ID
        Long taskId = objectMapper
                .readTree(response)
                .get("id")
                .asLong();

        // Update status
        mockMvc.perform(patch("/api/tasks/" + taskId + "/status")
                        .contentType(APPLICATION_JSON)
                        .content("""
                            {
                              "status": "COMPLETED"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }

    @Test
    void shouldDeleteTask() throws Exception {

        // Create a task
        String response = mockMvc.perform(post("/api/tasks")
                        .contentType(APPLICATION_JSON)
                        .content("""
                            {
                              "title": "Delete this task"
                            }
                            """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long taskId = objectMapper
                .readTree(response)
                .get("id")
                .asLong();

        // Delete task
        mockMvc.perform(delete("/api/tasks/" + taskId))
                .andExpect(status().isNoContent());

        // Verify task is no longer available
        mockMvc.perform(get("/api/tasks/" + taskId))
                .andExpect(status().isNotFound());
    }
}

//@SpringBootTest	            Loads the complete Spring Boot application
//@AutoConfigureMockMvc	        Allows HTTP requests without starting a real web server
//"@ActiveProfiles(""test"")"	Loads application-test.properties
//@Transactional	            Rolls back database changes after the test