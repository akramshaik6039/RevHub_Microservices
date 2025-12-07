@echo off
echo ========================================
echo Starting RevHub Microservices Platform
echo ========================================

echo.
echo [1/2] Starting Backend Services...
echo.
cd /d E:\RevHub-Microservices
start "Docker Compose" cmd /k "docker-compose up"

echo Waiting for backend services to start...
timeout /t 30 /nobreak

echo.
echo [2/2] Starting Frontend Services...
echo.
cd /d E:\RevHub-Microservices\frontend-services
call start-all.bat

echo.
echo ========================================
echo All Services Started!
echo ========================================
echo.
echo Backend:
echo   - API Gateway: http://localhost:8080
echo   - Consul UI: http://localhost:8500
echo.
echo Frontend:
echo   - Shell App: http://localhost:4200
echo.
pause
