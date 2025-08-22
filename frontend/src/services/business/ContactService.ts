import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import { CONTACT_PATH } from '@/settings/backend-routes';

export default class ContactService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public sendContact(callback: HttpCallback,data:any){
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.post(CONTACT_PATH,data)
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