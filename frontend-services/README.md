# RevHub Frontend Micro-services

Angular 18 micro-frontend architecture using Module Federation.

## 🏗️ Architecture

### Shell Application (Port 4200)
- Main application container
- Shared navigation and authentication
- Routes to all micro-frontends

### Micro-frontends
- **Auth MFE** (4201) - Login, Register
- **Feed MFE** (4202) - Posts feed, Create post, Post cards
- **Profile MFE** (4203) - User profiles, Follow/Unfollow
- **Chat MFE** (4204) - Real-time messaging
- **Notifications MFE** (4205) - Notification center

## 🚀 Quick Start

### 1. Install Dependencies
```bash
cd e:\RevHub-Microservices\frontend-services
npm install
npm run install:all
```

### 2. Start All Services
```bash
# Start all micro-frontends simultaneously
npm run start:all
```

### 3. Start Individual Services
```bash
npm run start:shell          # Port 4200
npm run start:auth           # Port 4201
npm run start:feed           # Port 4202
npm run start:profile        # Port 4203
npm run start:chat           # Port 4204
npm run start:notifications  # Port 4205
```

## 📦 Build All
```bash
npm run build:all
```

## 🔧 Technology Stack
- Angular 18 (Standalone Components)
- Module Federation (Webpack 5)
- Bootstrap 5.3
- RxJS 7.8
- TypeScript 5.4

## 🌐 API Integration
All services connect to API Gateway at `http://localhost:8080`

### Backend Services Required:
- User Service (8081)
- Post Service (8082)
- Social Service (8083)
- Chat Service (8084)
- Notification Service (8085)
- Feed Service (8086)

## 📁 Project Structure
```
frontend-services/
├── shell/                    # Main shell application
│   ├── src/app/
│   │   ├── components/
│   │   │   └── navbar/
│   │   ├── services/
│   │   │   └── auth.service.ts
│   │   ├── interceptors/
│   │   │   └── auth.interceptor.ts
│   │   └── app.routes.ts
│   └── webpack.config.js
├── auth-mfe/                 # Authentication micro-frontend
│   ├── src/app/components/
│   │   ├── login/
│   │   └── register/
│   └── webpack.config.js
├── feed-mfe/                 # Feed micro-frontend
│   ├── src/app/components/
│   │   ├── feed/
│   │   ├── create-post/
│   │   └── post-card/
│   └── webpack.config.js
├── profile-mfe/              # Profile micro-frontend
│   ├── src/app/components/
│   │   └── profile/
│   └── webpack.config.js
├── chat-mfe/                 # Chat micro-frontend
│   ├── src/app/components/
│   │   └── chat/
│   └── webpack.config.js
└── notifications-mfe/        # Notifications micro-frontend
    ├── src/app/components/
    │   └── notifications/
    └── webpack.config.js
```

## 🔑 Key Features

### Module Federation
- Dynamic remote loading
- Shared dependencies (Angular core, common, router)
- Independent deployment capability

### Shared Services
- Authentication service (shell)
- HTTP interceptor for JWT tokens
- Cross-micro-frontend communication

### Styling
- Bootstrap 5 integration
- Shared CSS variables
- Consistent theming

## 🧪 Development Notes

### Adding New Micro-frontend
1. Create new directory in `frontend-services/`
2. Add `package.json` with dependencies
3. Create `webpack.config.js` with Module Federation config
4. Expose routes via `exposes` in webpack config
5. Add remote entry in shell's `webpack.config.js`
6. Add route in shell's `app.routes.ts`

### Authentication Flow
1. User logs in via Auth MFE
2. Token stored in localStorage
3. Auth interceptor adds token to all requests
4. Auth service manages authentication state

### Communication Between MFEs
- Shared services via shell
- LocalStorage for user data
- Event-driven communication (future enhancement)

## 🐛 Troubleshooting

### Port Already in Use
```bash
# Kill process on specific port (Windows)
netstat -ano | findstr :4200
taskkill /PID <PID> /F
```

### Module Federation Errors
- Ensure all MFEs are running
- Check webpack.config.js remote entries
- Verify exposed modules match imports

### CORS Issues
- Backend API Gateway must allow `http://localhost:4200`
- Check CORS configuration in Spring Boot services

## 📈 Next Steps
1. Add WebSocket support for real-time features
2. Implement state management (NgRx/Signals)
3. Add E2E tests with Cypress
4. Implement lazy loading optimization
5. Add service worker for PWA capabilities
