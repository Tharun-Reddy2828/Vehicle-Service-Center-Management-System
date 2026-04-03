import api from './api';

const inventoryService = {
  getAll: () => api.get('/inventory').then(r => r.data),
  getById: (id) => api.get(`/inventory/${id}`).then(r => r.data),
  getLowStock: () => api.get('/inventory/low-stock').then(r => r.data),
  search: (q) => api.get(`/inventory/search?q=${q}`).then(r => r.data),
  getByCategory: (cat) => api.get(`/inventory/category/${cat}`).then(r => r.data),
  create: (data) => api.post('/inventory', data).then(r => r.data),
  update: (id, data) => api.put(`/inventory/${id}`, data).then(r => r.data),
  updateStock: (id, quantityChange) => api.put(`/inventory/${id}/stock`, { quantityChange }).then(r => r.data),
  delete: (id) => api.delete(`/inventory/${id}`),
};

export default inventoryService;
