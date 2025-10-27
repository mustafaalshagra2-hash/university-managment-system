# University Management System

A comprehensive university management system built with React, Node.js, and Tailwind CSS.

## Prerequisites

Before running the system, make sure you have the following installed:
- Node.js (v14 or higher)
- npm (v6 or higher)
- Git

## Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/university-management-system.git
cd university-management-system
```

2. Install dependencies for both backend and frontend:
```bash
# Install backend dependencies
cd backend
npm install

# Install frontend dependencies
cd ../frontend
npm install
```

## Running the System

### Windows Users
1. Double-click the `launch.bat` file
2. Two command windows will open:
   - One for the backend server (http://localhost:5000)
   - One for the frontend server (http://localhost:3000)
3. Wait for both servers to start
4. Open your browser and navigate to http://localhost:3000

### Linux/Mac Users
1. Open a terminal in the project directory
2. Make the launch script executable:
```bash
chmod +x launch.sh
```
3. Run the launch script:
```bash
./launch.sh
```
4. Two terminal windows will open:
   - One for the backend server (http://localhost:5000)
   - One for the frontend server (http://localhost:3000)
5. Wait for both servers to start
6. Open your browser and navigate to http://localhost:3000

### Manual Start (Alternative Method)
If you prefer to start the servers manually:

1. Start the backend server:
```bash
cd backend
npm start
```

2. In a new terminal, start the frontend server:
```bash
cd frontend
npm start
```

3. Open your browser and navigate to http://localhost:3000

## Features

- Student Management
- Course Management
- Department Management
- Enrollment Management
- Dashboard with Analytics
- Responsive Design
- Modern UI with Tailwind CSS

## Development

The project uses:
- Frontend: React with TypeScript and Tailwind CSS
- Backend: Node.js with Express
- Database: MongoDB

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details. 