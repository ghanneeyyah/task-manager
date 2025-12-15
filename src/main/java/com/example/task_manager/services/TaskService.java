package com.example.task_manager.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import com.example.task_manager.dto.CreateTaskRequest;
import com.example.task_manager.dto.TaskResponse;
import com.example.task_manager.dto.UpdateTaskRequest;
import com.example.task_manager.exception.domain.ProjectNotFoundException;
import com.example.task_manager.exception.domain.TaskNotFoundException;
import com.example.task_manager.exception.domain.UserNotFoundException;
import com.example.task_manager.mappers.TaskMapper;
import com.example.task_manager.model.Project;
import com.example.task_manager.model.Task;
import com.example.task_manager.model.User;
import com.example.task_manager.repositories.ProjectRepo;
import com.example.task_manager.repositories.TaskRepo;
import com.example.task_manager.repositories.UserRepo;

@Service
public class TaskService {
    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private ProjectRepo projectRepo;

    @Autowired
    private UserRepo userRepo;

   @Autowired
   private TaskMapper taskMapper;


    @Caching(evict={
        @CacheEvict(value ="TaskByProject", key="#request.id +'_' + #request.name")
    })
    public TaskResponse createTask(CreateTaskRequest request) {
        Project project = projectRepo.findById(request.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        User user = project.getUser();
        if (user == null) {
            throw new RuntimeException("Project has no assigned user");
        }

        Task task = taskMapper.toEntity(request);
        task.setProject(project); // ✅ attach relationship
        task.setUser(user);

        Task savedTask = taskRepo.save(task);
        return taskMapper.toResponse(savedTask);
    }

    @Caching(evict={
        @CacheEvict(value ="TaskByProject", key="#request.id +'_' + #request.name")
    })
    public TaskResponse updateTask(Long id, UpdateTaskRequest request) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        taskMapper.updateEntity(request, task);
        taskRepo.save(task);
        return taskMapper.toResponse(task);
    }
    
    @Cacheable( value="TaskByProject", key ="#username +'_' + #projectName")
    public List<TaskResponse> getTaskByProject(String projectName, String username) {
        User user = userRepo.findByUsername(username)
            .orElseThrow(() -> new UserNotFoundException(username));

        Project project = projectRepo.findByNameAndUser(projectName, user)
            .orElseThrow(() -> new ProjectNotFoundException(projectName));

        List<Task> tasks = taskRepo.findByProject(project);

        List<TaskResponse> response = tasks.stream()
                .map(taskMapper::toResponse)
                .toList();

        return response;
    }

    @Cacheable(value="TaskByProjectId", key="#username +'_' #projectId")
    public List<TaskResponse> getTaskByProject(long projectId) {
        Project project = projectRepo.findById(projectId)
            .orElseThrow(() -> new ProjectNotFoundException(projectId));

        List<Task> tasks = taskRepo.findByProject(project);

        List<TaskResponse> response = tasks.stream()
                .map(taskMapper::toResponse)
                .toList();

        return response;
    }

}
