import axios from 'axios';
const api = axios.create({ baseURL: 'http://localhost:8080/api' });
api.interceptors.request.use(config => {
  const token = localStorage.getItem('token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});
api.interceptors.response.use(r => r, error => {
  if (error.response?.status === 401) window.location.href = '/login';
  if (error.response?.status === 403) window.location.href = '/unauthorized';
  return Promise.reject(error);
});
export default api;
