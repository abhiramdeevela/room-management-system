import React from 'react';
import { Navigate, Outlet } from 'react-router-dom';
import { useSelector } from 'react-redux';

const ProtectedRoute = ({ allowedRoles = [], allowedPermissions = [] }) => {
  const { token, user, isAuthenticated } = useSelector((state) => state.auth);

  if (!isAuthenticated || !token) {
    return <Navigate to="/login" replace />;
  }

  if (allowedRoles.length > 0 && user && !allowedRoles.includes(user.role)) {
    // User role is not authorized for this route
    return <Navigate to="/" replace />;
  }

  if (allowedPermissions.length > 0 && user) {
    const hasPermission = allowedPermissions.some(perm => 
      user.permissions.includes(perm)
    );
    if (!hasPermission) {
      return <Navigate to="/" replace />;
    }
  }

  return <Outlet />;
};

export default ProtectedRoute;
