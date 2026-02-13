package com.taskmanagement.dto;

import com.taskmanagement.entity.Task;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TaskRequest {
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    private Task.Status status;
    
    private LocalDateTime reminderTime;
}
