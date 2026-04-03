import React from 'react';
import { Box, Toolbar } from '@mui/material';
import { Outlet, Navigate } from 'react-router-dom';
import Sidebar from './Sidebar';
import Topbar from './Topbar';
import { useAuth } from '../../hooks/useAuth';

const DashboardLayout = () => {
  const { user, loading } = useAuth();

  if (loading) {
    return <div>Loading...</div>; // Could be a nicer skeleton
  }

  if (!user) {
    return <Navigate to="/login" replace />;
  }

  return (
    <Box sx={{ display: 'flex', minHeight: '100vh', backgroundColor: '#f0f2f5' }}>
      <Sidebar />
      <Box component="main" sx={{ flexGrow: 1, p: 3, display: 'flex', flexDirection: 'column' }}>
        <Topbar />
        <Toolbar /> {/* Spacer to offset AppBar fixed position */}
        <Box sx={{ flexGrow: 1, animation: 'fadeIn 0.4s ease forwards' }}>
          <Outlet />
        </Box>
      </Box>
    </Box>
  );
};

export default DashboardLayout;
