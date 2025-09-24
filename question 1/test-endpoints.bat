@echo off
echo Testing Banking Microservices Endpoints...
echo.

echo 1. Testing Health Endpoints...
echo API Gateway Health:
curl -s http://localhost:8083/fallback/health
echo.
echo Account Service Health:
curl -s http://localhost:8083/api/accounts/health
echo.
echo Transaction Service Health:
curl -s http://localhost:8083/api/transactions/health
echo.

echo.
echo 2. Testing Account Service...
echo Getting all accounts:
curl -s http://localhost:8083/api/accounts
echo.

echo.
echo 3. Testing Transaction Service...
echo Getting all transactions:
curl -s http://localhost:8083/api/transactions
echo.

echo.
echo 4. Testing Circuit Breaker (requires Account Service to be down)...
echo This will show fallback response if Account Service is unavailable:
curl -s http://localhost:8083/api/accounts/999
echo.

echo.
echo Testing completed!
pause
