import React from 'react';
import { Card, CardContent, Typography, Box } from '@mui/material';

const StatCard = ({ title, value, icon, color = 'primary' }) => {
  const isGradient = color === 'gradient';
  
  return (
    <Card className="stat-card" sx={{ height: '100%', ...(isGradient ? {
      background: 'linear-gradient(135deg, #1a237e 0%, #7c4dff 100%)',
      color: 'white'
    } : {})}}>
      <CardContent sx={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <Box>
          <Typography variant="body2" color={isGradient ? 'rgba(255,255,255,0.8)' : 'text.secondary'} gutterBottom>
            {title}
          </Typography>
          <Typography variant="h4" component="div" sx={{ fontWeight: 700 }}>
            {value}
          </Typography>
        </Box>
        <Box sx={{
          width: 56,
          height: 56,
          borderRadius: '50%',
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'center',
          backgroundColor: isGradient ? 'rgba(255,255,255,0.2)' : `${color}.light`,
          color: isGradient ? 'white' : `${color}.dark`,
        }}>
          {icon}
        </Box>
      </CardContent>
    </Card>
  );
};

export default StatCard;
