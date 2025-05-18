import { BASE_URL } from '@/config/env';
import SessionService from '@/services/common/SessionService';
import NotificationService from '@/services/common/NotificationService';
import axios from 'axios';

const handleResponseError=(error,data)=>{
    if(error?.response?.status===401)
    {
        SessionService.destroySession();
        return;
    }
    if(data?.message)
    {
        NotificationService.error(data["message"]);
    }
}

const axiosPlugin = {
  install(app:any) {
    axios.interceptors.request.use((config:any) => {
      if(SessionService.isExpired())
        SessionService.destroySession();
      if(SessionService.isAuthenticated()){
        const authToken = SessionService.generateToken();
        config.headers[SessionService.getHeader()??"Authorization"] = authToken;
      }
      config.headers["Accept-Language"] = localStorage.getItem("lang")??'en';
      return config;
    });
    axios.interceptors.response.use((response:any) => {
      return response;
    },(error:any)=>{
      const data = error.response?.data;
      if(['arraybuffer','blob'].includes(error.response?.config?.responseType)){
        try{
          const parsedBody = JSON.parse(String.fromCharCode.apply(null, new Uint8Array(data)));
          handleResponseError(error,parsedBody);
        }catch(e){
          //None
        }
        return;
      }
      handleResponseError(error,data);
      throw error;
    });
    axios.defaults.baseURL = BASE_URL;
    app.config.globalProperties.$axios = axios;
  },
};

export default axiosPlugin;