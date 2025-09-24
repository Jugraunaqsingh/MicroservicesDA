@echo off
echo ========================================
echo Starting Healthcare Frontend
echo ========================================
echo.

echo Installing dependencies (if needed)...
cd healthcare-frontend
if not exist "node_modules" (
    echo Installing npm packages...
    npm install
)

echo Starting Frontend on port 3000...
npm start

echo.
echo ========================================
echo Frontend: http://localhost:3000
echo ========================================
