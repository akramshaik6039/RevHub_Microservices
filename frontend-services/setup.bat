@echo off
echo ========================================
echo RevHub Frontend Setup
echo ========================================

echo.
echo Installing root dependencies...
call npm install

echo.
echo Installing Shell dependencies...
cd shell
call npm install
cd ..

echo.
echo Installing Auth MFE dependencies...
cd auth-mfe
call npm install
cd ..

echo.
echo Installing Feed MFE dependencies...
cd feed-mfe
call npm install
cd ..

echo.
echo Installing Profile MFE dependencies...
cd profile-mfe
call npm install
cd ..

echo.
echo Installing Chat MFE dependencies...
cd chat-mfe
call npm install
cd ..

echo.
echo Installing Notifications MFE dependencies...
cd notifications-mfe
call npm install
cd ..

echo.
echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo To start all services: npm run start:all
echo To start shell only: npm run start:shell
echo.
pause
