package com.example.task_manager.exception.domain;

import com.example.task_manager.exception.NotFoundException;

public class ProjectNotFoundException extends NotFoundException {

    public ProjectNotFoundException(String projectName) {
        super("Project with name " +projectName+ " not found");
    }

    public ProjectNotFoundException(long projectId) {
        super("Project with id " +projectId+ " not found");
    }
    
}
