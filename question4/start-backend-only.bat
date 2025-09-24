@echo off
echo ================================================
echo Starting Backend Services Only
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

echo.
echo ================================================
echo Backend services are starting...
echo ================================================
echo Question Service: http://localhost:8081
echo Result Service: http://localhost:8082
echo User Service: http://localhost:8083
echo ================================================

pause
