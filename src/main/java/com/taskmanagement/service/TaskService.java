package com.taskmanagement.service;

import com.taskmanagement.dto.TaskRequest;
import com.taskmanagement.dto.TaskResponse;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.User;
import com.taskmanagement.exception.CustomExceptions;
import com.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private UserService userService;
    
    public TaskResponse createTask(TaskRequest request, String email) {
        User user = userService.findByEmail(email);
        
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus() != null ? request.getStatus() : Task.Status.PENDING);
        task.setReminderTime(request.getReminderTime());
        task.setReminderSent(false);
        task.setIsCompleted(false);
        task.setUser(user);
        
        Task savedTask = taskRepository.save(task);
        return TaskResponse.fromEntity(savedTask);
    }
    
    public List<TaskResponse> getActiveTasks(String email) {
        return taskRepository.findByUserEmailAndIsCompletedFalse(email)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    public List<TaskResponse> getCompletedTasks(String email) {
        return taskRepository.findByUserEmailAndIsCompletedTrue(email)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    public List<TaskResponse> getAllTasksForUser(String email) {
        return taskRepository.findByUserEmail(email)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }
    
    public TaskResponse updateTask(Long id, TaskRequest request, String email) {
        Task task = taskRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new CustomExceptions.UserNotFoundException("Task not found or access denied"));
        
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }
        if (request.getReminderTime() != null) {
            task.setReminderTime(request.getReminderTime());
            task.setReminderSent(false);
        }
        
        Task updatedTask = taskRepository.save(task);
        return TaskResponse.fromEntity(updatedTask);
    }
    
    public void deleteTask(Long id, String email) {
        Task task = taskRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new CustomExceptions.UserNotFoundException("Task not found or access denied"));
        
        taskRepository.delete(task);
    }
    
    public TaskResponse markTaskComplete(Long id, String email) {
        Task task = taskRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new CustomExceptions.UserNotFoundException("Task not found or access denied"));
        
        task.setIsCompleted(true);
        task.setCompletedAt(java.time.LocalDateTime.now());
        task.setStatus(Task.Status.COMPLETED);
        
        Task updatedTask = taskRepository.save(task);
        return TaskResponse.fromEntity(updatedTask);
    }
}
