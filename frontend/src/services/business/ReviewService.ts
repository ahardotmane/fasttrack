import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import NotificationService from "@/services/common/NotificationService";
import type { Axios } from "axios";
import type { Router } from "vue-router";
import {$t } from "@/plugins/i18n";
import { REVIEWS_PATH } from '@/settings/backend-routes';

export default class ReviewService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getReviews(callback?: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.get(`${REVIEWS_PATH}`)
    .then(response => {
      callback?.onSuccess(response.data);  
    }).catch(error => {
      callback?.onError(error);
    }).finally(() => {
      this.getApp().releaseScreen();
      callback?.onComplete();
    });
  };

  public hideUnhideReview(reviewId: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.delete(`${REVIEWS_PATH}/${reviewId}`)
      .then(response => {
        callback.onSuccess(response.data);
      }).catch(error => {
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
      }); 
  }

  getReviewsUnblocking(callback: HttpCallback){
    callback.beforeSend();
    this.axios.get(`${REVIEWS_PATH}`)
      .then(response => {
        callback.onSuccess(response.data);
      }).catch(error => {
          callback.onError(error);
      }).finally(() => {
        callback.onComplete();
      });
  }
  updateReview(reviewId: number, reviewData: any, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.put(`${REVIEWS_PATH}/${reviewId}`, reviewData)
      .then(response => {
        callback.onSuccess(response.data);
      }).catch(error => {
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  };
  
}