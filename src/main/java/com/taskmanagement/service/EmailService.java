package com.taskmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Value("${spring.mail.username}")
    private String fromEmail;
    
    public void sendTaskReminder(String toEmail, String username, String taskTitle, String taskDescription) {
        try {
            System.out.println("[EMAIL SERVICE] Preparing email...");
            System.out.println("[EMAIL SERVICE] From: " + fromEmail);
            System.out.println("[EMAIL SERVICE] To: " + toEmail);
            
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Task Reminder: " + taskTitle);
            message.setText(
                "Hello " + username + ",\n\n" +
                "This is a reminder for your task:\n\n" +
                "Title: " + taskTitle + "\n" +
                "Description: " + (taskDescription != null ? taskDescription : "No description") + "\n\n" +
                "Please complete this task at your earliest convenience.\n\n" +
                "Best regards,\n" +
                "Task Management System"
            );
            
            System.out.println("[EMAIL SERVICE] Sending email...");
            mailSender.send(message);
            System.out.println("[EMAIL SERVICE] Email sent successfully!");
        } catch (Exception e) {
            System.err.println("[EMAIL ERROR] Failed to send email: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Email sending failed", e);
        }
    }
}
