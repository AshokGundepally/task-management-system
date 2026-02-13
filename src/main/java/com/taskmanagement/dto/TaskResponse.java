package com.taskmanagement.dto;

import com.taskmanagement.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private Task.Status status;
    private LocalDateTime reminderTime;
    private Boolean isCompleted;
    private LocalDateTime completedAt;
    
    public static TaskResponse fromEntity(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getReminderTime(),
            task.getIsCompleted(),
            task.getCompletedAt()
        );
    }
}
