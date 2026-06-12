import React from 'react';
import { createRoot } from 'react-dom/client';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext.jsx';
import ProtectedRoute from './components/ProtectedRoute.jsx';
import Layout from './components/Layout.jsx';
import Login from './pages/Login.jsx';
import AdminDashboard from './pages/AdminDashboard.jsx';
import Employees from './pages/Employees.jsx';
import EmployeeForm from './pages/EmployeeForm.jsx';
import Tasks from './pages/Tasks.jsx';
import TaskForm from './pages/TaskForm.jsx';
import MyTasks from './pages/MyTasks.jsx';
import Unauthorized from './pages/Unauthorized.jsx';
import './styles/app.css';

createRoot(document.getElementById('root')).render(
  <BrowserRouter><AuthProvider><Routes>
    <Route path="/login" element={<Login/>}/>
    <Route path="/unauthorized" element={<Unauthorized/>}/>
    <Route element={<Layout/>}>
      <Route path="/admin" element={<ProtectedRoute roles={["ADMIN"]}><AdminDashboard/></ProtectedRoute>}/>
      <Route path="/admin/employees" element={<ProtectedRoute roles={["ADMIN"]}><Employees/></ProtectedRoute>}/>
      <Route path="/admin/employees/new" element={<ProtectedRoute roles={["ADMIN"]}><EmployeeForm/></ProtectedRoute>}/>
      <Route path="/admin/employees/:id/edit" element={<ProtectedRoute roles={["ADMIN"]}><EmployeeForm/></ProtectedRoute>}/>
      <Route path="/admin/tasks" element={<ProtectedRoute roles={["ADMIN"]}><Tasks/></ProtectedRoute>}/>
      <Route path="/admin/tasks/new" element={<ProtectedRoute roles={["ADMIN"]}><TaskForm/></ProtectedRoute>}/>
      <Route path="/admin/tasks/:id/edit" element={<ProtectedRoute roles={["ADMIN"]}><TaskForm/></ProtectedRoute>}/>
      <Route path="/my-tasks" element={<ProtectedRoute roles={["EMPLOYEE"]}><MyTasks/></ProtectedRoute>}/>
    </Route>
    <Route path="*" element={<Navigate to="/login" replace/>}/>
  </Routes></AuthProvider></BrowserRouter>
);
