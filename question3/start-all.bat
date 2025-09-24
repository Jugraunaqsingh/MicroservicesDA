@echo off
echo Starting Food Delivery Microservices...
echo.

echo Step 1: Starting Kafka and dependencies...
start "Docker Compose" cmd /k "docker-compose up"

echo Waiting for Kafka to start (30 seconds)...
timeout /t 30 /nobreak

echo.
echo Step 2: Starting Eureka Server...
cd eureka-server
start "Eureka Server" cmd /k "mvn spring-boot:run"
cd ..

echo Waiting for Eureka Server to start (30 seconds)...
timeout /t 30 /nobreak

echo.
echo Step 3: Starting Restaurant Service...
cd restaurant-service
start "Restaurant Service" cmd /k "mvn spring-boot:run"
cd ..

echo.
echo Step 4: Starting Order Service...
cd order-service
start "Order Service" cmd /k "mvn spring-boot:run"
cd ..

echo.
echo Step 5: Starting Delivery Service...
cd delivery-service
start "Delivery Service" cmd /k "mvn spring-boot:run"
cd ..

echo Waiting for all services to start (30 seconds)...
timeout /t 30 /nobreak

echo.
echo Step 6: Starting Frontend...
cd food-delivery-frontend
start "Food Delivery Frontend" cmd /k "npm start"
cd ..

echo.
echo ============================================
echo All services are starting!
echo.
echo Service URLs:
echo - Eureka Server: http://localhost:8761
echo - Restaurant Service: http://localhost:8081
echo - Order Service: http://localhost:8082
echo - Delivery Service: http://localhost:8083
echo - Frontend: http://localhost:3000
echo - Kafka UI: http://localhost:8090
echo.
echo Wait a few minutes for all services to fully start.
echo ============================================
pause
