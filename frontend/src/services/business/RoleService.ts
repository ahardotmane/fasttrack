import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import NotificationService from "@/services/common/NotificationService";
import type { Axios } from "axios";
import { ROLES_PATH } from '@/settings/backend-routes';

export default class RoleService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getRoles(callback: HttpCallback) {
    this.getApp().blockScreen();
    callback.beforeSend();
    this.axios.get(`${ROLES_PATH}`)
    .then(response => {
      callback?.onSuccess(response.data);  
    }).catch(error => {
      callback?.onError(error);
    }).finally(() => {
      this.getApp().releaseScreen();
      callback.onComplete();
    });
  };

  public changeStatus(id: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.patch(`${ROLES_PATH}/${id}/active`)
      .then(response => {
        callback.onSuccess(response.data);
      }).catch(error => {
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  public editRole(role: any, idRole: number, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.put(`${ROLES_PATH}/${idRole}`, role)
      .then(response => {
        callback.onSuccess(response.data);
      }).catch(error => {
        callback.onError(error);  
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  public addRole(role: any, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.post(ROLES_PATH, role)
      .then(response => {
        callback.onSuccess(response.data);
      }).catch(error => {
        callback.onError(error);
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }
  
  
}