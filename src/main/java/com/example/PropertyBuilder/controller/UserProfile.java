package com.example.PropertyBuilder.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PropertyBuilder.model.User;
import com.example.PropertyBuilder.service.UserService;

@RestController("/api/v1/users")
public class UserProfile {

    @Autowired

    private UserService service;

   @GetMapping("/me")
    public ResponseEntity<User> getUserProfile(Principal principal) {
        String userId = principal.getName();
        
        User userProfile = service.getUserProfileById(Long.valueOf(userId));
        
        return ResponseEntity.ok(userProfile);
    }
}
