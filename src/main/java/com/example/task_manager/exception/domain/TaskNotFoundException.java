package com.example.task_manager.exception.domain;

import com.example.task_manager.exception.NotFoundException;

public class TaskNotFoundException extends NotFoundException{

    public TaskNotFoundException(long taskId) {
        super("Task "+ taskId + " was not found");
    }

    public TaskNotFoundException(String taskId) {
        super("Task "+ taskId + " was not found");
    }
    
}
