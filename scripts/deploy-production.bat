@echo off

echo Deploying RevHub to Production...

echo.
echo ========================================
echo Pre-deployment Checks
echo ========================================

echo Checking Docker Swarm status...
docker node ls >nul 2>&1
if %ERRORLEVEL% neq 0 (
    echo Docker Swarm not initialized. Initializing...
    docker swarm init
)

echo Checking environment file...
if not exist "deployment\production\.env.prod" (
    echo ERROR: Production environment file not found!
    echo Please create deployment\production\.env.prod with production values
    exit /b 1
)

echo.
echo ========================================
echo Building Production Images
echo ========================================

echo Building all service images...
call scripts\build-all.bat

echo Tagging images for production...
docker tag revhub/user-service:latest revhub/user-service:prod
docker tag revhub/post-service:latest revhub/post-service:prod
docker tag revhub/api-gateway:latest revhub/api-gateway:prod

echo.
echo ========================================
echo Deploying Stack
echo ========================================

echo Deploying RevHub production stack...
cd deployment\production
docker stack deploy -c docker-compose.prod.yml revhub-prod
cd ..\..

echo.
echo ========================================
echo Post-deployment Verification
echo ========================================

echo Waiting for services to start...
timeout /t 60

echo Checking service health...
docker service ls

echo.
echo ========================================
echo Deployment Complete!
echo ========================================
echo.
echo Services:
echo - API Gateway: http://localhost
echo - Prometheus: http://localhost:9090
echo - Grafana: http://localhost:3000
echo.
echo Monitor deployment with:
echo   docker service logs revhub-prod_api-gateway
echo   docker stack ps revhub-prod