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
    callback.beforeSend();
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

  public getBlogById(id: any, callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.get(`${BLOGS_PATH}/${id}`)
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

  public saveAdminBlog(formData: any, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.post(BLOGS_PATH, formData, {
      headers: {  'Content-Type': 'multipart/form-data' }
    }).then(response => { callback?.onSuccess(response.data); })
    .catch(error => { callback?.onError(error); })
    .finally(()=>{ this.getApp().releaseScreen(); }); 
  }

  public editAdminBlog(formData: any, idBlog: String,callback: HttpCallback ) {
    this.getApp().blockScreen();

    this.axios.post(`${BLOGS_PATH}/${idBlog}`, formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    }).then(response => { callback.onSuccess(response.data); })
    .catch(error => { callback.onError(error); })
    .finally(()=>{ this.getApp().releaseScreen(); });
  }

  public deleteBlog(id: String, callback: HttpCallback) {
    this.getApp().blockScreen();
    callback.beforeSend();
    this.axios.delete(`${BLOGS_PATH}/${id}`)
      .then(response => { callback?.onSuccess(response.data); })
      .catch(error => { callback?.onError(error); })
      .finally(() => { 
        this.getApp().releaseScreen(); 
        callback.onComplete();
      });
  }
}