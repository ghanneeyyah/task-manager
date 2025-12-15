package com.example.task_manager.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.task_manager.exception.domain.UserNotFoundException;
import com.example.task_manager.model.User;
import com.example.task_manager.repositories.UserRepo;

@Service
public class UserService implements UserDetailsService{
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordService passwordService;


    public User createUser(User user){
        String hashedPassword = passwordService.hashPassword(user.getPassword());
        user.setPassword(hashedPassword);
        return userRepo.save(user);
    }

    public boolean login(String username, String plainPassword){
        User userFound = userRepo.findByUsername(username).orElseThrow(()-> new UserNotFoundException(username));
        
        return passwordService.checkPassword(plainPassword, userFound.getPassword());        
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUsername(username).orElseThrow(()-> new UserNotFoundException(username));
        

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities("USER")   // later you can add roles/permissions
                .build();
    }

}
