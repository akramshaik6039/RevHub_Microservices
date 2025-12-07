@echo off
echo Building RevHub Microservices...

echo Building User Service...
cd backend-services\user-service
call mvn clean package -DskipTests
cd ..\..

echo Building Post Service...
cd backend-services\post-service
call mvn clean package -DskipTests
cd ..\..

echo All services built successfully!
echo Next steps:
echo 1. Implement remaining services (chat, social, notification, feed, search)
echo 2. Create API Gateway and Saga Orchestrator
echo 3. Implement Angular 18 micro-frontends
echo 4. Run: docker-compose up --build