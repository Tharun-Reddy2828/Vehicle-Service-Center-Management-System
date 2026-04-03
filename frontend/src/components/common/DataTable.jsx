import React from 'react';
import { DataGrid, GridToolbar } from '@mui/x-data-grid';
import { Box, Paper } from '@mui/material';

const DataTable = ({ rows, columns, loading, defaultSortModel }) => {
  return (
    <Paper elevation={0} sx={{ height: 500, width: '100%', border: '1px solid #e0e0e0' }}>
      <DataGrid
        rows={rows}
        columns={columns}
        loading={loading}
        components={{ Toolbar: GridToolbar }}
        componentsProps={{
          toolbar: {
            showQuickFilter: true,
            quickFilterProps: { debounceMs: 500 },
          },
        }}
        initialState={{
          pagination: {
            paginationModel: { pageSize: 10, page: 0 },
          },
          sorting: {
            sortModel: defaultSortModel || [],
          },
        }}
        pageSizeOptions={[5, 10, 25, 50]}
        disableRowSelectionOnClick
        sx={{
          border: 'none',
          '& .MuiDataGrid-cell:focus': { outline: 'none' },
          '& .MuiDataGrid-row:hover': { backgroundColor: 'rgba(0,0,0,0.02)' },
        }}
      />
    </Paper>
  );
};

export default DataTable;
