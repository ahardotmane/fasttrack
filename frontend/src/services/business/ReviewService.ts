import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import NotificationService from "@/services/common/NotificationService";
import type { Axios } from "axios";
import type { Router } from "vue-router";
import {$t } from "@/plugins/i18n";
import reviews from './demoData/reviews.json';
import { REVIEWS_PATH } from '@/settings/backend-routes';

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

  public hideUnhideReview(reviewId: number, review: any, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.patch(`${REVIEWS_PATH}/${reviewId}/hide`, review)
      .then(response => {
        if (review.isHidden) {
          NotificationService.successSwal('Success', $t('REVIEWS.HIDDEN_SUCCES'));
        } else {
          NotificationService.successSwal('Success', $t('REVIEWS.UNHIDDEN_SUCCES'));
        }
      })
      .catch(error => {
          NotificationService.errorSwal('Error',error.response.data?.message);
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  getReviewsUnblocking(callback: HttpCallback){
    callback.beforeSend();
    this.axios.get(`${REVIEWS_PATH}`)
      .then(response => {
        callback.onSuccess(response.data);
      })
      .catch(error => {
          callback.onError(error);
      }).finally(() => {
        callback.onComplete();
      });
  }
  
}