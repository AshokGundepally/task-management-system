# Testing Guide - Task Management System

## 🧪 Complete Testing Scenarios

---

## Test Case 1: User Registration (Success)

**Endpoint:** POST `/api/auth/register`

**Request:**
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "USER"
}
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "User registered successfully"
}
```

**Verification:**
- Check database: User should exist with encrypted password
- Password should NOT be plain text

---

## Test Case 2: User Registration (Duplicate Email)

**Endpoint:** POST `/api/auth/register`

**Request:**
```json
{
  "username": "jane_doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "USER"
}
```

**Expected Response:** `409 CONFLICT`
```json
{
  "success": false,
  "message": "Email already exists"
}
```

---

## Test Case 3: User Registration (Validation Error)

**Endpoint:** POST `/api/auth/register`

**Request:**
```json
{
  "username": "ab",
  "email": "invalid-email",
  "password": "123",
  "role": "USER"
}
```

**Expected Response:** `400 BAD REQUEST`
```json
{
  "username": "Username must be between 3 and 50 characters",
  "email": "Email should be valid",
  "password": "Password must be at least 6 characters"
}
```

---

## Test Case 4: Admin Registration

**Endpoint:** POST `/api/auth/register`

**Request:**
```json
{
  "username": "admin_user",
  "email": "admin@example.com",
  "password": "admin123",
  "role": "ADMIN"
}
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "User registered successfully"
}
```

---

## Test Case 5: User Login (Success)

**Endpoint:** POST `/api/auth/login`

**Request:**
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```

**Expected Response:** `200 OK`
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJyb2xlIjoiVVNFUiIsInN1YiI6ImpvaG5AZXhhbXBsZS5jb20iLCJpYXQiOjE3MDAwMDAwMDAsImV4cCI6MTcwMDA0MzIwMH0.xyz...",
  "email": "john@example.com",
  "role": "USER",
  "message": "Login successful"
}
```

**Action:** Copy the token for next tests!

---

## Test Case 6: User Login (Invalid Credentials)

**Endpoint:** POST `/api/auth/login`

**Request:**
```json
{
  "email": "john@example.com",
  "password": "wrongpassword"
}
```

**Expected Response:** `401 UNAUTHORIZED`
```json
{
  "success": false,
  "message": "Invalid email or password"
}
```

---

## Test Case 7: User Login (User Not Found)

**Endpoint:** POST `/api/auth/login`

**Request:**
```json
{
  "email": "notexist@example.com",
  "password": "password123"
}
```

**Expected Response:** `404 NOT FOUND`
```json
{
  "success": false,
  "message": "User not found with email: notexist@example.com"
}
```

---

## Test Case 8: Access User Dashboard (With Valid Token)

**Endpoint:** GET `/api/user/dashboard`

**Headers:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "Welcome to User Dashboard, john@example.com"
}
```

---

## Test Case 9: Access User Dashboard (Without Token)

**Endpoint:** GET `/api/user/dashboard`

**Headers:** None

**Expected Response:** `403 FORBIDDEN`

---

## Test Case 10: Access User Dashboard (Invalid Token)

**Endpoint:** GET `/api/user/dashboard`

**Headers:**
```
Authorization: Bearer invalid_token_here
```

**Expected Response:** `401 UNAUTHORIZED`
```
Invalid or expired token
```

---

## Test Case 11: Access Admin Dashboard (USER Role)

**Endpoint:** GET `/api/admin/dashboard`

**Headers:**
```
Authorization: Bearer <USER_TOKEN>
```

**Expected Response:** `403 FORBIDDEN`

---

## Test Case 12: Access Admin Dashboard (ADMIN Role)

**Endpoint:** GET `/api/admin/dashboard`

**Headers:**
```
Authorization: Bearer <ADMIN_TOKEN>
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "Welcome to Admin Dashboard, admin@example.com"
}
```

---

## Test Case 13: Forgot Password (Success)

**Endpoint:** POST `/api/auth/forgot-password`

**Request:**
```json
{
  "email": "john@example.com"
}
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "Password reset link: http://localhost:8080/api/auth/reset-password?token=abc123-def456-ghi789"
}
```

**Action:** Copy the reset token from the link!

---

## Test Case 14: Forgot Password (User Not Found)

**Endpoint:** POST `/api/auth/forgot-password`

**Request:**
```json
{
  "email": "notexist@example.com"
}
```

**Expected Response:** `404 NOT FOUND`
```json
{
  "success": false,
  "message": "User not found with email: notexist@example.com"
}
```

---

## Test Case 15: Reset Password (Success)

**Endpoint:** POST `/api/auth/reset-password`

**Request:**
```json
{
  "resetToken": "abc123-def456-ghi789",
  "newPassword": "newpassword123"
}
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "Password reset successfully"
}
```

**Verification:** Login with new password should work

---

## Test Case 16: Reset Password (Invalid Token)

**Endpoint:** POST `/api/auth/reset-password`

**Request:**
```json
{
  "resetToken": "invalid-token",
  "newPassword": "newpassword123"
}
```

**Expected Response:** `401 UNAUTHORIZED`
```json
{
  "success": false,
  "message": "Invalid reset token"
}
```

---

## Test Case 17: Reset Password (Expired Token)

**Endpoint:** POST `/api/auth/reset-password`

**Request:**
```json
{
  "resetToken": "expired-token",
  "newPassword": "newpassword123"
}
```

**Expected Response:** `401 UNAUTHORIZED`
```json
{
  "success": false,
  "message": "Reset token has expired"
}
```

**Note:** Token expires in 15 minutes

---

## Test Case 18: Logout (Success)

**Endpoint:** POST `/api/auth/logout`

**Headers:**
```
Authorization: Bearer <YOUR_TOKEN>
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "Logged out successfully"
}
```

---

## Test Case 19: Access API After Logout

**Endpoint:** GET `/api/user/dashboard`

**Headers:**
```
Authorization: Bearer <LOGGED_OUT_TOKEN>
```

**Expected Response:** `401 UNAUTHORIZED`
```
Token has been invalidated
```

---

## Test Case 20: User Profile Access

**Endpoint:** GET `/api/user/profile`

**Headers:**
```
Authorization: Bearer <USER_TOKEN>
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "User Profile: john@example.com"
}
```

---

## Test Case 21: Get All Users (Admin Only)

**Endpoint:** GET `/api/admin/users`

**Headers:**
```
Authorization: Bearer <ADMIN_TOKEN>
```

**Expected Response:** `200 OK`
```json
{
  "success": true,
  "message": "List of all users (Admin only)"
}
```

---

## 🔄 Complete Testing Flow

### Flow 1: User Registration → Login → Access Protected API
1. Register user → Success
2. Login → Get token
3. Access /api/user/dashboard → Success
4. Access /api/admin/dashboard → Forbidden

### Flow 2: Admin Registration → Login → Access All APIs
1. Register admin → Success
2. Login → Get admin token
3. Access /api/admin/dashboard → Success
4. Access /api/user/dashboard → Success

### Flow 3: Password Reset Flow
1. Login → Get token
2. Forgot password → Get reset token
3. Reset password → Success
4. Login with old password → Fail
5. Login with new password → Success

### Flow 4: Logout Flow
1. Login → Get token
2. Access protected API → Success
3. Logout → Success
4. Access protected API with same token → Fail

---

## 📊 Test Results Template

| Test Case | Endpoint | Expected | Actual | Status |
|-----------|----------|----------|--------|--------|
| TC-01 | POST /api/auth/register | 200 OK | | ✅/❌ |
| TC-02 | POST /api/auth/register | 409 CONFLICT | | ✅/❌ |
| TC-03 | POST /api/auth/register | 400 BAD REQUEST | | ✅/❌ |
| TC-04 | POST /api/auth/register | 200 OK | | ✅/❌ |
| TC-05 | POST /api/auth/login | 200 OK | | ✅/❌ |
| TC-06 | POST /api/auth/login | 401 UNAUTHORIZED | | ✅/❌ |
| TC-07 | POST /api/auth/login | 404 NOT FOUND | | ✅/❌ |
| TC-08 | GET /api/user/dashboard | 200 OK | | ✅/❌ |
| TC-09 | GET /api/user/dashboard | 403 FORBIDDEN | | ✅/❌ |
| TC-10 | GET /api/user/dashboard | 401 UNAUTHORIZED | | ✅/❌ |
| TC-11 | GET /api/admin/dashboard | 403 FORBIDDEN | | ✅/❌ |
| TC-12 | GET /api/admin/dashboard | 200 OK | | ✅/❌ |
| TC-13 | POST /api/auth/forgot-password | 200 OK | | ✅/❌ |
| TC-14 | POST /api/auth/forgot-password | 404 NOT FOUND | | ✅/❌ |
| TC-15 | POST /api/auth/reset-password | 200 OK | | ✅/❌ |
| TC-16 | POST /api/auth/reset-password | 401 UNAUTHORIZED | | ✅/❌ |
| TC-17 | POST /api/auth/reset-password | 401 UNAUTHORIZED | | ✅/❌ |
| TC-18 | POST /api/auth/logout | 200 OK | | ✅/❌ |
| TC-19 | GET /api/user/dashboard | 401 UNAUTHORIZED | | ✅/❌ |
| TC-20 | GET /api/user/profile | 200 OK | | ✅/❌ |
| TC-21 | GET /api/admin/users | 200 OK | | ✅/❌ |

---

## 🎯 Testing Checklist

### Functional Testing
- [ ] User can register successfully
- [ ] Duplicate email is rejected
- [ ] Validation errors are shown
- [ ] User can login successfully
- [ ] Invalid credentials are rejected
- [ ] JWT token is generated
- [ ] Token contains correct claims
- [ ] Protected APIs require token
- [ ] Invalid token is rejected
- [ ] Role-based access works
- [ ] Password reset flow works
- [ ] Reset token expires
- [ ] Logout invalidates token

### Security Testing
- [ ] Passwords are encrypted in database
- [ ] JWT token is signed
- [ ] Token expiration works
- [ ] Blacklisted tokens are rejected
- [ ] ADMIN endpoints reject USER role
- [ ] CSRF is disabled
- [ ] Sessions are stateless

### Error Handling
- [ ] 400 for validation errors
- [ ] 401 for authentication errors
- [ ] 403 for authorization errors
- [ ] 404 for not found errors
- [ ] 409 for conflict errors
- [ ] 500 for server errors

---

## 🐛 Common Issues During Testing

### Issue 1: 403 Forbidden on Public Endpoints
**Cause:** Security configuration issue
**Solution:** Check SecurityConfig - /api/auth/** should be permitAll()

### Issue 2: Token Not Working
**Cause:** Missing "Bearer " prefix
**Solution:** Authorization header must be: `Bearer <token>`

### Issue 3: Token Expired
**Cause:** Token older than 12 hours
**Solution:** Login again to get new token

### Issue 4: Database Connection Error
**Cause:** MySQL not running or wrong credentials
**Solution:** Check MySQL service and application.properties

### Issue 5: Validation Not Working
**Cause:** Missing @Valid annotation
**Solution:** Ensure @Valid is present in controller methods

---

## 📝 Testing Notes

1. **Token Format:** Always use `Bearer <token>` in Authorization header
2. **Token Expiry:** Tokens expire in 12 hours
3. **Reset Token Expiry:** Reset tokens expire in 15 minutes
4. **Role Testing:** Test both USER and ADMIN roles separately
5. **Logout Testing:** Token becomes invalid after logout
6. **Database:** Check database after each operation for verification

---

## ✅ Final Verification

After completing all tests:
1. All 21 test cases should pass
2. Database should have users with encrypted passwords
3. JWT tokens should be generated correctly
4. Role-based access should work
5. Error handling should be consistent
6. Logout should invalidate tokens

---

**Happy Testing! 🚀**
