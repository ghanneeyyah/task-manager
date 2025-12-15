package com.example.task_manager.exception.domain;

import com.example.task_manager.exception.NotFoundException;

public class UserNotFoundException extends NotFoundException {

    public UserNotFoundException(String username) {
        super("User with name " + username + " was not found");
    }
    
}
