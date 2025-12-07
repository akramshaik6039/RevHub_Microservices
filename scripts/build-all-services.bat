@echo off
echo Building All RevHub Microservices...

echo.
echo ================================
echo Building API Gateway...
echo ================================
cd backend-services\api-gateway
call mvn clean package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo Failed to build API Gateway
    exit /b 1
)
cd ..\..

echo.
echo ================================
echo Building User Service...
echo ================================
cd backend-services\user-service
call mvn clean package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo Failed to build User Service
    exit /b 1
)
cd ..\..

echo.
echo ================================
echo Building Post Service...
echo ================================
cd backend-services\post-service
call mvn clean package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo Failed to build Post Service
    exit /b 1
)
cd ..\..

echo.
echo ================================
echo Building Social Service...
echo ================================
cd backend-services\social-service
call mvn clean package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo Failed to build Social Service
    exit /b 1
)
cd ..\..

echo.
echo ================================
echo Building Chat Service...
echo ================================
cd backend-services\chat-service
call mvn clean package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo Failed to build Chat Service
    exit /b 1
)
cd ..\..

echo.
echo ================================
echo All Backend Services Built Successfully!
echo ================================
echo.
echo Services Ready:
echo - API Gateway (8080) - Request routing and load balancing
echo - User Service (8081) - User management and authentication
echo - Post Service (8082) - Posts and comments management
echo - Social Service (8083) - Likes, follows, and social interactions
echo - Chat Service (8084) - Real-time messaging
echo.
echo Next Steps:
echo 1. Start infrastructure: docker-compose up -d consul kafka mysql mongodb
echo 2. Start services: docker-compose up --build
echo 3. Access API Gateway: http://localhost:8080
echo 4. Access Consul UI: http://localhost:8500
echo.
echo Remaining Services to Implement:
echo - Notification Service (8085)
echo - Feed Service (8086)
echo - Search Service (8087)
echo - Saga Orchestrator (8088)