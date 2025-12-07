@echo off
echo Starting RevHub Frontend Services...

echo.
echo Installing dependencies for Shell...
cd shell
call npm install
start "Shell App" cmd /k "npm start"

echo.
echo Installing dependencies for Auth MFE...
cd ..\auth-mfe
call npm install
start "Auth MFE" cmd /k "npm start"

echo.
echo Installing dependencies for Chat MFE...
cd ..\chat-mfe
call npm install
start "Chat MFE" cmd /k "npm start"

echo.
echo All frontend services are starting...
echo Shell App: http://localhost:4200
echo Auth MFE: http://localhost:4201
echo Chat MFE: http://localhost:4204
echo.
echo Press any key to exit...
pause