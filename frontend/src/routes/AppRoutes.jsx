import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import ProtectedRoute from './ProtectedRoute';
import MainLayout from '../layouts/MainLayout';

// Pages
import Login from '../pages/Login';
import Register from '../pages/Register';
import ForgotPassword from '../pages/ForgotPassword';
import ResetPassword from '../pages/ResetPassword';
import Dashboard from '../pages/Dashboard';
import Properties from '../pages/Properties';
import RoomTypes from '../pages/RoomTypes';
import Rooms from '../pages/Rooms';
import Amenities from '../pages/Amenities';
import Reservations from '../pages/Reservations';
import Reports from '../pages/Reports';
import Settings from '../pages/Settings';
import Profile from '../pages/Profile';

const AppRoutes = ({ toggleTheme, mode }) => {
  return (
    <Routes>
      {/* Public Pages */}
      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />
      <Route path="/forgot-password" element={<ForgotPassword />} />
      <Route path="/reset-password" element={<ResetPassword />} />

      {/* Protected Staff Pages (wrapped in MainLayout) */}
      <Route element={<ProtectedRoute allowedRoles={['ROLE_SUPER_ADMIN', 'ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_RECEPTIONIST']} />}>
        <Route element={<MainLayout toggleTheme={toggleTheme} mode={mode} />}>
          <Route path="/" element={<Dashboard />} />
          <Route path="/rooms" element={<Rooms />} />
          <Route path="/reservations" element={<Reservations />} />
          <Route path="/profile" element={<Profile />} />
          
          {/* Admin / Super Admin ONLY pages */}
          <Route element={<ProtectedRoute allowedRoles={['ROLE_SUPER_ADMIN', 'ROLE_ADMIN']} />}>
            <Route path="/properties" element={<Properties />} />
            <Route path="/room-types" element={<RoomTypes />} />
            <Route path="/amenities" element={<Amenities />} />
            <Route path="/settings" element={<Settings />} />
          </Route>

          {/* Manager / Admin / Super Admin reports page */}
          <Route element={<ProtectedRoute allowedRoles={['ROLE_SUPER_ADMIN', 'ROLE_ADMIN', 'ROLE_MANAGER']} />}>
            <Route path="/reports" element={<Reports />} />
          </Route>
        </Route>
      </Route>

      {/* Catch-all Redirect */}
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
};

export default AppRoutes;
