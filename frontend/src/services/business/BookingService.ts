import { ContextService } from '@/services/ContextService';
import NotificationService from "@/services/common/NotificationService";
import type HttpCallback from '@/utils/HttpCallback';
import type { Axios } from "axios";
import {$t } from "@/plugins/i18n";
import booking from './demoData/booking.json';
import { BOOKINGS_PATH } from '@/settings/backend-routes';

export default class BookingService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public book(callback: HttpCallback,data) {
    this.getApp().blockScreen();
    callback.beforeSend();
    this.axios.post(BOOKINGS_PATH,data)
    .then(response => {
        callback.onSuccess(response.data); 
      }).catch(error => {   
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
        callback.onComplete();
      }
    );
  };

  public getBookings(callback: HttpCallback) {
    this.getApp().blockScreen();
    callback.beforeSend();
    this.axios.get(BOOKINGS_PATH).then(response => {
        callback.onSuccess(response.data); 
      }).catch(error => {   
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
        callback.onComplete();
      }
    );
  };

  public getBookingById(callback: HttpCallback,id) {
    this.getApp().blockScreen();
    callback.beforeSend();
    this.axios.get(`${BOOKINGS_PATH}/${id}`).then(response => {
        callback.onSuccess(response.data); 
      }).catch(error => {   
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
        callback.onComplete();
      }
    );
  };

  public getMyBooking(callback: HttpCallback){
    this.getApp().blockScreen();
    callback.beforeSend();
    this.axios.get(`${BOOKINGS_PATH}/my-booking`).then(response => {
        callback.onSuccess(response.data); 
      }).catch(error => {   
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
        callback.onComplete();
      }
    );
  }

  public toggleActive(id: number, isActive: boolean, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.patch(`${BOOKINGS_PATH}/${id}/active`, null, {
      params: { active: isActive } }
    ).then(response => {
        callback.onSuccess(response.data);
      }).catch(error => {
       callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  public editAdminBooking(booking: any, idBooking: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.put(`${BOOKINGS_PATH}/${idBooking}`, booking)
      .then(response => {
        callback.onSuccess(response.data);
      }) 
      .catch(error => {
        callback.onError(error);
      }).finally(()=>{
        this.getApp().releaseScreen();
      });
  }
  
}