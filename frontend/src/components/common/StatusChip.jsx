import React from 'react';
import { Chip } from '@mui/material';

const getStatusColor = (status) => {
  switch (status) {
    case 'COMPLETED':
    case 'PAID':
    case 'CONFIRMED':
      return 'success';
    case 'IN_PROGRESS':
    case 'SCHEDULED':
    case 'PARTIAL':
      return 'info';
    case 'PENDING':
      return 'warning';
    case 'CANCELLED':
    case 'REFUNDED':
      return 'error';
    default:
      return 'default';
  }
};

const formatStatus = (status) => {
  if (!status) return '';
  return status.replace('_', ' ');
};

const StatusChip = ({ status }) => {
  return (
    <Chip
      label={formatStatus(status)}
      color={getStatusColor(status)}
      size="small"
      sx={{ fontWeight: 'bold' }}
    />
  );
};

export default StatusChip;
