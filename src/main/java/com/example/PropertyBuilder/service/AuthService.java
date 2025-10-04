package com.example.PropertyBuilder.service;

import com.example.PropertyBuilder.dto.AuthResponse;
import com.example.PropertyBuilder.dto.LoginRequest;
import com.example.PropertyBuilder.dto.UserRequest;
import com.example.PropertyBuilder.model.User;
import com.example.PropertyBuilder.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public User registerUser(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + userRequest.getEmail());
        }

        User newUser = new User(
            userRequest.getEmail(),
            userRequest.getPassword(), 
            userRequest.getFullName()
        );

        return userRepository.save(newUser);
    }

    public AuthResponse loginUser(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new NoSuchElementException("Invalid login credentials."));

        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new NoSuchElementException("Invalid login credentials.");
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(token);
    }
}
