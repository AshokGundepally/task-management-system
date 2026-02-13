# System Architecture - Task Management System

## 🏗️ High-Level Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENT LAYER                             │
│                    (Postman / Frontend App)                      │
└────────────────────────────┬────────────────────────────────────┘
                             │
                             │ HTTP Requests
                             │ (JSON)
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                      SPRING BOOT APPLICATION                     │
│                         (Port: 8080)                             │
│                                                                  │
│  ┌────────────────────────────────────────────────────────┐   │
│  │              SECURITY FILTER CHAIN                      │   │
│  │  ┌──────────────────────────────────────────────┐     │   │
│  │  │     JwtAuthenticationFilter                   │     │   │
│  │  │  - Extract JWT from Authorization header      │     │   │
│  │  │  - Validate token                             │     │   │
│  │  │  - Check blacklist                            │     │   │
│  │  │  - Set authentication context                 │     │   │
│  │  └──────────────────────────────────────────────┘     │   │
│  └────────────────────────────────────────────────────────┘   │
│                             │                                    │
│                             ▼                                    │
│  ┌────────────────────────────────────────────────────────┐   │
│  │                 CONTROLLER LAYER                        │   │
│  │  ┌──────────────┐  ┌──────────────┐  ┌─────────────┐ │   │
│  │  │    Auth      │  │     User     │  │    Admin    │ │   │
│  │  │  Controller  │  │  Controller  │  │ Controller  │ │   │
│  │  │              │  │              │  │             │ │   │
│  │  │ /api/auth/** │  │ /api/user/** │  │/api/admin/**│ │   │
│  │  └──────────────┘  └──────────────┘  └─────────────┘ │   │
│  └────────────────────────────────────────────────────────┘   │
│                             │                                    │
│                             ▼                                    │
│  ┌────────────────────────────────────────────────────────┐   │
│  │                   SERVICE LAYER                         │   │
│  │  ┌──────────────────┐      ┌──────────────────┐       │   │
│  │  │   AuthService    │      │   UserService    │       │   │
│  │  │                  │      │                  │       │   │
│  │  │ - register()     │      │ - findByEmail()  │       │   │
│  │  │ - login()        │      │ - save()         │       │   │
│  │  │ - forgotPassword│      │ - existsByEmail()│       │   │
│  │  │ - resetPassword()│      │ - findByToken()  │       │   │
│  │  └──────────────────┘      └──────────────────┘       │   │
│  └────────────────────────────────────────────────────────┘   │
│                             │                                    │
│                             ▼                                    │
│  ┌────────────────────────────────────────────────────────┐   │
│  │                 REPOSITORY LAYER                        │   │
│  │  ┌──────────────────────────────────────────────┐     │   │
│  │  │         UserRepository (JPA)                  │     │   │
│  │  │  - findByEmail()                              │     │   │
│  │  │  - findByResetToken()                         │     │   │
│  │  │  - existsByEmail()                            │     │   │
│  │  │  - save()                                     │     │   │
│  │  └──────────────────────────────────────────────┘     │   │
│  └────────────────────────────────────────────────────────┘   │
│                             │                                    │
└─────────────────────────────┼────────────────────────────────────┘
                              │
                              │ JDBC
                              ▼
                    ┌──────────────────┐
                    │   MySQL Database │
                    │                  │
                    │  task_management │
                    │       _db        │
                    │                  │
                    │  ┌────────────┐ │
                    │  │   users    │ │
                    │  │   table    │ │
                    │  └────────────┘ │
                    └──────────────────┘
```

---

## 🔄 Request Flow Diagrams

### 1. User Registration Flow

```
Client                Controller           Service              Repository         Database
  │                       │                   │                     │                 │
  │  POST /register       │                   │                     │                 │
  ├──────────────────────>│                   │                     │                 │
  │                       │                   │                     │                 │
  │                       │  register()       │                     │                 │
  │                       ├──────────────────>│                     │                 │
  │                       │                   │                     │                 │
  │                       │                   │  existsByEmail()    │                 │
  │                       │                   ├────────────────────>│                 │
  │                       │                   │                     │  SELECT query   │
  │                       │                   │                     ├────────────────>│
  │                       │                   │                     │<────────────────┤
  │                       │                   │<────────────────────┤                 │
  │                       │                   │                     │                 │
  │                       │                   │  Encrypt password   │                 │
  │                       │                   │  (BCrypt)           │                 │
  │                       │                   │                     │                 │
  │                       │                   │  save(user)         │                 │
  │                       │                   ├────────────────────>│                 │
  │                       │                   │                     │  INSERT query   │
  │                       │                   │                     ├────────────────>│
  │                       │                   │                     │<────────────────┤
  │                       │                   │<────────────────────┤                 │
  │                       │<──────────────────┤                     │                 │
  │<──────────────────────┤                   │                     │                 │
  │  Success Response     │                   │                     │                 │
```

---

### 2. User Login Flow

```
Client                Controller           Service              JwtUtil           Database
  │                       │                   │                     │                 │
  │  POST /login          │                   │                     │                 │
  ├──────────────────────>│                   │                     │                 │
  │                       │                   │                     │                 │
  │                       │  login()          │                     │                 │
  │                       ├──────────────────>│                     │                 │
  │                       │                   │                     │                 │
  │                       │                   │  findByEmail()      │                 │
  │                       │                   ├─────────────────────┼────────────────>│
  │                       │                   │<────────────────────┼─────────────────┤
  │                       │                   │                     │                 │
  │                       │                   │  Validate password  │                 │
  │                       │                   │  (BCrypt.matches)   │                 │
  │                       │                   │                     │                 │
  │                       │                   │  generateToken()    │                 │
  │                       │                   ├────────────────────>│                 │
  │                       │                   │                     │                 │
  │                       │                   │  JWT Token          │                 │
  │                       │                   │<────────────────────┤                 │
  │                       │<──────────────────┤                     │                 │
  │<──────────────────────┤                   │                     │                 │
  │  Token + User Info    │                   │                     │                 │
```

---

### 3. Protected API Access Flow

```
Client              Filter                JwtUtil           Controller         Service
  │                   │                      │                  │                │
  │  GET /user/       │                      │                  │                │
  │  dashboard        │                      │                  │                │
  │  + JWT Token      │                      │                  │                │
  ├──────────────────>│                      │                  │                │
  │                   │                      │                  │                │
  │                   │  Extract token       │                  │                │
  │                   │  from header         │                  │                │
  │                   │                      │                  │                │
  │                   │  Check blacklist     │                  │                │
  │                   │                      │                  │                │
  │                   │  validateToken()     │                  │                │
  │                   ├─────────────────────>│                  │                │
  │                   │                      │                  │                │
  │                   │  extractUsername()   │                  │                │
  │                   ├─────────────────────>│                  │                │
  │                   │<─────────────────────┤                  │                │
  │                   │                      │                  │                │
  │                   │  extractRole()       │                  │                │
  │                   ├─────────────────────>│                  │                │
  │                   │<─────────────────────┤                  │                │
  │                   │                      │                  │                │
  │                   │  Set Authentication  │                  │                │
  │                   │  Context             │                  │                │
  │                   │                      │                  │                │
  │                   ├──────────────────────┼─────────────────>│                │
  │                   │                      │                  │                │
  │                   │                      │                  │  Process       │
  │                   │                      │                  ├───────────────>│
  │                   │                      │                  │<───────────────┤
  │<──────────────────┼──────────────────────┼──────────────────┤                │
  │  Response         │                      │                  │                │
```

---

### 4. Forgot Password Flow

```
Client              Controller           Service              Database
  │                     │                   │                     │
  │  POST /forgot-      │                   │                     │
  │  password           │                   │                     │
  ├────────────────────>│                   │                     │
  │                     │                   │                     │
  │                     │  forgotPassword() │                     │
  │                     ├──────────────────>│                     │
  │                     │                   │                     │
  │                     │                   │  findByEmail()      │
  │                     │                   ├────────────────────>│
  │                     │                   │<────────────────────┤
  │                     │                   │                     │
  │                     │                   │  Generate UUID      │
  │                     │                   │  token              │
  │                     │                   │                     │
  │                     │                   │  Set expiry         │
  │                     │                   │  (15 minutes)       │
  │                     │                   │                     │
  │                     │                   │  save(user)         │
  │                     │                   ├────────────────────>│
  │                     │                   │<────────────────────┤
  │                     │<──────────────────┤                     │
  │<────────────────────┤                   │                     │
  │  Reset Link         │                   │                     │
```

---

### 5. Logout Flow

```
Client              Controller         TokenBlacklist         Filter
  │                     │                    │                   │
  │  POST /logout       │                    │                   │
  │  + JWT Token        │                    │                   │
  ├────────────────────>│                    │                   │
  │                     │                    │                   │
  │                     │  Extract token     │                   │
  │                     │                    │                   │
  │                     │  blacklistToken()  │                   │
  │                     ├───────────────────>│                   │
  │                     │                    │                   │
  │                     │                    │  Add to Set       │
  │                     │                    │                   │
  │                     │<───────────────────┤                   │
  │<────────────────────┤                    │                   │
  │  Success            │                    │                   │
  │                     │                    │                   │
  │  Next Request       │                    │                   │
  │  with same token    │                    │                   │
  ├─────────────────────┼────────────────────┼──────────────────>│
  │                     │                    │                   │
  │                     │                    │  isBlacklisted()  │
  │                     │                    │<──────────────────┤
  │                     │                    │  true             │
  │                     │                    ├──────────────────>│
  │<────────────────────┼────────────────────┼───────────────────┤
  │  401 Unauthorized   │                    │                   │
```

---

## 🔐 Security Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    SECURITY LAYERS                           │
│                                                              │
│  Layer 1: Spring Security Filter Chain                      │
│  ┌────────────────────────────────────────────────────┐    │
│  │  - CSRF Protection (Disabled for stateless API)    │    │
│  │  - Session Management (Stateless)                  │    │
│  │  - Authorization Rules                             │    │
│  └────────────────────────────────────────────────────┘    │
│                          │                                   │
│                          ▼                                   │
│  Layer 2: JWT Authentication Filter                         │
│  ┌────────────────────────────────────────────────────┐    │
│  │  - Token Extraction                                │    │
│  │  - Token Validation                                │    │
│  │  - Blacklist Check                                 │    │
│  │  - Authentication Context Setup                    │    │
│  └────────────────────────────────────────────────────┘    │
│                          │                                   │
│                          ▼                                   │
│  Layer 3: Role-Based Access Control                         │
│  ┌────────────────────────────────────────────────────┐    │
│  │  - ROLE_USER: /api/user/**                         │    │
│  │  - ROLE_ADMIN: /api/admin/**, /api/user/**        │    │
│  └────────────────────────────────────────────────────┘    │
│                          │                                   │
│                          ▼                                   │
│  Layer 4: Password Encryption                               │
│  ┌────────────────────────────────────────────────────┐    │
│  │  - BCrypt with Salt                                │    │
│  │  - Secure Password Comparison                      │    │
│  └────────────────────────────────────────────────────┘    │
│                          │                                   │
│                          ▼                                   │
│  Layer 5: Token Security                                    │
│  ┌────────────────────────────────────────────────────┐    │
│  │  - HMAC SHA-256 Signature                          │    │
│  │  - 12-hour Expiration                              │    │
│  │  - Blacklist on Logout                             │    │
│  └────────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────────┘
```

---

## 📦 Component Interaction Diagram

```
┌──────────────────┐
│   Controllers    │
│  - AuthController│──┐
│  - UserController│  │
│  - AdminController  │
└──────────────────┘  │
                      │
                      ▼
┌──────────────────┐  ┌──────────────────┐
│    Services      │  │   Security       │
│  - AuthService   │◄─┤  - JwtUtil       │
│  - UserService   │  │  - JwtFilter     │
└──────────────────┘  │  - SecurityConfig│
         │            └──────────────────┘
         │
         ▼
┌──────────────────┐  ┌──────────────────┐
│   Repositories   │  │   Config         │
│  - UserRepository│  │  - TokenBlacklist│
└──────────────────┘  └──────────────────┘
         │
         ▼
┌──────────────────┐
│    Entities      │
│  - User          │
└──────────────────┘
         │
         ▼
┌──────────────────┐
│    Database      │
│  - MySQL         │
└──────────────────┘
```

---

## 🎯 JWT Token Structure

```
┌─────────────────────────────────────────────────────────┐
│                     JWT TOKEN                            │
│                                                          │
│  ┌────────────────────────────────────────────────┐    │
│  │              HEADER                             │    │
│  │  {                                              │    │
│  │    "alg": "HS256",                              │    │
│  │    "typ": "JWT"                                 │    │
│  │  }                                              │    │
│  └────────────────────────────────────────────────┘    │
│                        │                                 │
│                        ▼                                 │
│  ┌────────────────────────────────────────────────┐    │
│  │              PAYLOAD                            │    │
│  │  {                                              │    │
│  │    "sub": "user@example.com",                   │    │
│  │    "role": "USER",                              │    │
│  │    "iat": 1700000000,                           │    │
│  │    "exp": 1700043200                            │    │
│  │  }                                              │    │
│  └────────────────────────────────────────────────┘    │
│                        │                                 │
│                        ▼                                 │
│  ┌────────────────────────────────────────────────┐    │
│  │            SIGNATURE                            │    │
│  │  HMACSHA256(                                    │    │
│  │    base64UrlEncode(header) + "." +              │    │
│  │    base64UrlEncode(payload),                    │    │
│  │    secret                                       │    │
│  │  )                                              │    │
│  └────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────┘
```

---

## 📊 Database Schema Diagram

```
┌─────────────────────────────────────────────────┐
│                  users                           │
├─────────────────────────────────────────────────┤
│  id                  BIGINT (PK, AUTO_INCREMENT) │
│  username            VARCHAR(255) NOT NULL       │
│  email               VARCHAR(255) NOT NULL UNIQUE│
│  password            VARCHAR(255) NOT NULL       │
│  role                VARCHAR(50) NOT NULL        │
│  reset_token         VARCHAR(255) NULL           │
│  reset_token_expiry  DATETIME NULL               │
├─────────────────────────────────────────────────┤
│  Indexes:                                        │
│  - PRIMARY KEY (id)                              │
│  - UNIQUE INDEX (email)                          │
│  - INDEX (reset_token)                           │
└─────────────────────────────────────────────────┘
```

---

## 🔄 State Diagram - User Authentication

```
                    ┌─────────────┐
                    │   Start     │
                    └──────┬──────┘
                           │
                           ▼
                    ┌─────────────┐
                    │  Register   │
                    └──────┬──────┘
                           │
                           ▼
                    ┌─────────────┐
                    │ Registered  │
                    └──────┬──────┘
                           │
                           ▼
                    ┌─────────────┐
                    │   Login     │
                    └──────┬──────┘
                           │
                           ▼
                    ┌─────────────┐
                    │Authenticated│◄──────┐
                    └──────┬──────┘       │
                           │              │
                    ┌──────┴──────┐       │
                    │             │       │
                    ▼             ▼       │
            ┌──────────┐   ┌──────────┐  │
            │  Access  │   │  Logout  │  │
            │Protected │   └────┬─────┘  │
            │   APIs   │        │        │
            └──────────┘        ▼        │
                         ┌──────────┐    │
                         │Logged Out│    │
                         └────┬─────┘    │
                              │          │
                              ▼          │
                         ┌──────────┐    │
                         │  Login   │────┘
                         │  Again   │
                         └──────────┘
```

---

**Architecture designed for scalability, security, and maintainability.**
