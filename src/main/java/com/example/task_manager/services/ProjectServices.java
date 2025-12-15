package com.example.task_manager.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.task_manager.dto.CreateProjectRequest;
import com.example.task_manager.dto.ProjectResponse;
import com.example.task_manager.dto.UpdateProjectRequest;
import com.example.task_manager.exception.domain.ProjectNotFoundException;
import com.example.task_manager.exception.domain.UserNotFoundException;
import com.example.task_manager.mappers.ProjectMapper;
import com.example.task_manager.model.Project;
import com.example.task_manager.model.User;
import com.example.task_manager.repositories.ProjectRepo;
import com.example.task_manager.repositories.UserRepo;

@Service
public class ProjectServices {
    @Autowired
    private ProjectRepo projectRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProjectMapper projectMapper;


    @Caching(evict = {
        @CacheEvict(value = "ProjectsByUser", key = "#username")
    })
    public ProjectResponse createProject(CreateProjectRequest request, String username){
        // 1. Find the user
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Map request to Project entity
        Project project = projectMapper.toEntity(request);

        // 3. Assign user
        project.setUser(user);

        // 4. Save project
        projectRepo.save(project);

        // optional: preload project cache
        //cacheManager.getCache("Project").put(username + "_" + project.getName(), response);


        // 5. Map to response
        return projectMapper.toResponse(project);
    }

    @Caching(evict={
        @CacheEvict( value = "Project", key="#username + '_' + request.name"),
        @CacheEvict(value = "ProjectsByUser", key ="#username")
    })
    public ProjectResponse updateProject(String username, Long projectId, UpdateProjectRequest request) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(()-> new UserNotFoundException(username));
        Project project = projectRepo.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(projectId));

        if (!project.getUser().equals(user)) {
            throw new RuntimeException("Unauthorised project access");
        }
        projectMapper.updateEntity(request, project);
        projectRepo.save(project);
        return projectMapper.toResponse(project);
    }

    @Cacheable(value = "ProjectsByUser", key="#username")
    public ResponseEntity<List<ProjectResponse>> getAllProjects(String username){
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();;
        }
        User userFound = userRepo.findByUsername(username)
            .orElseThrow(()-> new UserNotFoundException(username));

        List<Project> projects =projectRepo.findByUser(userFound);
        List<ProjectResponse> responses = projects.stream().map(projectMapper::toResponse).toList();
        return ResponseEntity.ok(responses);
    }
    

    @Cacheable(value="Project", key="#username + '_' + #projectName" )
    public ResponseEntity<ProjectResponse> getProjectByName(String username, String projectName){
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();;
        }
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        Project project = projectRepo.findByNameAndUser(projectName, user)
            .orElseThrow(() -> new ProjectNotFoundException(projectName));
        ProjectResponse responses = projectMapper.toResponse(project);
        return ResponseEntity.ok(responses);
    }

    @Caching(evict={
        @CacheEvict( value = "Project", key="#username + '_' + request.name"),
        @CacheEvict(value = "ProjectsByUser", key ="#username")
    })
    public void deleteProject(String username, String projectName) {
        User user = userRepo.findByUsername(username)
            .orElseThrow(() -> new UserNotFoundException(username));

        Project project = projectRepo.findByNameAndUser(projectName, user)
            .orElseThrow(() -> new ProjectNotFoundException(projectName));

        projectRepo.delete(project);
    }
    
}
