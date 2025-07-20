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

  public getBookings(){
    try {
      const data = booking;
      return data;
    } catch (error) {
      console.error('Error loading booking:', error);
      return [];
    }
  };

  public changeStatus(id: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.patch(`${BOOKINGS_PATH}/${id}`)
      .then(response => {
        NotificationService.successSwal('Success', $t('BOOKING.MODIFICATION_SUCCEED'));
        if (callback) {
          callback.onSuccess(response.data);
        }
      })
      .catch(error => {
        NotificationService.errorSwal('Error', error.response.data?.message);
        if (callback) {
          callback.onError(error);
        }
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  public editBooking(booking: any, idBooking: number) {
    this.getApp().blockScreen();
    this.axios.post(`${BOOKINGS_PATH}/${idBooking}`, booking)
      .then(response => {
          NotificationService.successSwal('Success', $t('BOOKING.MODIFICATION_SUCCEED'));
      }) 
      .catch(error => {
        NotificationService.errorSwal('Error',error.response.data?.message);
      }).finally(()=>{
        this.getApp().releaseScreen();
      });
  }
  
}