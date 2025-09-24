@echo off
echo ========================================
echo Installing Healthcare Portal Dependencies
echo ========================================
echo.

echo Installing Frontend Dependencies...
cd healthcare-frontend
if not exist "node_modules" (
    echo Installing npm packages...
    npm install
) else (
    echo npm packages already installed.
)

cd ..

echo.
echo ========================================
echo Dependencies Installation Complete
echo ========================================
echo.
echo You can now run:
echo - start-all.bat (to start all services)
echo - start-backend-only.bat (backend services only)
echo - start-frontend-only.bat (frontend only)
echo ========================================
echo.
echo Press any key to exit...
pause > nul
