@echo off

echo Starting all frontend services...

echo Starting Main Shell on port 4200...
start "Main Shell" cmd /k "cd frontend-services\main-shell && npm start"

timeout /t 3

echo Starting User Frontend on port 4201...
start "User Frontend" cmd /k "cd frontend-services\user-frontend && npm start"

timeout /t 3

echo Starting Post Frontend on port 4202...
start "Post Frontend" cmd /k "cd frontend-services\post-frontend && npm start"

timeout /t 3

echo Starting Chat Frontend on port 4203...
start "Chat Frontend" cmd /k "cd frontend-services\chat-frontend && npm start"

echo All frontend services are starting...
echo Main Shell: http://localhost:4200
echo User Service: http://localhost:4201
echo Post Service: http://localhost:4202
echo Chat Service: http://localhost:4203