import React, { useState, useEffect } from 'react';
import { Box, Typography } from '@mui/material';
import DataTable from '../components/common/DataTable';
import inventoryService from '../services/inventoryService';

const InventoryPage = () => {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchInventory = async () => {
      try {
        const data = await inventoryService.getAll();
        setItems(data);
      } catch (error) {
        console.error('Failed to fetch inventory', error);
      } finally {
        setLoading(false);
      }
    };
    fetchInventory();
  }, []);

  const columns = [
    { field: 'partNumber', headerName: 'Part #', width: 100 },
    { field: 'partName', headerName: 'Name', width: 200 },
    { field: 'category', headerName: 'Category', width: 150 },
    { field: 'quantity', headerName: 'Stock', width: 100 },
    { field: 'reorderLevel', headerName: 'Reorder At', width: 120 },
    { 
      field: 'unitPrice', 
      headerName: 'Unit Price', 
      width: 120,
      valueGetter: (params) => `$${params.row.unitPrice || 0}`
    },
    { field: 'location', headerName: 'Location', width: 120 },
  ];

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Inventory Management</Typography>
      <DataTable 
        rows={items} 
        columns={columns} 
        loading={loading}
      />
    </Box>
  );
};

export default InventoryPage;
