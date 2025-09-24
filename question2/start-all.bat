@echo off
echo Starting Order Management System with CQRS Pattern...
echo.

echo Step 1: Starting Order Command Service (Port 8081)...
cd order-command-service
start "Order Command Service" cmd /k "mvn spring-boot:run"
cd ..

echo Waiting 10 seconds for Command Service to start...
timeout /t 10 /nobreak

echo Step 2: Starting Order Query Service (Port 8082)...
cd order-query-service
start "Order Query Service" cmd /k "mvn spring-boot:run"
cd ..

echo Waiting 10 seconds for Query Service to start...
timeout /t 10 /nobreak

echo Step 3: Starting API Gateway (Port 8080)...
cd api-gateway
start "API Gateway" cmd /k "mvn spring-boot:run"
cd ..

echo Waiting 10 seconds for API Gateway to start...
timeout /t 10 /nobreak

echo Step 4: Starting React Frontend (Port 3000)...
cd order-frontend
start "React Frontend" cmd /k "npm start"
cd ..

echo.
echo ========================================
echo All services are starting up!
echo.
echo Services:
echo - Order Command Service: http://localhost:8081
echo - Order Query Service:   http://localhost:8082
echo - API Gateway:           http://localhost:8080
echo - React Frontend:        http://localhost:3000
echo.
echo H2 Console (Command DB):  http://localhost:8081/h2-console
echo   URL: jdbc:h2:mem:ordercommanddb
echo   Username: sa
echo   Password: password
echo.
echo Wait about 30 seconds for all services to fully start.
echo Then open http://localhost:3000 in your browser!
echo ========================================
pause
