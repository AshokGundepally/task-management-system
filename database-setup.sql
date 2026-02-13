-- Task Management System Database Setup Script
-- Run this script in MySQL Workbench or MySQL Command Line

-- Create Database
CREATE DATABASE IF NOT EXISTS task_management_db;

-- Use Database
USE task_management_db;

-- Create Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    reset_token VARCHAR(255) DEFAULT NULL,
    reset_token_expiry DATETIME DEFAULT NULL,
    INDEX idx_email (email),
    INDEX idx_reset_token (reset_token)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Verify Table Creation
DESCRIBE users;

-- Sample Query to Check Users (after registration)
-- SELECT * FROM users;

-- Sample Query to Check User by Email
-- SELECT * FROM users WHERE email = 'test@example.com';

-- Sample Query to Check Admin Users
-- SELECT * FROM users WHERE role = 'ADMIN';

-- Clean Up (Use with caution - deletes all data)
-- TRUNCATE TABLE users;

-- Drop Database (Use with caution)
-- DROP DATABASE task_management_db;

SHOW TABLES;
