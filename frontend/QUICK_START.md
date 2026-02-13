# 🚀 Quick Start Guide - Complete Application

## Step 1: Start Backend (5 minutes)

### 1.1 Start MySQL
```bash
# Make sure MySQL is running on port 3306
```

### 1.2 Create Database
```sql
CREATE DATABASE task_management_db;
```

### 1.3 Run Spring Boot Application
```bash
cd task-management-system
mvn spring-boot:run
```

**Wait for:** `Started TaskManagementApplication`

Backend running on: **http://localhost:8080**

---

## Step 2: Start Frontend (1 minute)

### Option A: Direct File Opening
1. Navigate to `frontend` folder
2. Double-click `login.html`

### Option B: Using Live Server (Recommended)
1. Open VS Code
2. Install "Live Server" extension
3. Right-click `login.html`
4. Select "Open with Live Server"

### Option C: Python HTTP Server
```bash
cd frontend
python -m http.server 8000
```
Open: http://localhost:8000/login.html

---

## Step 3: Test the Application (3 minutes)

### 3.1 Register New User
1. Open `register.html`
2. Fill in:
   - Username: `testuser`
   - Email: `test@example.com`
   - Password: `test123`
3. Click "Register"
4. You'll be redirected to login page

### 3.2 Login
1. Enter:
   - Email: `test@example.com`
   - Password: `test123`
2. Click "Login"
3. You'll be redirected to dashboard

### 3.3 Create Task
1. On dashboard, fill in:
   - Title: `Complete project`
   - Description: `Finish the task management system`
   - Status: `IN_PROGRESS`
2. Click "Create Task"
3. Task appears below

### 3.4 Update Task
1. Click "Update" button on any task
2. Enter new values in prompts
3. Task updates automatically

### 3.5 Delete Task
1. Click "Delete" button on any task
2. Confirm deletion
3. Task removed

### 3.6 Logout
1. Click "Logout" button
2. Redirected to login page
3. Token removed from localStorage

---

## ✅ Verification Checklist

- [ ] Backend running on port 8080
- [ ] Frontend opened in browser
- [ ] Registration successful
- [ ] Login successful
- [ ] Dashboard loads with welcome message
- [ ] Can create tasks
- [ ] Can view tasks
- [ ] Can update tasks
- [ ] Can delete tasks
- [ ] Logout works

---

## 🎯 Complete Application Flow

```
1. User opens login.html
2. Clicks "Register here"
3. Fills registration form
4. Backend creates user with encrypted password
5. Redirects to login
6. User enters credentials
7. Backend validates and returns JWT token
8. Token saved in localStorage
9. Redirects to dashboard
10. Dashboard loads user's tasks
11. User creates/updates/deletes tasks
12. All operations use JWT token
13. User clicks logout
14. Token removed, redirects to login
```

---

## 🔧 Troubleshooting

### Backend Issues

**Port 8080 already in use?**
```properties
# Change in application.properties
server.port=8081
```
Then update `API_URL` in `js/app.js`

**Database connection error?**
- Check MySQL is running
- Verify credentials in `application.properties`

### Frontend Issues

**CORS Error?**
- Make sure `CorsConfig.java` is in your backend
- Restart backend after adding CORS config

**Token not working?**
- Clear localStorage: `localStorage.clear()`
- Login again

**Tasks not loading?**
- Check browser console for errors
- Verify backend is running
- Check token exists: `localStorage.getItem('token')`

---

## 📊 Project Status

✅ Backend: Complete with JWT authentication
✅ Frontend: Complete with all features
✅ CORS: Configured
✅ Database: MySQL integration
✅ Security: JWT token management
✅ Task Management: Full CRUD operations

---

## 🎉 You're All Set!

Your complete Task Management System is ready:
- ✅ User Registration & Login
- ✅ JWT Authentication
- ✅ Role-Based Authorization
- ✅ Task CRUD Operations
- ✅ Modern UI with Animations
- ✅ Responsive Design

**Enjoy your application!** 🚀

---

## 📝 Next Steps

Want to enhance? Try adding:
1. Password reset functionality
2. Task categories
3. Due dates
4. Priority levels
5. Task search/filter
6. User profile page
7. Admin dashboard
8. Email notifications

---

**Happy Coding!** 💻
