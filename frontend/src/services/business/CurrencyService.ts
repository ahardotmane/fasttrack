import { ContextService } from '@/services/ContextService';
import axiosStorageInstance from '@/plugins/axios-storage';
import type HttpCallback from '@/utils/HttpCallback';
import currency from './demoData/currency.json'

export default class CurrencyService extends ContextService {
  constructor(app: any) {
      super(app);
  }

  public getCurrencies(callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    axiosStorageInstance.get(`/currency.json`)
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