import api from './api';

const authService = {
  login: async (username, password) => {
    const res = await api.post('/auth/login', { username, password });
    return res.data;
  },

  register: async (data) => {
    const res = await api.post('/auth/register', data);
    return res.data;
  },
};

export default authService;
