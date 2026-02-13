package com.taskmanagement.service;

import com.taskmanagement.entity.Task;
import com.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@EnableScheduling
public class ReminderScheduler {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private EmailService emailService;
    
    @Scheduled(fixedRate = 60000)
    @Transactional
    public void checkAndSendReminders() {
        try {
            LocalDateTime now = LocalDateTime.now();
            System.out.println("[SCHEDULER] Running at: " + now);
            
            List<Task> tasksToRemind = taskRepository.findByReminderTimeBeforeAndIsCompletedFalse(now);
            System.out.println("[SCHEDULER] Found " + tasksToRemind.size() + " incomplete tasks with passed reminder time");
            
            int successCount = 0;
            int failCount = 0;
            
            for (Task task : tasksToRemind) {
                if (shouldSendReminder(task, now)) {
                    try {
                        System.out.println("[EMAIL] Attempting to send to: " + task.getUser().getEmail());
                        System.out.println("[EMAIL] Task: " + task.getTitle());
                        
                        emailService.sendTaskReminder(
                            task.getUser().getEmail(),
                            task.getUser().getUsername(),
                            task.getTitle(),
                            task.getDescription()
                        );
                        
                        updateReminderTracking(task, now);
                        taskRepository.save(task);
                        successCount++;
                        System.out.println("[EMAIL] ✓ Successfully sent to: " + task.getUser().getEmail());
                    } catch (Exception e) {
                        failCount++;
                        System.err.println("[ERROR] ✗ Failed to send email to: " + task.getUser().getEmail());
                        System.err.println("[ERROR] Reason: " + e.getClass().getName() + ": " + e.getMessage());
                    }
                }
            }
            
            if (tasksToRemind.size() > 0) {
                System.out.println("[SCHEDULER] Summary: " + successCount + " sent, " + failCount + " failed");
            }
        } catch (Exception e) {
            System.err.println("[SCHEDULER ERROR] Critical error in scheduler: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private boolean shouldSendReminder(Task task, LocalDateTime now) {
        // Initialize null values for old tasks
        if (task.getReminderCount() == null) {
            task.setReminderCount(0);
        }
        
        // First reminder: when reminder time arrives
        if (task.getFirstReminderSentAt() == null) {
            return true;
        }
        
        LocalDateTime firstSent = task.getFirstReminderSentAt();
        LocalDateTime lastSent = task.getLastReminderSentAt();
        
        // Second reminder: 5 minutes after first (same day)
        if (task.getReminderCount() == 1) {
            long minutesSinceFirst = java.time.Duration.between(firstSent, now).toMinutes();
            return minutesSinceFirst >= 5;
        }
        
        // Daily reminders: at the same time as original reminder time
        if (task.getReminderCount() >= 2) {
            LocalDateTime originalTime = task.getReminderTime();
            LocalDateTime nextReminderTime = lastSent.plusDays(1)
                .withHour(originalTime.getHour())
                .withMinute(originalTime.getMinute())
                .withSecond(0);
            
            return now.isAfter(nextReminderTime) || now.isEqual(nextReminderTime);
        }
        
        return false;
    }
    
    private void updateReminderTracking(Task task, LocalDateTime now) {
        if (task.getFirstReminderSentAt() == null) {
            task.setFirstReminderSentAt(now);
        }
        task.setLastReminderSentAt(now);
        task.setReminderCount(task.getReminderCount() + 1);
        task.setReminderSent(true);
    }
}
