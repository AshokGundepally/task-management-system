package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.dto.UserProfileResponse;
import com.taskmanagement.entity.User;
import com.taskmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse> userDashboard(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(new ApiResponse(true, "Welcome to User Dashboard, " + email));
    }
    
    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> userProfile(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        UserProfileResponse profile = new UserProfileResponse(
            user.getUsername(),
            user.getEmail(),
            user.getRole().name()
        );
        return ResponseEntity.ok(profile);
    }
}
