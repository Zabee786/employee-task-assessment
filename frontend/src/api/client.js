import axios from 'axios';

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'https://employee-task-assessment.onrender.com';

const api = axios.create({
  baseURL: `${API_BASE_URL}/api`,
});

api.interceptors.request.use(config => {
  const token = localStorage.getItem('token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

api.interceptors.response.use(
  response => response,
  error => {
    if (error.response?.status === 401) window.location.href = '/login';
    // 403 (forbidden) should send the user to login now that Unauthorized page was removed
    if (error.response?.status === 403) window.location.href = '/login';
    return Promise.reject(error);
  }
);

export default api;