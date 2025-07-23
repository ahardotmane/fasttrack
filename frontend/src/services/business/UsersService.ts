import { ContextService } from '@/services/ContextService';
import type HttpCallback from '@/utils/HttpCallback';
import { USERS_PATH } from '@/settings/backend-routes';
import type { Axios } from "axios";
import {$t } from "@/plugins/i18n";
import users from './demoData/users.json';
import NotificationService from '../common/NotificationService';

export default class UsersService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getUsers(callback: HttpCallback){
      this.getApp().blockScreen();
      callback?.beforeSend();
      this.axios.get(`${USERS_PATH}`)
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
  };

  public changeStatus(id: number, active: boolean, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.patch(`${USERS_PATH}/${id}/toggle-status`)
      .then(response => {
        if (callback) {
          callback.onSuccess(response.data);
        }
        NotificationService.success($t('USER.MODIFICATION_SUCCEED'));
      })
      .catch(error => {
        if (callback) {
          callback.onError(error);
        }
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  public editUser(user: any, idUser: number) {
    this.getApp().blockScreen();
    this.axios.put(`${USERS_PATH}/${idUser}`, user)
      .then(response => {
        NotificationService.successSwal('Success', $t('USER.MODIFICATION_SUCCEED'));
      }) 
      .catch(error => {
        NotificationService.errorSwal('Error', error.response.data?.message);
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  public addUser(user: any, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.post(USERS_PATH, user)
      .then(response => {
        NotificationService.successSwal('Success', $t('USER.ADDED_SUCCES'));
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

}