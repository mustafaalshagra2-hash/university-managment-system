#!/bin/bash

echo "Starting University Management System..."

# Start backend server
gnome-terminal -- bash -c "cd backend && npm install && npm start; exec bash" &

# Wait for 5 seconds to ensure backend is running
sleep 5

# Start frontend server
gnome-terminal -- bash -c "cd frontend && npm install && npm start; exec bash" &

echo "System is starting up..."
echo "Backend will be available at: http://localhost:5000"
echo "Frontend will be available at: http://localhost:3000" 