package com.example.task_manager.api;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.task_manager.dto.CreateProjectRequest;
import com.example.task_manager.dto.ProjectResponse;
import com.example.task_manager.dto.UpdateProjectRequest;
import com.example.task_manager.services.ProjectServices;

import jakarta.validation.Valid;

@RequestMapping("api/projects")
@RestController
public class ProjectController {
    @Autowired
    private ProjectServices projectServices;

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
            @RequestBody CreateProjectRequest request,
            @RequestParam String username) {
        return ResponseEntity.ok( projectServices.createProject(request, username));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(
            @PathVariable long id,
            @Valid @RequestBody UpdateProjectRequest request,
            Authentication authentication) {

        String username = authentication.getName(); // comes from JWT / SecurityContext
        ProjectResponse updated = projectServices.updateProject(username, id, request);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("getproject")
    public ResponseEntity<?> getAllProjects(@RequestParam String username){
        return projectServices.getAllProjects(username);
    }


    @GetMapping("{name}")
    public ResponseEntity<?> getProjectByName(@RequestParam String username,@PathVariable String name){
        return projectServices.getProjectByName(username, name);
    }


    


}
