import { ContextService } from '@/services/ContextService';
import type HttpCallback from '@/utils/HttpCallback';  
import NotificationService from "@/services/common/NotificationService";
import {$t } from "@/plugins/i18n";

import booking from './demoData/booking.json';
import { MY_BOOKINGS_PATH, BOOKINGS_PATH} from '@/settings/backend-routes';

export default class MyOrdersService extends ContextService {
  constructor(app: any) {
    super(app)
  }
  public getOrderById(id: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    callback.beforeSend();
    this.axios.get(`${BOOKINGS_PATH}/${id}`)
    //this.axios.get(`https://0a8bc6e0-c163-41ed-b50c-44bc8aaa8af4.mock.pstmn.io//api/bookings/${id}`)
    .then(response => {
       callback.onSuccess(response.data);
    })
    .catch(error => {
      callback.onError(error);
    })
    .finally(() => {
      this.getApp().releaseScreen();
      callback.onComplete();
    });

};

  public getPublicOrder(callback: HttpCallback){
        this.getApp().blockScreen();
        callback.beforeSend();
        this.axios.get(`${MY_BOOKINGS_PATH}`)
       // this.axios.get('https://0a8bc6e0-c163-41ed-b50c-44bc8aaa8af4.mock.pstmn.io//api/bookings/my-booking')
          .then(response => {
            callback.onSuccess(response.data);
          })
          .catch(error => {
              callback.onError(error);
            }
          )
          .finally(() => {
           this.getApp().releaseScreen();
          callback.onComplete();
      });
    };

  public changeStatus(id: number, status: string, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.patch(`${BOOKINGS_PATH}/${id}/status`, { status })
      .then(response => {
        if (callback) {
          callback.onSuccess(response.data);
        }
      })
      .catch(error => {
       
          callback.onError(error);
  
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  };


}


