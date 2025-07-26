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

  public getBookings(callback: HttpCallback) {
    return booking; // For demo purposes, returning static data
    this.getApp().blockScreen();
    this.axios.get(BOOKINGS_PATH).then(response => {
        callback.onSuccess(response.data); 
      }).catch(error => {   
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
      }
    );
  };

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
    this.axios.post(`${BOOKINGS_PATH}/${idBooking}`, booking)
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