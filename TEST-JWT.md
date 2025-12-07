# JWT Authentication Testing Guide

## ✅ JWT Authentication Added!

### What's Implemented:
- JWT token generation
- Password hashing with BCrypt
- Login endpoint
- Security configuration
- Token validation

### 🔧 Rebuild & Restart

```bash
cd e:\RevHub-Microservices
RESTART-USER-SERVICE.bat
```

## 🧪 Test Authentication

### 1. Register a User
```bash
curl -X POST http://localhost:8088/api/users/register \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"john\",\"email\":\"john@example.com\",\"password\":\"password123\",\"fullName\":\"John Doe\"}"
```

### 2. Login
```bash
curl -X POST http://localhost:8088/api/users/login \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"john\",\"password\":\"password123\"}"
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "username": "john",
    "email": "john@example.com"
  }
}
```

### 3. Use Token in Requests
```bash
curl -X GET http://localhost:8088/api/users/1 \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

## 🔐 Security Features

- **Password Hashing**: BCrypt with salt
- **Token Expiration**: 24 hours (86400000 ms)
- **Stateless**: No server-side sessions
- **Protected Endpoints**: All except /register, /login, /actuator

## 📝 JWT Token Contains:
- Username
- User ID
- Issued At
- Expiration Time

## 🔄 Next Steps:

1. Run `RESTART-USER-SERVICE.bat`
2. Test registration and login
3. Add JWT filter to API Gateway
4. Update frontend to store and use tokens

## 🌐 Frontend Integration

Update auth service to store token:
```typescript
login(username: string, password: string) {
  return this.http.post('/api/users/login', {username, password})
    .pipe(tap((response: any) => {
      localStorage.setItem('token', response.token);
      localStorage.setItem('user', JSON.stringify(response.user));
    }));
}
```

Token is automatically added by the interceptor!
