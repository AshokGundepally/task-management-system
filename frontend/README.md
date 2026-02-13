# Task Management System - Frontend

Simple, beginner-friendly frontend using HTML, CSS, and Vanilla JavaScript.

## 📁 Project Structure

```
frontend/
├── login.html          # Login page
├── register.html       # Registration page
├── dashboard.html      # Dashboard with task management
├── css/
│   └── style.css      # All styles
└── js/
    └── app.js         # All JavaScript functions
```

## 🚀 How to Run

### Option 1: Direct File Opening
1. Navigate to the `frontend` folder
2. Double-click `login.html` to open in browser

### Option 2: Using Live Server (Recommended)
1. Install VS Code extension: "Live Server"
2. Right-click on `login.html`
3. Select "Open with Live Server"

### Option 3: Using Python HTTP Server
```bash
cd frontend
python -m http.server 8000
```
Then open: http://localhost:8000/login.html

## ⚠️ Important: Enable CORS in Backend

Add this to your Spring Boot application:

### Create CorsConfig.java

```java
package com.taskmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
```

## 📝 Usage Flow

### 1. Register New User
- Open `register.html`
- Enter username, email, password
- Click "Register"
- Redirects to login page

### 2. Login
- Open `login.html`
- Enter email and password
- Click "Login"
- JWT token saved in localStorage
- Redirects to dashboard

### 3. Dashboard
- View welcome message with your email
- Create new tasks
- View all your tasks
- Update tasks (click Update button)
- Delete tasks (click Delete button)
- Logout (removes token and redirects to login)

## 🎨 Features

✅ Modern gradient background (purple/blue theme)
✅ Card-style forms with smooth animations
✅ Responsive design
✅ Hover effects on buttons
✅ Clean task cards with status badges
✅ Auto-redirect if not logged in
✅ Error and success messages
✅ JWT token management

## 🔐 Security

- JWT token stored in localStorage
- Token sent in Authorization header
- Auto-logout on 401/403 errors
- Token removed on logout

## 🎯 API Endpoints Used

### Authentication
- POST `/api/auth/register` - Register new user
- POST `/api/auth/login` - Login user
- POST `/api/auth/logout` - Logout user

### Tasks
- POST `/api/user/tasks` - Create task
- GET `/api/user/tasks` - Get all user tasks
- PUT `/api/user/tasks/{id}` - Update task
- DELETE `/api/user/tasks/{id}` - Delete task

## 🐛 Troubleshooting

### CORS Error
**Problem:** "Access to fetch has been blocked by CORS policy"
**Solution:** Add CorsConfig.java to your backend (see above)

### 401 Unauthorized
**Problem:** Token expired or invalid
**Solution:** Logout and login again

### Network Error
**Problem:** Backend not running
**Solution:** Start backend: `mvn spring-boot:run`

### Tasks Not Loading
**Problem:** Token missing
**Solution:** Login again to get new token

## 📱 Browser Compatibility

✅ Chrome (Recommended)
✅ Firefox
✅ Edge
✅ Safari

## 🎓 Learning Points

This frontend demonstrates:
- Fetch API for HTTP requests
- LocalStorage for token management
- DOM manipulation
- Event handling
- Form validation
- Async/await
- Error handling
- Responsive CSS
- Gradient backgrounds
- CSS animations

## 🚀 Next Steps

To enhance this frontend:
1. Add loading spinners
2. Add form validation feedback
3. Add pagination for tasks
4. Add search/filter functionality
5. Add task categories
6. Add due dates
7. Add priority levels

---

**Simple, Clean, and Beginner-Friendly!** 🎉
