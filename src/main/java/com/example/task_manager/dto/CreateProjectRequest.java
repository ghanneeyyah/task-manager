package com.example.task_manager.dto;

public class CreateProjectRequest {
    private String name;
    private String description; 

    private long userId;

    
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }

     public long getUserId(){
        return userId;
    }

    public void setUserId(long userId){
        this.userId = userId;
    }

}
