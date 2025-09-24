@echo off
echo ========================================
echo Starting Healthcare Backend Services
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

echo.
echo ========================================
echo Backend services are starting...
echo ========================================
echo API Gateway: http://localhost:8080
echo Patient Service: http://localhost:8081
echo Appointment Service: http://localhost:8082
echo ========================================
echo.
echo Press any key to exit...
pause > nul
