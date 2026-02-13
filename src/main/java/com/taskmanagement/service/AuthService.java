package com.taskmanagement.service;

import com.taskmanagement.dto.*;
import com.taskmanagement.entity.User;
import com.taskmanagement.exception.CustomExceptions;
import com.taskmanagement.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthService {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    // User Registration
    public ApiResponse register(RegisterRequest request) {
        if (userService.existsByEmail(request.getEmail())) {
            throw new CustomExceptions.UserAlreadyExistsException("Email already exists");
        }
        
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // Set role (default USER if not specified)
        if (request.getRole() != null && request.getRole().equalsIgnoreCase("ADMIN")) {
            user.setRole(User.Role.ADMIN);
        } else {
            user.setRole(User.Role.USER);
        }
        
        userService.save(user);
        return new ApiResponse(true, "User registered successfully");
    }
    
    // User Login
    public LoginResponse login(LoginRequest request) {
        User user = userService.findByEmail(request.getEmail());
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new CustomExceptions.InvalidCredentialsException("Invalid email or password");
        }
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        
        return new LoginResponse(token, user.getEmail(), user.getUsername(), user.getRole().name(), "Login successful");
    }
    
    // Forgot Password
    public ApiResponse forgotPassword(ForgotPasswordRequest request) {
        User user = userService.findByEmail(request.getEmail());
        
        String resetToken = UUID.randomUUID().toString();
        user.setResetToken(resetToken);
        user.setResetTokenExpiry(LocalDateTime.now().plusMinutes(15));
        
        userService.save(user);
        
        String resetLink = "http://localhost:8080/api/auth/reset-password?token=" + resetToken;
        return new ApiResponse(true, "Password reset link: " + resetLink);
    }
    
    // Reset Password
    public ApiResponse resetPassword(ResetPasswordRequest request) {
        User user = userService.findByResetToken(request.getResetToken());
        
        if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new CustomExceptions.TokenExpiredException("Reset token has expired");
        }
        
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.setResetToken(null);
        user.setResetTokenExpiry(null);
        
        userService.save(user);
        return new ApiResponse(true, "Password reset successfully");
    }
}
