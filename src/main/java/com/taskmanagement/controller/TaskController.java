package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.dto.TaskRequest;
import com.taskmanagement.dto.TaskResponse;
import com.taskmanagement.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/user/tasks")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request, 
                                                     Authentication authentication) {
        String email = authentication.getName();
        TaskResponse response = taskService.createTask(request, email);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(Authentication authentication) {
        String email = authentication.getName();
        List<TaskResponse> tasks = taskService.getAllTasksForUser(email);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<TaskResponse>> getActiveTasks(Authentication authentication) {
        String email = authentication.getName();
        List<TaskResponse> tasks = taskService.getActiveTasks(email);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/completed")
    public ResponseEntity<List<TaskResponse>> getCompletedTasks(Authentication authentication) {
        String email = authentication.getName();
        List<TaskResponse> tasks = taskService.getCompletedTasks(email);
        return ResponseEntity.ok(tasks);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id,
                                                     @Valid @RequestBody TaskRequest request,
                                                     Authentication authentication) {
        String email = authentication.getName();
        TaskResponse response = taskService.updateTask(id, request, email);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteTask(@PathVariable Long id,
                                                    Authentication authentication) {
        String email = authentication.getName();
        taskService.deleteTask(id, email);
        return ResponseEntity.ok(new ApiResponse(true, "Task deleted successfully"));
    }
    
    @PutMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> markTaskComplete(@PathVariable Long id,
                                                          Authentication authentication) {
        String email = authentication.getName();
        TaskResponse response = taskService.markTaskComplete(id, email);
        return ResponseEntity.ok(response);
    }
}
