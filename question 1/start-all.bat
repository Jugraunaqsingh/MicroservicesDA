@echo off
echo Starting Banking Microservices System...

echo.
echo Starting Account Service (Port 8081)...
start "Account Service" cmd /k "cd account-service && mvn spring-boot:run"

echo Waiting 10 seconds for Account Service to start...
timeout /t 10 > nul

echo.
echo Starting Transaction Service (Port 8082)...
start "Transaction Service" cmd /k "cd transaction-service && mvn spring-boot:run"

echo Waiting 10 seconds for Transaction Service to start...
timeout /t 10 > nul

echo.
echo Starting API Gateway (Port 8083)...
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"

echo.
echo All services are starting...
echo.
echo Starting Frontend Dashboard (Port 3000)...
start "Frontend Dashboard" cmd /k "cd banking-frontend && npm start"

echo.
echo All services are starting...
echo.
echo Services will be available at:
echo - Frontend Dashboard: http://localhost:3000 (Main Testing Interface)
echo - API Gateway: http://localhost:8083
echo - Account Service: http://localhost:8081
echo - Transaction Service: http://localhost:8082
echo.
echo Wait 30-60 seconds for all services to fully start.
echo The frontend will automatically open in your browser.
echo.
pause
