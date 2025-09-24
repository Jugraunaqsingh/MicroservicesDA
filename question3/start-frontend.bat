@echo off
echo Starting Food Delivery Frontend...
echo.

cd food-delivery-frontend

echo Installing dependencies (if needed)...
if not exist node_modules (
    echo Installing npm packages...
    npm install
)

echo Starting React development server...
npm start

pause
