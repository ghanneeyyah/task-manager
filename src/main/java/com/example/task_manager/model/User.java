package com.example.task_manager.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;


@Entity
@Table(name="user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String username;
    
    @Size(min = 6)
    private String password;
    
    private boolean isLoggedIn = false;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Project> projects = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks = new ArrayList<>();

    public User(){}

    public User(String username, String password){
        this.username = username;
        this.password = password;
    }

    public User(long id, String username, String password, boolean isLoggedIn, List<Project> projects){
        this.id = id;
        this.username = username;
        this.password = password;
        this.isLoggedIn = isLoggedIn;
        this.projects = projects;
    }

    
    public long getId(){
        return id;
    }
    public void setId(long id){
        this.id = id;
    }

    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;
    }

    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password = password;
    }

    public boolean getIsLoggedIn(){
        return isLoggedIn;
    }
    public void setIsLoggedIn(boolean isLoggedIn){
        this.isLoggedIn = isLoggedIn;
    }

    public List<Project> getProject(){
        return projects;
    }
    public void setProject(List<Project> projects){
        this.projects = projects;
    }

    public List<Task> getTasks(){
        return tasks;
    }
    public void setTasks(List<Task> tasks){
        this.tasks = tasks;
    }
}
