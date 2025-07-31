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
  constructor(app: any) {
      super(app);
  }


  public getBlogs(callback: HttpCallback) {
    callback.beforeSend();
    this.getApp().blockScreen();
    this.axios.get(BLOGS_PATH)
      .then(response => {
        callback?.onSuccess(response.data);
      })
      .catch(error => {
        callback?.onError(error);
      })
      .finally(() => {
        this.getApp().releaseScreen();
        callback.onComplete();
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

  public saveAdminBlog(blog: any, callback: HttpCallback, link?: string) {
    this.getApp().blockScreen();
    this.axios.post(BLOGS_PATH, blog)
      .then(response => { callback?.onSuccess(response.data); })
      .catch(error => { callback?.onError(error); })
      .finally(()=>{ this.getApp().releaseScreen(); });
  }

  public editAdminBlog(blog: any, idBlog: number,callback: HttpCallback ) {
    this.getApp().blockScreen();
    this.axios.post(`${BLOGS_PATH}/${idBlog}`, blog)
      .then(response => { callback.onSuccess(response.data); })
      .catch(error => { callback.onError(error); })
      .finally(()=>{ this.getApp().releaseScreen(); });
  }

  public deleteBlog(id: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.delete(`${BLOGS_PATH}/${id}`)
      .then(response => { callback?.onSuccess(response.data); })
      .catch(error => { callback?.onError(error); })
      .finally(() => { this.getApp().releaseScreen(); });
  }
}