import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import { ASSETS_PATH } from '@/settings/backend-routes';

export default class AssetsService extends ContextService {
  constructor(app: any) {
      super(app);
  }

  public getAssets(callback: HttpCallback) {
    callback.beforeSend();
    this.getApp().blockScreen();
    this.axios.get(ASSETS_PATH)
      .then(response => {
        callback?.onSuccess(response.data);
      })
      .catch(error => {
        callback?.onError(error);
      })
      .finally(() => {
        this.getApp().releaseScreen();
        callback.onComplete();
      });
  }

  deleteAsset(callback: HttpCallback,key) {
    callback.beforeSend();
    this.getApp().blockScreen();
    this.axios.delete(`${ASSETS_PATH}?key=${key}`)
      .then(response => {
        callback?.onSuccess(response.data);
      })
      .catch(error => {
        callback?.onError(error);
      })
      .finally(() => {
        this.getApp().releaseScreen();
        callback.onComplete();
      });
  }
}