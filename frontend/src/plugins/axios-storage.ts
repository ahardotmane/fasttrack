import { R2_URL } from '@/config/env';
import axios from 'axios';

// R2 Storage Axios Instance (without interceptors for public data)
const axiosStorageInstance = axios.create({
  baseURL: R2_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  }
  
});

export default axiosStorageInstance;