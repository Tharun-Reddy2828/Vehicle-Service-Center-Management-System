import React, { useState, useEffect } from 'react';
import { Box, Typography } from '@mui/material';
import DataTable from '../components/common/DataTable';
import StatusChip from '../components/common/StatusChip';
import billingService from '../services/billingService';

const BillingPage = () => {
  const [invoices, setInvoices] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchInvoices = async () => {
      try {
        const data = await billingService.getAllInvoices();
        setInvoices(data);
      } catch (error) {
        console.error('Failed to fetch invoices', error);
      } finally {
        setLoading(false);
      }
    };
    fetchInvoices();
  }, []);

  const columns = [
    { field: 'invoiceNumber', headerName: 'Invoice #', width: 150 },
    { 
      field: 'customer', 
      headerName: 'Customer', 
      width: 200,
      valueGetter: (params) => `${params.row.customer?.firstName || ''} ${params.row.customer?.lastName || ''}`
    },
    { 
      field: 'totalAmount', 
      headerName: 'Total Amount', 
      width: 130,
      valueGetter: (params) => `$${params.row.totalAmount || 0}`
    },
    { 
      field: 'paymentStatus', 
      headerName: 'Status', 
      width: 150,
      renderCell: (params) => <StatusChip status={params.row.paymentStatus} />
    },
    { 
      field: 'dueDate', 
      headerName: 'Due Date', 
      width: 150,
      valueGetter: (params) => params.row.dueDate ? new Date(params.row.dueDate).toLocaleDateString() : ''
    },
  ];

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Billing & Invoices</Typography>
      <DataTable 
        rows={invoices} 
        columns={columns} 
        loading={loading}
      />
    </Box>
  );
};

export default BillingPage;
