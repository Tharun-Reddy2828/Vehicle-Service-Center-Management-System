import api from './api';

const customerService = {
  getAll: () => api.get('/customers').then(r => r.data),
  getById: (id) => api.get(`/customers/${id}`).then(r => r.data),
  search: (q) => api.get(`/customers/search?q=${q}`).then(r => r.data),
  create: (data) => api.post('/customers', data).then(r => r.data),
  update: (id, data) => api.put(`/customers/${id}`, data).then(r => r.data),
  delete: (id) => api.delete(`/customers/${id}`),

  // Vehicles
  getVehicles: (customerId) => api.get(`/customers/${customerId}/vehicles`).then(r => r.data),
  addVehicle: (customerId, data) => api.post(`/customers/${customerId}/vehicles`, data).then(r => r.data),
  updateVehicle: (vehicleId, data) => api.put(`/customers/vehicles/${vehicleId}`, data).then(r => r.data),
  deleteVehicle: (vehicleId) => api.delete(`/customers/vehicles/${vehicleId}`),
};

export default customerService;
