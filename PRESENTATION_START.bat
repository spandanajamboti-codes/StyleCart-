@echo off
color 0B
echo ====================================================================
echo                 STYLECART PRESENTATION LAUNCHER
echo ====================================================================
echo.
echo This script will automatically start BOTH the backend server
echo and the frontend server for your presentation, ensuring you
echo never get the "Backend is not running" error.
echo.

echo [1/3] Starting Spring Boot Backend...
cd backend
start "StyleCart Backend Server (DO NOT CLOSE)" cmd /k ".\gradlew.bat bootRun"
cd ..

echo [2/3] Starting Frontend Web Server...
start "StyleCart Frontend Server (DO NOT CLOSE)" cmd /k "python -m http.server 5500"

echo [3/3] Waiting for the backend to fully start (15 seconds)...
timeout /t 15 > nul

echo.
echo ====================================================================
echo Opening StyleCart in your browser...
echo ====================================================================
start http://127.0.0.1:5500/frontend/index.html

echo.
echo PRESENTATION IS READY!
echo.
echo Note: Please keep the two black terminal windows open during 
echo your presentation. You can minimize them.
echo.
pause
