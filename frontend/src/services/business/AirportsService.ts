import { ContextService } from '@/services/ContextService';
import axiosStorageInstance from '@/plugins/axios-storage';
import type HttpCallback from '@/utils/HttpCallback';

export default class AirportsService extends ContextService {
  constructor(app: any) {
      super(app);
  }

  public getAirports(callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    axiosStorageInstance.get(`/airports.json`)
      .then(response => {
        callback?.onSuccess(response.data);
      })
      .catch(error => {
        callback?.onError(error);
      })
      .finally(() => {
        this.getApp().releaseScreen();
        callback?.onComplete();
      });
  }
}