@echo off
echo Starting Food Delivery Microservices (Ultra Simple Mode)...
echo.

echo Step 1: Starting Restaurant Service...
cd restaurant-service
start "Restaurant Service" cmd /k "mvn spring-boot:run"
cd ..

echo Step 2: Starting Order Service...
cd order-service
start "Order Service" cmd /k "mvn spring-boot:run"
cd ..

echo Step 3: Starting Delivery Service...
cd delivery-service
start "Delivery Service" cmd /k "mvn spring-boot:run"
cd ..

echo Waiting for all services to start (30 seconds)...
timeout /t 30 /nobreak

echo Step 4: Installing and starting Frontend...
cd food-delivery-frontend

if not exist node_modules (
    echo Installing npm packages...
    npm install
)

start "Food Delivery Frontend" cmd /k "npm start"
cd ..

echo.
echo ============================================
echo ✅ All services started in ULTRA SIMPLE MODE!
echo.
echo Service URLs:
echo - Restaurant Service: http://localhost:8081
echo - Order Service: http://localhost:8082  
echo - Delivery Service: http://localhost:8083
echo - Frontend: http://localhost:3000
echo.
echo 🎯 Pure Spring Boot services - No Kafka, No Eureka!
echo Watch service windows for event flows and saga execution.
echo ============================================
pause