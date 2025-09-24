@echo off
echo ================================================
echo Starting Online Examination Platform
echo ================================================
echo.

echo Starting Question Service (Port 8081)...
start "Question Service" cmd /k "cd question-service && mvn spring-boot:run"

echo Waiting 5 seconds before starting next service...
timeout /t 5 /nobreak >nul

echo Starting Result Service (Port 8082)...
start "Result Service" cmd /k "cd result-service && mvn spring-boot:run"

echo Waiting 5 seconds before starting next service...
timeout /t 5 /nobreak >nul

echo Starting User Service (Port 8083)...
start "User Service" cmd /k "cd user-service && mvn spring-boot:run"

echo Waiting 10 seconds before starting frontend...
timeout /t 10 /nobreak >nul

echo Starting Frontend (Port 3000)...
start "Examination Frontend" cmd /k "cd examination-frontend && npm start"

echo.
echo ================================================
echo All services are starting...
echo ================================================
echo Question Service: http://localhost:8081
echo Result Service: http://localhost:8082
echo User Service: http://localhost:8083
echo Frontend: http://localhost:3000
echo ================================================
echo.
echo Health Endpoints:
echo http://localhost:8081/api/questions/health
echo http://localhost:8082/api/results/health
echo http://localhost:8083/api/users/health
echo.
echo Actuator Endpoints:
echo http://localhost:8081/actuator/health
echo http://localhost:8082/actuator/health
echo http://localhost:8083/actuator/health
echo.
echo Circuit Breaker: http://localhost:8081/actuator/circuitbreakers
echo Bulkhead: http://localhost:8082/actuator/bulkheads
echo Retry: http://localhost:8083/actuator/retries
echo ================================================

pause
