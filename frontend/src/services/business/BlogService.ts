import { ContextService } from '@/services/ContextService'
import NotificationService from "@/services/common/NotificationService";
import type { Axios } from "axios";
import type { Router } from "vue-router";
import type HttpCallback from '@/utils/HttpCallback'
import blogs from './demoData/blogs.json';
import {$t } from "@/plugins/i18n";
import { BLOGS_PATH } from '@/settings/backend-routes';
import axiosStorageInstance from '@/plugins/axios-storage';

export default class BlogService extends ContextService {
  private router:Router;
  constructor(app: any,router:Router) {
      super(app);
      this.router = router;
  }

  public getBlogs(callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();

    this.axios.get(`${BLOGS_PATH}`)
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

  public getBlogByIdR2(id: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    axiosStorageInstance.get(`/blogs/${id}.json`)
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

  public getBlogById(id: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    axiosStorageInstance.get(`${BLOGS_PATH}/${id}`)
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
  public saveBlog(blog: any, callback: HttpCallback, link?: string) {
    this.getApp().blockScreen();
    this.axios.post(BLOGS_PATH, blog)
      .then(response => {
          NotificationService.successSwal('Success', $t('BLOG.CREATED_SUCCES'));
          let redirection = link?link:'/blogs';
          if(this.router) {
            this.router.push(redirection);
            return;
          }
          window.location.href = redirection;
      })
      .catch(error => {
        NotificationService.errorSwal('Error',error.response.data?.message);
      }).finally(()=>{
        this.getApp().releaseScreen();
      });
  }

  public editBlog(blog: any, idBlog: number) {
    this.getApp().blockScreen();
    this.axios.post(`${BLOGS_PATH}/${idBlog}`, blog)
      .then(response => {
          NotificationService.successSwal('Success', $t('BLOG.MODIFIED_SUCCES'));
      })
      .catch(error => {
        NotificationService.errorSwal('Error',error.response.data?.message);
      }).finally(()=>{
        this.getApp().releaseScreen();
      });
  }

  public deleteBlog(id: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.delete(`${BLOGS_PATH}/${id}`)
      .then(response => {
        NotificationService.successSwal('Success', $t('BLOG.DELETED_SUCCES'));
        if (callback) {
          callback?.onSuccess(response.data);
        }
      })
      .catch(error => {
        NotificationService.errorSwal('Error', error.response.data?.message);
        if (callback) {
          callback?.onError(error);
        }
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }
}