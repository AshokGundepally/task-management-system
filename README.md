# Task Management System

Full-stack task management application with email reminders.

## Features
- User registration & JWT authentication
- Task CRUD operations with role-based access
- Email reminders (first email at reminder time, second after 5 minutes, then daily)
- Task completion tracking
- Active/Completed tasks tabs

## Tech Stack
**Backend:** Spring Boot 3.x, Java 17, MySQL, Spring Security, JWT, Spring Mail  
**Frontend:** HTML, CSS, Vanilla JavaScript

## Setup Instructions

### 1. Database Setup
```sql
CREATE DATABASE task_management_db;
```

### 2. Configure Application Properties
Copy `application.properties.example` to `application.properties`:
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edit `application.properties` and set your credentials:
```properties
# Database
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

# Email (Gmail App Password)
spring.mail.username=YOUR_EMAIL@gmail.com
spring.mail.password=YOUR_GMAIL_APP_PASSWORD

# JWT Secret (generate your own)
jwt.secret=YOUR_SECRET_KEY
```

### 3. Gmail App Password Setup
1. Enable 2-Factor Authentication on your Gmail account
2. Go to Google Account → Security → 2-Step Verification → App passwords
3. Generate app password for "Mail"
4. Use the 16-character password in `application.properties`

### 4. Run Backend
```bash
cd task-management-system
mvn spring-boot:run
```
Backend runs on: http://localhost:8080

### 5. Run Frontend
Open `frontend/login.html` in browser or use Live Server

## API Endpoints
- POST `/api/auth/register` - Register user
- POST `/api/auth/login` - Login user
- GET `/api/user/tasks/active` - Get active tasks
- GET `/api/user/tasks/completed` - Get completed tasks
- POST `/api/user/tasks` - Create task
- PUT `/api/user/tasks/{id}` - Update task
- PUT `/api/user/tasks/{id}/complete` - Mark complete
- DELETE `/api/user/tasks/{id}` - Delete task

## Email Reminder Logic
- **First email:** Sent when reminder time arrives
- **Second email:** Sent 5 minutes after first email
- **Daily emails:** Sent every day at the same time as original reminder until task is completed

## Security Notes
- Never commit `application.properties` with real credentials
- Use environment variables in production
- Rotate JWT secret regularly
- Use strong MySQL passwords

## License
MIT
