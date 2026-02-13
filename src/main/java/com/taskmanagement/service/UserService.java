package com.taskmanagement.service;

import com.taskmanagement.entity.User;
import com.taskmanagement.exception.CustomExceptions;
import com.taskmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomExceptions.UserNotFoundException("User not found with email: " + email));
    }
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    public User save(User user) {
        return userRepository.save(user);
    }
    
    public User findByResetToken(String resetToken) {
        return userRepository.findByResetToken(resetToken)
                .orElseThrow(() -> new CustomExceptions.InvalidTokenException("Invalid reset token"));
    }
}
