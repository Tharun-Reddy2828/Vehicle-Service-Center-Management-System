import React, { useState, useEffect } from 'react';
import { Grid, Typography, Box, Card, CardContent, CircularProgress } from '@mui/material';
import PeopleIcon from '@mui/icons-material/People';
import DirectionsCarIcon from '@mui/icons-material/DirectionsCar';
import EventIcon from '@mui/icons-material/Event';
import AttachMoneyIcon from '@mui/icons-material/AttachMoney';
import BuildIcon from '@mui/icons-material/Build';
import WarningAmberIcon from '@mui/icons-material/WarningAmber';
import StarIcon from '@mui/icons-material/Star';

import dashboardService from '../services/dashboardService';
import StatCard from '../components/common/StatCard';
import RevenueChart from '../components/charts/RevenueChart';
import TopServicesChart from '../components/charts/TopServicesChart';

const DashboardPage = () => {
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const data = await dashboardService.getStats();
        setStats(data);
      } catch (error) {
        console.error("Failed to fetch dashboard stats", error);
      } finally {
        setLoading(false);
      }
    };
    fetchStats();
  }, []);

  if (loading) return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 4 }}><CircularProgress /></Box>;
  if (!stats) return <Typography>Error loading dashboard.</Typography>;

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Dashboard Overview</Typography>
      
      <Grid container spacing={3} sx={{ mb: 4 }}>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard title="Total Customers" value={stats.totalCustomers} icon={<PeopleIcon fontSize="large" />} color="primary" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard title="Total Vehicles" value={stats.totalVehicles} icon={<DirectionsCarIcon fontSize="large" />} color="secondary" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard title="Appointments" value={stats.totalAppointments} icon={<EventIcon fontSize="large" />} color="info" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard title="Low Stock Items" value={stats.lowStockItems} icon={<WarningAmberIcon fontSize="large" />} color="error" />
        </Grid>
        
        <Grid item xs={12} sm={6} md={4}>
          <StatCard title="Today's Revenue" value={`$${stats.dailyRevenue}`} icon={<AttachMoneyIcon fontSize="large" />} color="success" />
        </Grid>
        <Grid item xs={12} sm={6} md={4}>
          <StatCard title="Monthly Revenue" value={`$${stats.monthlyRevenue}`} icon={<AttachMoneyIcon fontSize="large" />} color="gradient" />
        </Grid>
        <Grid item xs={12} sm={6} md={4}>
          <StatCard title="Average Rating" value={stats.averageRating ? `${stats.averageRating.toFixed(1)}/5.0` : 'N/A'} icon={<StarIcon fontSize="large" />} color="warning" />
        </Grid>
      </Grid>

      <Grid container spacing={3}>
        <Grid item xs={12} md={8}>
          <Card sx={{ height: '100%' }}>
            <CardContent>
              <Typography variant="h6" gutterBottom>Revenue (Last 6 Months)</Typography>
              <RevenueChart data={stats.monthlyRevenueChart} />
            </CardContent>
          </Card>
        </Grid>
        <Grid item xs={12} md={4}>
          <Card sx={{ height: '100%' }}>
            <CardContent>
              <Typography variant="h6" gutterBottom>Most Requested Services</Typography>
              <TopServicesChart data={stats.topServices} />
            </CardContent>
          </Card>
        </Grid>
      </Grid>
    </Box>
  );
};

export default DashboardPage;
