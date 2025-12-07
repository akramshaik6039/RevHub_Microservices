# Quick Start Guide

## ✅ Frontend Setup Complete!

All configuration files have been created for all micro-frontends.

## 🚀 Start Everything

### Option 1: Start Everything at Once
```bash
cd E:\RevHub-Microservices
START-ALL.bat
```

### Option 2: Start Backend and Frontend Separately

**Backend:**
```bash
cd E:\RevHub-Microservices
docker-compose up
```

**Frontend:**
```bash
cd E:\RevHub-Microservices\frontend-services
setup.bat          # First time only - installs dependencies
start-all.bat      # Starts all micro-frontends
```

## 📦 Install Dependencies (First Time Only)

```bash
cd E:\RevHub-Microservices\frontend-services
setup.bat
```

This will install dependencies for:
- Shell (4200)
- Auth MFE (4201)
- Feed MFE (4202)
- Profile MFE (4203)
- Chat MFE (4204)
- Notifications MFE (4205)

## 🌐 Access the Application

Once all services are running:

**Frontend:**
- Main App: http://localhost:4200

**Backend:**
- API Gateway: http://localhost:8080
- Consul UI: http://localhost:8500
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000

## 🧪 Test the Application

1. Open http://localhost:4200
2. Click "Sign Up" to register
3. Login with your credentials
4. Test features:
   - Create a post in Feed
   - View your Profile
   - Send messages in Chat
   - Check Notifications

## 🐛 Troubleshooting

**Port already in use:**
```bash
netstat -ano | findstr :4200
taskkill /PID <PID> /F
```

**Backend not responding:**
```bash
docker-compose ps
docker-compose logs api-gateway
```

**Frontend build errors:**
```bash
cd frontend-services\shell
npm install
npm start
```

## 📁 Project Structure

```
frontend-services/
├── shell/              ✅ Port 4200 - Main container
├── auth-mfe/          ✅ Port 4201 - Login/Register
├── feed-mfe/          ✅ Port 4202 - Posts feed
├── profile-mfe/       ✅ Port 4203 - User profiles
├── chat-mfe/          ✅ Port 4204 - Messaging
└── notifications-mfe/ ✅ Port 4205 - Notifications
```

All files are ready! 🎉
