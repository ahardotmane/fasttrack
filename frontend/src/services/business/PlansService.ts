import { ContextService } from '@/services/ContextService';
import type HttpCallback from '@/utils/HttpCallback';
import { BOOKINGS_PATH } from '@/settings/backend-routes';
import axiosStorageInstance from '@/plugins/axios-storage';

export default class PlansService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getPlans(callback: HttpCallback) {
    callback.beforeSend();
    this.axios.get(`${BOOKINGS_PATH}/plans`)
    .then(response => {
        callback.onSuccess(response.data); 
      }).catch(error => {   
        callback.onError(error);
      }).finally(() => {
        callback.onComplete();
      }
    );
  };

  public getPlansDescription(callback: HttpCallback) {
    callback?.beforeSend();
    axiosStorageInstance.get(`/plans.json`)
      .then(response => {
        callback?.onSuccess(response.data);
      })
      .catch(error => {
        callback?.onError(error);
      })
      .finally(() => {
        callback?.onComplete();
      });
  }
  
}