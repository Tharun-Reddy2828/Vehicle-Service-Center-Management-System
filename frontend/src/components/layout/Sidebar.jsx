import React from 'react';
import { Box, Drawer, List, ListItem, ListItemIcon, ListItemText, Typography, Divider } from '@mui/material';
import { useLocation, useNavigate } from 'react-router-dom';
import DashboardIcon from '@mui/icons-material/Dashboard';
import PeopleIcon from '@mui/icons-material/People';
import DirectionsCarIcon from '@mui/icons-material/DirectionsCar';
import EventIcon from '@mui/icons-material/Event';
import BuildIcon from '@mui/icons-material/Build';
import InventoryIcon from '@mui/icons-material/Inventory';
import ReceiptIcon from '@mui/icons-material/Receipt';
import FeedbackIcon from '@mui/icons-material/Feedback';
import { useAuth } from '../../hooks/useAuth';

const drawerWidth = 260;

const Sidebar = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const { user } = useAuth();

  const menuItems = [
    { text: 'Dashboard', icon: <DashboardIcon />, path: '/', roles: ['ADMIN', 'STAFF'] },
    { text: 'My Appointments', icon: <EventIcon />, path: '/my-appointments', roles: ['CUSTOMER'] },
    { text: 'Appointments', icon: <EventIcon />, path: '/appointments', roles: ['ADMIN', 'STAFF'] },
    { text: 'Customers', icon: <PeopleIcon />, path: '/customers', roles: ['ADMIN', 'STAFF'] },
    { text: 'My Vehicles', icon: <DirectionsCarIcon />, path: '/my-vehicles', roles: ['CUSTOMER'] },
    { text: 'Service Records', icon: <BuildIcon />, path: '/services', roles: ['ADMIN', 'STAFF'] },
    { text: 'Inventory', icon: <InventoryIcon />, path: '/inventory', roles: ['ADMIN', 'STAFF'] },
    { text: 'Billing', icon: <ReceiptIcon />, path: '/billing', roles: ['ADMIN', 'STAFF'] },
    { text: 'Feedback', icon: <FeedbackIcon />, path: '/feedback', roles: ['ADMIN', 'STAFF', 'CUSTOMER'] },
  ];

  const filteredMenuItems = menuItems.filter(item => item.roles.includes(user?.role));

  return (
    <Drawer
      variant="permanent"
      sx={{
        width: drawerWidth,
        flexShrink: 0,
        '& .MuiDrawer-paper': {
          width: drawerWidth,
          boxSizing: 'border-box',
          backgroundColor: '#1a237e', // Deep Indigo
          color: 'white',
          borderRight: 'none',
        },
      }}
    >
      <Box sx={{ p: 3, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
        <Typography variant="h6" noWrap component="div" sx={{ fontWeight: 'bold', display: 'flex', alignItems: 'center', gap: 1 }}>
          <DirectionsCarIcon sx={{ color: '#7c4dff' }} /> VSC System
        </Typography>
      </Box>
      <Divider sx={{ borderColor: 'rgba(255,255,255,0.1)' }} />
      <Box sx={{ overflow: 'auto', mt: 2 }}>
        <List>
          {filteredMenuItems.map((item) => {
            const isSelected = location.pathname === item.path;
            
            return (
              <ListItem 
                button 
                key={item.text} 
                onClick={() => navigate(item.path)}
                sx={{
                  mx: 2,
                  mb: 1,
                  borderRadius: 2,
                  width: 'calc(100% - 32px)',
                  backgroundColor: isSelected ? 'rgba(255,255,255,0.1)' : 'transparent',
                  '&:hover': {
                    backgroundColor: 'rgba(255,255,255,0.2)',
                  },
                }}
              >
                <ListItemIcon sx={{ color: isSelected ? '#7c4dff' : 'rgba(255,255,255,0.7)', minWidth: 40 }}>
                  {item.icon}
                </ListItemIcon>
                <ListItemText 
                  primary={item.text} 
                  primaryTypographyProps={{ 
                    fontWeight: isSelected ? 600 : 400,
                    color: isSelected ? 'white' : 'rgba(255,255,255,0.8)'
                  }} 
                />
              </ListItem>
            );
          })}
        </List>
      </Box>
    </Drawer>
  );
};

export default Sidebar;
