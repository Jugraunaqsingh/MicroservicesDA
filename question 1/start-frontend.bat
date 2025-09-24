@echo off
echo Starting Banking Microservices Frontend Dashboard...
echo.

echo Navigating to frontend directory...
cd banking-frontend

echo.
echo Installing dependencies (if needed)...
call npm install

echo.
echo Starting React development server...
echo Frontend will be available at: http://localhost:3000
echo.
call npm start

pause
