import api from './api';

const billingService = {
  getAllInvoices: () => api.get('/billing/invoices').then(r => r.data),
  getInvoiceById: (id) => api.get(`/billing/invoices/${id}`).then(r => r.data),
  getByCustomer: (customerId) => api.get(`/billing/invoices/customer/${customerId}`).then(r => r.data),
  generateInvoice: (serviceRecordId) => api.post(`/billing/invoices/generate/${serviceRecordId}`).then(r => r.data),
  addPayment: (invoiceId, data) => api.post(`/billing/invoices/${invoiceId}/payments`, data).then(r => r.data),
  getPayments: (invoiceId) => api.get(`/billing/invoices/${invoiceId}/payments`).then(r => r.data),
};

export default billingService;
