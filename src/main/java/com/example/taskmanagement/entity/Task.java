
package com.example.taskmanagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity //	Marks the class as a database entity
@Table(name = "tasks") // Specifies the database table name
public class Task {

    @Id // Identifies the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Automatically generates the ID
    private Long id;

    @Column(nullable = false, length = 150) // Defines database column properties
    private String title;

    @Enumerated(EnumType.STRING) // Specifies how enum values are stored
    @Column(nullable = false, length = 20)
    private TaskStatus status = TaskStatus.TODO;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Default constructor required by JPA
    public Task() {
    }

    // Automatically set creation time before saving
    @PrePersist // Executes before inserting a new record
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
