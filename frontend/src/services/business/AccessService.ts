import { ContextService } from '@/services/ContextService';
import type HttpCallback from '@/utils/HttpCallback';
import access from './demoData/access.json';
import { ROLES_PATH } from '@/settings/backend-routes';

export default class AccessService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getAccess(callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.get(`${ROLES_PATH}/privileges`)
    .then(response => {
      callback?.onSuccess(response.data);  
    }).catch(error => {
      callback?.onError(error);
    }).finally(() => {
      this.getApp().releaseScreen();
    });
  };
}