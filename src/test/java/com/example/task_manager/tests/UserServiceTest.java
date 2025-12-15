package com.example.task_manager.tests;

import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.task_manager.model.User;
import com.example.task_manager.services.UserService;

import jakarta.transaction.Transactional;


@SpringBootTest
@Transactional
public class UserServiceTest {
    @Autowired
    private UserService userService;
    
    

    @Test 
    void TestCreateUser(){
        User user = new User("testUsers", "1234567");
        User savedUser = userService.createUser(user);
        
        assertEquals("testUsers", savedUser.getUsername());
    }

    @Test 
    void TestLogin(){
        User user = new User("testUser", "1234567");
        boolean result = userService.login(user.getUsername(), user.getPassword());
        assertEquals(true, result);
    }
}
