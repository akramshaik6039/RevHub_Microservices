@echo off

echo Running RevHub Microservices Test Suite...

echo.
echo ========================================
echo 1. Unit Tests
echo ========================================
echo Running unit tests for all services...

cd backend-services\user-service
call mvn test
if %ERRORLEVEL% neq 0 (
    echo User service tests failed!
    exit /b 1
)
cd ..\..

cd backend-services\post-service
call mvn test
if %ERRORLEVEL% neq 0 (
    echo Post service tests failed!
    exit /b 1
)
cd ..\..

echo.
echo ========================================
echo 2. Integration Tests
echo ========================================
echo Starting test infrastructure...

cd testing\integration-tests
docker-compose -f docker-compose.test.yml up -d mysql-test mongodb-test redis-test
timeout /t 30

echo Running integration tests...
docker-compose -f docker-compose.test.yml up --build integration-tests

echo Cleaning up test infrastructure...
docker-compose -f docker-compose.test.yml down
cd ..\..

echo.
echo ========================================
echo 3. Load Tests (Optional)
echo ========================================
set /p run_load_tests="Run load tests? (y/n): "
if /i "%run_load_tests%"=="y" (
    echo Starting services for load testing...
    docker-compose up -d
    timeout /t 60
    
    echo Running load tests...
    k6 run testing\load-tests\load-test.js
    
    echo Stopping services...
    docker-compose down
)

echo.
echo ========================================
echo Test Suite Complete!
echo ========================================