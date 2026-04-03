import api from './api';

const serviceRecordService = {
  getAll: () => api.get('/services').then(r => r.data),
  getById: (id) => api.get(`/services/${id}`).then(r => r.data),
  getByVehicle: (vehicleId) => api.get(`/services/vehicle/${vehicleId}`).then(r => r.data),
  getByCustomer: (customerId) => api.get(`/services/customer/${customerId}`).then(r => r.data),
  getByStatus: (status) => api.get(`/services/status/${status}`).then(r => r.data),
  create: (data) => api.post('/services', data).then(r => r.data),
  update: (id, data) => api.put(`/services/${id}`, data).then(r => r.data),
  updateStatus: (id, status) => api.put(`/services/${id}/status`, { status }).then(r => r.data),
};

export default serviceRecordService;
