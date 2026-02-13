# Task Management System

A full-stack web application for managing tasks with user authentication and email reminders.

## Technologies Used

**Backend:**
- Java 17
- Spring Boot 3.x
- Spring Security with JWT
- Spring Mail
- MySQL Database
- Maven

**Frontend:**
- HTML, CSS, JavaScript
- Fetch API for REST calls

## Features

- User registration and login with JWT authentication
- Role-based access control (USER/ADMIN)
- Create, read, update, and delete tasks
- Set reminder times for tasks
- Email notifications (first reminder at set time, second after 5 minutes, then daily)
- Mark tasks as complete
- Separate views for active and completed tasks
- User profile management

## Setup Instructions

### Database Setup

1. Install MySQL and create database:
```sql
CREATE DATABASE task_management_db;
```

2. Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Email Configuration

1. Enable 2-Factor Authentication on your Gmail account
2. Generate an App Password: Google Account → Security → 2-Step Verification → App passwords
3. Update email settings in `application.properties`:
```properties
spring.mail.username=your_email@gmail.com
spring.mail.password=your_16_char_app_password
```

### Running the Application

1. Start the backend:
```bash
mvn spring-boot:run
```
Backend runs on http://localhost:8080

2. Open frontend:
   - Open `frontend/login.html` in a web browser
   - Or use a local server like Live Server

## API Endpoints

### Authentication
- POST `/api/auth/register` - Register new user
- POST `/api/auth/login` - Login user

### Tasks
- GET `/api/user/tasks/active` - Get active tasks
- GET `/api/user/tasks/completed` - Get completed tasks
- POST `/api/user/tasks` - Create new task
- PUT `/api/user/tasks/{id}` - Update task
- PUT `/api/user/tasks/{id}/complete` - Mark task complete
- DELETE `/api/user/tasks/{id}` - Delete task

### User
- GET `/api/user/profile` - Get user profile

## Project Structure

```
task-management-system/
├── src/main/java/com/taskmanagement/
│   ├── controller/     # REST controllers
│   ├── service/        # Business logic
│   ├── repository/     # Database access
│   ├── entity/         # JPA entities
│   ├── dto/            # Data transfer objects
│   ├── security/       # JWT and security config
│   └── exception/      # Exception handling
├── frontend/
│   ├── css/           # Stylesheets
│   ├── js/            # JavaScript files
│   └── *.html         # HTML pages
└── pom.xml            # Maven dependencies
```
