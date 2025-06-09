import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import reviews from './demoData/reviews.json';

export default class ReviewService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getReviews(){
    try {
      const data = reviews;
      return data;
    } catch (error) {
      console.error('Error loading booking:', error);
      return [];
    }
  };
  
}