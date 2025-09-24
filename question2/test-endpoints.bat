@echo off
echo Testing Order Management System Endpoints...
echo.

echo ========================================
echo Testing Health Endpoints
echo ========================================

echo Testing Command Service Health...
curl -X GET "http://localhost:8081/api/commands/orders/health" -H "accept: application/json"
echo.
echo.

echo Testing Query Service Health...
curl -X GET "http://localhost:8082/api/queries/orders/health" -H "accept: application/json"
echo.
echo.

echo Testing API Gateway Health...
curl -X GET "http://localhost:8080/fallback/health" -H "accept: application/json"
echo.
echo.

echo ========================================
echo Testing CQRS Operations
echo ========================================

echo Creating a sample order (Command)...
curl -X POST "http://localhost:8081/api/commands/orders" ^
  -H "Content-Type: application/json" ^
  -d "{\"customerName\":\"John Doe\",\"productName\":\"Laptop\",\"quantity\":1,\"price\":999.99}"
echo.
echo.

echo Waiting 2 seconds for synchronization...
timeout /t 2 /nobreak

echo Fetching all orders (Query)...
curl -X GET "http://localhost:8082/api/queries/orders" -H "accept: application/json"
echo.
echo.

echo ========================================
echo Testing Bulkhead Pattern (Load Test)
echo ========================================

echo Creating multiple orders quickly to test Bulkhead...
for /L %%i in (1,1,5) do (
    curl -X POST "http://localhost:8081/api/commands/orders" ^
      -H "Content-Type: application/json" ^
      -d "{\"customerName\":\"Customer %%i\",\"productName\":\"Product %%i\",\"quantity\":%%i,\"price\":99.99}"
    echo Order %%i created
)

echo.
echo ========================================
echo Testing Complete!
echo ========================================
echo.
echo You can also test through the UI at: http://localhost:3000
echo Or use the following curl commands:
echo.
echo Create Order:
echo curl -X POST "http://localhost:8081/api/commands/orders" -H "Content-Type: application/json" -d "{\"customerName\":\"Test User\",\"productName\":\"Test Product\",\"quantity\":1,\"price\":50.00}"
echo.
echo Get All Orders:
echo curl -X GET "http://localhost:8082/api/queries/orders"
echo.
echo Search Orders:
echo curl -X GET "http://localhost:8082/api/queries/orders/search?q=Test"
echo.
echo Update Order Status:
echo curl -X PUT "http://localhost:8081/api/commands/orders/1/status" -H "Content-Type: application/json" -d "{\"status\":\"SHIPPED\"}"
echo.

pause
