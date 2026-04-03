import React, { useState, useEffect } from 'react';
import { Box, Typography } from '@mui/material';
import DataTable from '../components/common/DataTable';
import StatusChip from '../components/common/StatusChip';
import serviceRecordService from '../services/serviceRecordService';

const ServicesPage = () => {
  const [records, setRecords] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchRecords = async () => {
      try {
        const data = await serviceRecordService.getAll();
        setRecords(data);
      } catch (error) {
        console.error('Failed to fetch service records', error);
      } finally {
        setLoading(false);
      }
    };
    fetchRecords();
  }, []);

  const columns = [
    { field: 'id', headerName: 'Job ID', width: 90 },
    { 
      field: 'vehicle', 
      headerName: 'Vehicle', 
      width: 200,
      valueGetter: (params) => `${params.row.vehicle?.make || ''} ${params.row.vehicle?.model || ''} (${params.row.vehicle?.licensePlate || ''})`
    },
    { field: 'serviceType', headerName: 'Service Type', width: 180 },
    { field: 'mechanicName', headerName: 'Mechanic', width: 150 },
    { 
      field: 'totalCost', 
      headerName: 'Total Cost', 
      width: 120,
      valueGetter: (params) => `$${params.row.totalCost || 0}`
    },
    { 
      field: 'status', 
      headerName: 'Status', 
      width: 150,
      renderCell: (params) => <StatusChip status={params.row.status} />
    },
    { 
      field: 'date', 
      headerName: 'Date created', 
      width: 180,
      valueGetter: (params) => new Date(params.row.createdAt).toLocaleDateString()
    },
  ];

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Service Records (Job Cards)</Typography>
      <DataTable 
        rows={records} 
        columns={columns} 
        loading={loading}
      />
    </Box>
  );
};

export default ServicesPage;
