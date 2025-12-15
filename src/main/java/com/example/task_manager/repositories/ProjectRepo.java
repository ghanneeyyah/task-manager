package com.example.task_manager.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.task_manager.model.Project;
import com.example.task_manager.model.User;

@Repository
public interface ProjectRepo extends JpaRepository<Project, Long> {
    Optional<Project>  findByNameAndUser(String name, User user);

    List<Project> findByUser(User user);

    
    
}
