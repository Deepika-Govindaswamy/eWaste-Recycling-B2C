import axios from 'axios';
import { ElMessage } from 'element-plus';
import { useTokenStore } from '@/stores/token.js';
import router from '@/router';

const baseURL = '/api';
const instance = axios.create({ baseURL });

// ✅ 请求拦截器（加 token）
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

// ✅ 响应拦截器
instance.interceptors.response.use(
  (response) => {
    // 只处理状态码为 200 的情况
    if (response.status === 200) {
      return response.data;
    } else {
      ElMessage.error(response.data?.msg || 'Request failed');
      return Promise.reject(response);
    }
  },
  (error) => {
    // 响应错误时，如 400、401、500 等
    if (error.response) {
      const status = error.response.status;
      const message = error.response.data || 'Server Error';

      if (status === 401) {
        ElMessage.error('Please login first');
        router.push('/login');
      } else {
        ElMessage.error(message); // 这里就能拿到后端返回的错误信息
      }

      return Promise.reject(error);
    } else {
      ElMessage.error('Network Error');
      return Promise.reject(error);
    }
  }
);
export default instance;