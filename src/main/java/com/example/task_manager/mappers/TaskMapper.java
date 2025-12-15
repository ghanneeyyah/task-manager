package com.example.task_manager.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.task_manager.dto.CreateTaskRequest;
import com.example.task_manager.dto.TaskResponse;
import com.example.task_manager.dto.UpdateTaskRequest;
import com.example.task_manager.model.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    // CreateTaskRequest -> Task
    @Mapping(target = "id", ignore = true)          
    @Mapping(target = "project", ignore = true)     
    @Mapping(target = "user", ignore = true)        
    Task toEntity(CreateTaskRequest request);

    // Task -> TaskResponse
    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "project.name", target = "projectName")
    TaskResponse toResponse(Task task);

    // UpdateTaskRequest -> update Task entity
    void updateEntity(UpdateTaskRequest request, @MappingTarget Task task);
}
