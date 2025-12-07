@echo off

echo Building all microservices...

echo Building User Service...
cd backend-services\user-service
call mvn clean package -DskipTests
cd ..\..

echo Building Post Service...
cd backend-services\post-service
call mvn clean package -DskipTests
cd ..\..

echo Building Social Service...
cd backend-services\social-service
call mvn clean package -DskipTests
cd ..\..

echo Building Chat Service...
cd backend-services\chat-service
call mvn clean package -DskipTests
cd ..\..

echo Building Notification Service...
cd backend-services\notification-service
call mvn clean package -DskipTests
cd ..\..

echo Building Feed Service...
cd backend-services\feed-service
call mvn clean package -DskipTests
cd ..\..

echo Building File Service...
cd backend-services\file-service
call mvn clean package -DskipTests
cd ..\..

echo Building API Gateway...
cd backend-services\api-gateway
call mvn clean package -DskipTests
cd ..\..

echo All services built successfully!