# Frontend Status & Instructions

## ⚠️ Frontend Not Running

The frontend shell needs to be started manually.

## 🚀 Start Frontend

### Option 1: Use Startup Script
```bash
cd e:\RevHub-Microservices\frontend-services
START-FRONTEND.bat
```

### Option 2: Manual Start
```bash
cd e:\RevHub-Microservices\frontend-services\shell
npm start
```

## ⏱️ Wait Time
- First compilation: 1-2 minutes
- Watch for: **"Compiled successfully"**
- Then open: http://localhost:4200

## 🐛 If Errors Occur

### Missing Dependencies
```bash
cd shell
npm install --legacy-peer-deps
```

### Port Already in Use
```bash
netstat -ano | findstr :4200
taskkill /PID <PID> /F
```

### Module Federation Errors
```bash
npm install @angular-architects/module-federation@^18.0.0 --save-dev
```

## 📊 What's Ready

### ✅ Backend (All Running)
- API Gateway: http://localhost:8080
- User Service: http://localhost:8088 (with JWT)
- Post Service: http://localhost:8082
- Social Service: http://localhost:8083
- Chat Service: http://localhost:8084
- Notification Service: http://localhost:8085
- Feed Service: http://localhost:8086

### ✅ Frontend (Files Created)
- Shell (4200) - Ready to start
- Auth MFE (4201) - Ready to start
- Feed MFE (4202) - Ready to start
- Profile MFE (4203) - Ready to start
- Chat MFE (4204) - Ready to start
- Notifications MFE (4205) - Ready to start

## 🔧 Start All MFEs (After Shell Works)

```bash
cd e:\RevHub-Microservices\frontend-services
start-all.bat
```

## 📝 Test Backend First

While frontend compiles, test backend:

```bash
# Register
curl -X POST http://localhost:8088/api/users/register -H "Content-Type: application/json" -d "{\"username\":\"test\",\"email\":\"test@test.com\",\"password\":\"pass123\",\"fullName\":\"Test User\"}"

# Login (get JWT)
curl -X POST http://localhost:8088/api/users/login -H "Content-Type: application/json" -d "{\"username\":\"test\",\"password\":\"pass123\"}"
```

## 🎯 Next Steps

1. Run `START-FRONTEND.bat`
2. Wait for compilation
3. Open http://localhost:4200
4. Test login with backend credentials
