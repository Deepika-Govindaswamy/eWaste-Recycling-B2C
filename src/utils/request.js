import axios from 'axios';
import { ElMessage } from 'element-plus';
import { useTokenStore } from '@/stores/token.js';
import router from '@/router';

const baseURL = '/proxy';
const instance = axios.create({ baseURL });

instance.interceptors.request.use(
  (config) => {
    const tokenStore = useTokenStore();
    if (tokenStore.token) {
      config.headers.Authorization = tokenStore.token;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

instance.interceptors.response.use(
  (response) => {
    if (response.status === 200) {
      return response.data;
    } else {
      ElMessage.error(response.data?.msg || 'Request failed');
      return Promise.reject(response);
    }
  },
  (error) => {
    if (error.response) {
      const status = error.response.status;
      const message = error.response.data || 'Server Error';

      if (status === 401) {
        ElMessage.error('Please login first');
        router.push('/login');
      } else {
        ElMessage.error(message); 
      }

      return Promise.reject(error);
    } else {
      ElMessage.error('Network Error');
      return Promise.reject(error);
    }
  }
);
export default instance;