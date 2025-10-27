import { type ReactElement } from 'react';

export default function Dashboard(): ReactElement {
  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-8">Dashboard</h1>
      
      {/* Summary Cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Total Students</h3>
          <p className="text-3xl font-bold text-indigo-600">1,234</p>
          <p className="text-sm text-gray-500 mt-2">+12% from last semester</p>
        </div>
        
        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Active Courses</h3>
          <p className="text-3xl font-bold text-indigo-600">56</p>
          <p className="text-sm text-gray-500 mt-2">Current semester</p>
        </div>
        
        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Departments</h3>
          <p className="text-3xl font-bold text-indigo-600">8</p>
          <p className="text-sm text-gray-500 mt-2">Across all faculties</p>
        </div>
        
        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Total Enrollments</h3>
          <p className="text-3xl font-bold text-indigo-600">3,567</p>
          <p className="text-sm text-gray-500 mt-2">This semester</p>
        </div>
      </div>

      {/* Recent Activity */}
      <div className="bg-white rounded-lg shadow p-6">
        <h2 className="text-xl font-bold mb-4">Recent Activity</h2>
        <div className="space-y-4">
          <div className="flex items-center justify-between border-b pb-4">
            <div>
              <p className="font-semibold">New Student Registration</p>
              <p className="text-sm text-gray-500">John Doe enrolled in Computer Science</p>
            </div>
            <span className="text-sm text-gray-500">2 hours ago</span>
          </div>
          
          <div className="flex items-center justify-between border-b pb-4">
            <div>
              <p className="font-semibold">Course Update</p>
              <p className="text-sm text-gray-500">Advanced Mathematics capacity increased to 40</p>
            </div>
            <span className="text-sm text-gray-500">5 hours ago</span>
          </div>
          
          <div className="flex items-center justify-between border-b pb-4">
            <div>
              <p className="font-semibold">Department Announcement</p>
              <p className="text-sm text-gray-500">Engineering department schedules faculty meeting</p>
            </div>
            <span className="text-sm text-gray-500">1 day ago</span>
          </div>
        </div>
      </div>

      {/* Quick Actions */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mt-8">
        <div className="bg-white rounded-lg shadow p-6">
          <h2 className="text-xl font-bold mb-4">Quick Actions</h2>
          <div className="space-y-4">
            <button className="w-full bg-indigo-600 text-white py-2 px-4 rounded hover:bg-indigo-700 transition-colors">
              Add New Student
            </button>
            <button className="w-full bg-indigo-600 text-white py-2 px-4 rounded hover:bg-indigo-700 transition-colors">
              Create Course
            </button>
            <button className="w-full bg-indigo-600 text-white py-2 px-4 rounded hover:bg-indigo-700 transition-colors">
              Manage Enrollments
            </button>
          </div>
        </div>

        <div className="bg-white rounded-lg shadow p-6">
          <h2 className="text-xl font-bold mb-4">System Status</h2>
          <div className="space-y-4">
            <div className="flex justify-between items-center">
              <span className="text-gray-600">Database Status</span>
              <span className="text-green-500">Online</span>
            </div>
            <div className="flex justify-between items-center">
              <span className="text-gray-600">Last Backup</span>
              <span className="text-gray-500">2 hours ago</span>
            </div>
            <div className="flex justify-between items-center">
              <span className="text-gray-600">System Load</span>
              <span className="text-yellow-500">Moderate</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
} 