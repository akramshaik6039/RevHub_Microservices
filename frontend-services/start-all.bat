@echo off
echo Starting all RevHub micro-frontends...
echo.

start "Shell (4200)" cmd /k "cd shell && npm start"
timeout /t 3 /nobreak >nul

start "Auth MFE (4201)" cmd /k "cd auth-mfe && npm start"
timeout /t 2 /nobreak >nul

start "Feed MFE (4202)" cmd /k "cd feed-mfe && npm start"
timeout /t 2 /nobreak >nul

start "Profile MFE (4203)" cmd /k "cd profile-mfe && npm start"
timeout /t 2 /nobreak >nul

start "Chat MFE (4204)" cmd /k "cd chat-mfe && npm start"
timeout /t 2 /nobreak >nul

start "Notifications MFE (4205)" cmd /k "cd notifications-mfe && npm start"

echo.
echo All services starting...
echo Shell: http://localhost:4200
echo.
pause
