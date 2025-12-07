@echo off
echo Starting RevHub Single-SPA Micro-Frontends...

start "Shell App" cmd /k "cd shell && npm start"
timeout /t 3 /nobreak > nul

start "Auth MFE" cmd /k "cd auth-mfe && npm start"
timeout /t 2 /nobreak > nul

start "Feed MFE" cmd /k "cd feed-mfe && npm start"
timeout /t 2 /nobreak > nul

start "Profile MFE" cmd /k "cd profile-mfe && npm start"
timeout /t 2 /nobreak > nul

start "Chat MFE" cmd /k "cd chat-mfe && npm start"
timeout /t 2 /nobreak > nul

start "Notifications MFE" cmd /k "cd notifications-mfe && npm start"

echo All micro-frontends starting...
echo Shell: http://localhost:4200
echo Auth: http://localhost:4201
echo Feed: http://localhost:4202
echo Profile: http://localhost:4203
echo Chat: http://localhost:4204
echo Notifications: http://localhost:4205
pause