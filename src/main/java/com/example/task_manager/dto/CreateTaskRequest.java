package com.example.task_manager.dto;

import java.time.LocalDate;
import com.example.task_manager.model.enums.Priority;
import com.example.task_manager.model.enums.Status;

public class CreateTaskRequest {

    private String title;
    private LocalDate dueDate;
    private Status status;
    private String description;
    private Priority priority;
    private long projectId;

    // --- Getters & Setters ---
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Status getStatus() { return status; }   // fixed typo
    public void setStatus(Status status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public long getProjectId() { return projectId; }
    public void setProjectId(long projectId) { this.projectId = projectId; }
}
