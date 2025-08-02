import { ContextService } from '@/services/ContextService';
import type HttpCallback from '@/utils/HttpCallback';
import { TICKETS_PATH } from '@/settings/backend-routes';
import type { Axios } from "axios";
import tickets from './demoData/tickets.json';
export default class TicketService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getTickets(callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.get(`${TICKETS_PATH}/all`)
      .then(response => { callback?.onSuccess(tickets); })
      .catch(error => { callback?.onError(error); })
      .finally(() => {
        this.getApp().releaseScreen();
        callback?.onComplete();
      });
  };

}