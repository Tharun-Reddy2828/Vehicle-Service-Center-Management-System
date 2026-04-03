import api from './api';

const appointmentService = {
  getAll: () => api.get('/appointments').then(r => r.data),
  getById: (id) => api.get(`/appointments/${id}`).then(r => r.data),
  getByCustomer: (customerId) => api.get(`/appointments/customer/${customerId}`).then(r => r.data),
  getByDate: (date) => api.get(`/appointments/date/${date}`).then(r => r.data),
  getByStatus: (status) => api.get(`/appointments/status/${status}`).then(r => r.data),
  create: (data) => api.post('/appointments', data).then(r => r.data),
  update: (id, data) => api.put(`/appointments/${id}`, data).then(r => r.data),
  updateStatus: (id, status) => api.put(`/appointments/${id}/status`, { status }).then(r => r.data),
  delete: (id) => api.delete(`/appointments/${id}`),
};

export default appointmentService;
