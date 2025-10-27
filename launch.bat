@echo off
echo Starting University Management System...

:: Start backend server
start cmd /k "cd backend && npm install && npm start"

:: Wait for 5 seconds to ensure backend is running
timeout /t 5 /nobreak

:: Start frontend server
start cmd /k "cd frontend && npm install && npm start"

echo System is starting up...
echo Backend will be available at: http://localhost:5000
echo Frontend will be available at: http://localhost:3000 