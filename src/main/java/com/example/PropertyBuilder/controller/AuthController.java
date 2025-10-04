package com.example.PropertyBuilder.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PropertyBuilder.dto.AuthResponse;
import com.example.PropertyBuilder.dto.LoginRequest;
import com.example.PropertyBuilder.dto.UserRequest;
import com.example.PropertyBuilder.model.User;
import com.example.PropertyBuilder.service.AuthService;

@RestController 
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@Valid @RequestBody UserRequest request) {
        User createdUser = authService.registerUser(request);
        
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.loginUser(request);
        
        return ResponseEntity.ok(response);
    }
}