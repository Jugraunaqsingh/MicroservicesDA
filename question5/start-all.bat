@echo off
echo ========================================
echo Starting Healthcare Portal Services
echo ========================================
echo.

echo Starting API Gateway on port 8080...
start "API Gateway" cmd /k "cd /d api-gateway && mvn spring-boot:run"

timeout /t 5

echo Starting Patient Service on port 8081...
start "Patient Service" cmd /k "cd /d patient-service && mvn spring-boot:run"

timeout /t 5

echo Starting Appointment Service on port 8082...
start "Appointment Service" cmd /k "cd /d appointment-service && mvn spring-boot:run"

timeout /t 10

echo Starting Frontend on port 3000...
start "Healthcare Frontend" cmd /k "cd /d healthcare-frontend && npm start"

echo.
echo ========================================
echo All services are starting...
echo ========================================
echo API Gateway: http://localhost:8080
echo Patient Service: http://localhost:8081
echo Appointment Service: http://localhost:8082
echo Frontend: http://localhost:3000
echo ========================================
echo.
echo Press any key to exit...
pause > nul
