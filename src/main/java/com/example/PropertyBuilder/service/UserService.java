package com.example.PropertyBuilder.service;

import com.example.PropertyBuilder.model.User;
import com.example.PropertyBuilder.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}

@Service
public class UserService {

    private static final String USER_NOT_FOUND_MESSAGE = "User not found with ID: ";

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserProfileById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND_MESSAGE + userId));
    }
}