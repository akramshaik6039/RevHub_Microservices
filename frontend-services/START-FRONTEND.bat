@echo off
echo Starting RevHub Frontend...
echo.

cd shell
echo Installing/updating dependencies...
call npm install --legacy-peer-deps

echo.
echo Starting shell on port 4200...
echo Wait for "Compiled successfully" message
echo Then open: http://localhost:4200
echo.

npm start

pause
