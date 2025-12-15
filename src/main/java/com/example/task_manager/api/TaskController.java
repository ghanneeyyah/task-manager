package com.example.task_manager.api;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task_manager.dto.CreateTaskRequest;
import com.example.task_manager.dto.TaskResponse;
import com.example.task_manager.dto.UpdateTaskRequest;

import com.example.task_manager.services.TaskService;

@RequestMapping("api/task")
@RestController
public class TaskController {
    
    @Autowired
    private TaskService taskService;



    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody CreateTaskRequest request){
        return ResponseEntity.ok(taskService.createTask(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable long id, @RequestBody UpdateTaskRequest request){
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    @GetMapping("/project/name/{projectName}")
    public ResponseEntity<?> getTaskByProjectName(@PathVariable String projectName, String username) {
        return ResponseEntity.ok(taskService.getTaskByProject(projectName, username));
    }

    @GetMapping("/project/id/{projectId}")
    public ResponseEntity<?> getTaskByProjectId(@PathVariable Long projectId) {
        return ResponseEntity.ok(taskService.getTaskByProject(projectId));
    }
}
