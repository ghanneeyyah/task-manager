package com.example.task_manager.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.task_manager.model.Project;
import com.example.task_manager.model.Task;

@Repository
public interface TaskRepo extends JpaRepository<Task, Long>{
    Task findByTitle(String Title);

    List<Task> findByProject(Project project);

}
