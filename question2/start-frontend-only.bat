@echo off
echo Starting React Frontend Only...
echo.

echo Installing dependencies if needed...
cd order-frontend
if not exist node_modules (
    echo Installing npm dependencies...
    npm install
)

echo Starting React Development Server...
start "React Frontend" cmd /k "npm start"
cd ..

echo.
echo ========================================
echo React Frontend is starting up!
echo.
echo Frontend URL: http://localhost:3000
echo.
echo Make sure backend services are running:
echo - Order Command Service: http://localhost:8081
echo - Order Query Service:   http://localhost:8082
echo - API Gateway:           http://localhost:8080
echo ========================================
pause
