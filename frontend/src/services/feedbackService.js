import api from './api';

const feedbackService = {
  getAll: () => api.get('/feedback').then(r => r.data),
  getByCustomer: (customerId) => api.get(`/feedback/customer/${customerId}`).then(r => r.data),
  getAverageRating: () => api.get('/feedback/average-rating').then(r => r.data),
  create: (data) => api.post('/feedback', data).then(r => r.data),
};

export default feedbackService;
