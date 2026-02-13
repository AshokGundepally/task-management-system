# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Step 1: Database Setup (1 minute)
```sql
-- Open MySQL and run:
CREATE DATABASE task_management_db;
```

### Step 2: Configure Application (30 seconds)
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Step 3: Run Application (1 minute)
```bash
cd task-management-system
mvn spring-boot:run
```

Wait for: `Started TaskManagementApplication`

### Step 4: Test with Postman (2 minutes)

#### Test 1: Register User
```
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "username": "testuser",
  "email": "test@example.com",
  "password": "test123",
  "role": "USER"
}
```

#### Test 2: Login
```
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "email": "test@example.com",
  "password": "test123"
}
```

**Copy the token from response!**

#### Test 3: Access Protected API
```
GET http://localhost:8080/api/user/dashboard
Authorization: Bearer YOUR_TOKEN_HERE
```

---

## 📋 Import Postman Collection

1. Open Postman
2. Click **Import**
3. Select `Task-Management-API.postman_collection.json`
4. All APIs ready to test!

---

## ✅ Verification Checklist

- [ ] MySQL running on port 3306
- [ ] Database `task_management_db` created
- [ ] Application running on port 8080
- [ ] Registration successful
- [ ] Login returns JWT token
- [ ] Protected API accessible with token

---

## 🎯 Testing Flow

1. **Register** → Get success message
2. **Login** → Get JWT token
3. **Copy token** → Use in Authorization header
4. **Test User API** → Access granted
5. **Test Admin API** → Access denied (need ADMIN role)
6. **Register Admin** → Use role: "ADMIN"
7. **Login as Admin** → Get admin token
8. **Test Admin API** → Access granted

---

## 🔧 Troubleshooting

**Port 8080 already in use?**
```properties
# Change in application.properties
server.port=8081
```

**MySQL connection failed?**
- Check MySQL is running
- Verify username/password
- Ensure database exists

**Token not working?**
- Check "Bearer " prefix (with space)
- Token expires in 12 hours
- Login again for new token

---

## 📞 Need Help?

Check `README.md` for detailed documentation!
