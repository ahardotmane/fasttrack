import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import booking from './demoData/booking.json';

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
  
}