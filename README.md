# RevHub Microservices Architecture

This is the microservices version of the RevHub social media platform, decomposed from the original monolithic application.

## 🏗️ Architecture Overview

### ✅ Implemented Backend Services (Spring Boot 3.5.8 + Java 17)
- **API Gateway** (8080) - Request routing, load balancing, and service discovery
- **User Service** (8081) - User management, authentication, and profiles
- **Post Service** (8082) - Posts and comments management
- **Social Service** (8083) - Likes, follows, and social interactions
- **Chat Service** (8084) - Real-time messaging with MongoDB

### 🔄 Remaining Services to Implement
- **Notification Service** (8085) - Push and email notifications
- **Feed Service** (8086) - Personalized user feeds
- **Search Service** (8087) - Search functionality
- **Saga Orchestrator** (8088) - Distributed transaction management

### 🏗️ Frontend Services (Angular 18 Standalone) - To Be Implemented
- **Shell App** (4200) - Main application shell with Module Federation
- **Auth Micro-frontend** (4201) - Authentication flows
- **Feed Micro-frontend** (4202) - Home feed and posts
- **Profile Micro-frontend** (4203) - User profiles
- **Chat Micro-frontend** (4204) - Messaging interface
- **Notifications Micro-frontend** (4205) - Notification center

### 🛠️ Infrastructure
- **Consul** (8500) - Service discovery and health checking
- **Kafka** (9092) - Event streaming and Saga coordination
- **MySQL** (3306) - Relational data storage
- **MongoDB** (27017) - Document storage for chat and notifications

## 📊 Database Distribution
- **MySQL Services**: user-service, post-service, social-service, saga-orchestrator
- **MongoDB Services**: chat-service, notification-service, feed-service, search-service

## 🚀 Quick Start

### 1. Build All Services
```bash
cd E:\RevHub-Microservices
scripts\build-all-services.bat
```

### 2. Start Infrastructure
```bash
docker-compose up -d consul kafka mysql mongodb
```

### 3. Start All Services
```bash
docker-compose up --build
```

### 4. Access Services
- **API Gateway**: http://localhost:8080
- **Consul UI**: http://localhost:8500
- **Individual Services**: 
  - User Service: http://localhost:8081
  - Post Service: http://localhost:8082
  - Social Service: http://localhost:8083
  - Chat Service: http://localhost:8084

## 🔧 Technology Stack
- **Backend**: Spring Boot 3.5.8, Java 17, Spring Cloud Gateway, Consul, Kafka
- **Frontend**: Angular 18, Module Federation, Standalone Components
- **Databases**: MySQL 8.0, MongoDB 7.0
- **Containerization**: Docker, Docker Compose
- **Message Broker**: Apache Kafka
- **Service Discovery**: HashiCorp Consul

## 📁 Project Structure
```
E:\RevHub-Microservices\
├── backend-services/
│   ├── api-gateway/          ✅ Implemented
│   ├── user-service/         ✅ Implemented  
│   ├── post-service/         ✅ Implemented
│   ├── social-service/       ✅ Implemented
│   ├── chat-service/         ✅ Implemented
│   ├── notification-service/ 🔄 To Implement
│   ├── feed-service/         🔄 To Implement
│   ├── search-service/       🔄 To Implement
│   └── saga-orchestrator/    🔄 To Implement
├── frontend-services/        🔄 To Implement
├── infrastructure/
│   └── databases/
│       └── init-mysql.sql    ✅ Ready
├── shared/                   🔄 Common DTOs & Events
├── scripts/
│   └── build-all-services.bat ✅ Ready
└── docker-compose.yml        ✅ Ready
```

## 🎯 Key Features Implemented
- ✅ **Service Discovery** with Consul
- ✅ **API Gateway** with Spring Cloud Gateway
- ✅ **Event-Driven Architecture** with Kafka
- ✅ **Database per Service** pattern
- ✅ **Docker Containerization**
- ✅ **Health Checks** and monitoring
- ✅ **CORS Configuration** for frontend integration
- ✅ **Polyglot Persistence** (MySQL + MongoDB)

## 🔄 Event-Driven Communication
Services communicate via Kafka topics:
- `user-events` - User registration, profile updates
- `post-events` - Post creation, updates, deletion
- `social-events` - Likes, follows, shares
- `chat-events` - Messages, read status
- `notification-events` - Push notifications
- `saga-orchestration` - Transaction coordination

## 📈 Next Development Phase
1. **Complete remaining backend services**
2. **Implement Saga pattern for distributed transactions**
3. **Develop Angular 18 micro-frontends**
4. **Add comprehensive monitoring and logging**
5. **Implement security with JWT across services**

## 🔗 Original Monolith
The original monolithic application is preserved at: `E:\RevHub\`

---
**Status**: Backend Core Services Implemented ✅  
**Next**: Complete remaining services and implement frontend micro-services