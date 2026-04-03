import React, { useState, useEffect } from 'react';
import { Box, Typography } from '@mui/material';
import DataTable from '../components/common/DataTable';
import StatusChip from '../components/common/StatusChip';
import appointmentService from '../services/appointmentService';

const AppointmentsPage = () => {
  const [appointments, setAppointments] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchAppointments = async () => {
      try {
        const data = await appointmentService.getAll();
        setAppointments(data);
      } catch (error) {
        console.error('Failed to fetch appointments', error);
      } finally {
        setLoading(false);
      }
    };
    fetchAppointments();
  }, []);

  const columns = [
    { field: 'id', headerName: 'ID', width: 70 },
    { 
      field: 'customer', 
      headerName: 'Customer', 
      width: 200,
      valueGetter: (params) => `${params.row.customer?.firstName || ''} ${params.row.customer?.lastName || ''}`
    },
    { 
      field: 'vehicle', 
      headerName: 'Vehicle', 
      width: 200,
      valueGetter: (params) => `${params.row.vehicle?.make || ''} ${params.row.vehicle?.model || ''} (${params.row.vehicle?.licensePlate || ''})`
    },
    { field: 'appointmentDate', headerName: 'Date', width: 120 },
    { field: 'appointmentTime', headerName: 'Time', width: 120 },
    { field: 'serviceType', headerName: 'Service', width: 150 },
    { 
      field: 'status', 
      headerName: 'Status', 
      width: 150,
      renderCell: (params) => <StatusChip status={params.row.status} />
    },
  ];

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Appointments</Typography>
      <DataTable 
        rows={appointments} 
        columns={columns} 
        loading={loading}
        defaultSortModel={[{ field: 'appointmentDate', sort: 'desc' }]}
      />
    </Box>
  );
};

export default AppointmentsPage;
