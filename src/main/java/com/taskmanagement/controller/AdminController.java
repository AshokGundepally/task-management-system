package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse> adminDashboard(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(new ApiResponse(true, "Welcome to Admin Dashboard, " + email));
    }
    
    @GetMapping("/users")
    public ResponseEntity<ApiResponse> getAllUsers(Authentication authentication) {
        return ResponseEntity.ok(new ApiResponse(true, "List of all users (Admin only)"));
    }
}
