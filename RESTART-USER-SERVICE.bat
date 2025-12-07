@echo off
echo Rebuilding and restarting user-service with JWT...

cd backend-services\user-service
call mvn clean package -DskipTests

cd ..\..
docker-compose up -d --build user-service

echo.
echo User service restarted with JWT authentication!
echo Test login: POST http://localhost:8088/api/users/login
pause
