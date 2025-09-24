@echo off
echo Starting Backend Services...
echo.

echo Starting Eureka Server...
cd eureka-server
start "Eureka Server" cmd /k "mvn spring-boot:run"
cd ..

echo Waiting for Eureka Server (20 seconds)...
timeout /t 20 /nobreak

echo Starting Restaurant Service...
cd restaurant-service
start "Restaurant Service" cmd /k "mvn spring-boot:run"
cd ..

echo Starting Order Service...
cd order-service
start "Order Service" cmd /k "mvn spring-boot:run"
cd ..

echo Starting Delivery Service...
cd delivery-service
start "Delivery Service" cmd /k "mvn spring-boot:run"
cd ..

echo.
echo Backend services are starting!
echo - Eureka Server: http://localhost:8761
echo - Restaurant Service: http://localhost:8081
echo - Order Service: http://localhost:8082
echo - Delivery Service: http://localhost:8083
echo.
pause
