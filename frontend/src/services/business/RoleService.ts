import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import NotificationService from "@/services/common/NotificationService";
import type { Axios } from "axios";
import {$t } from "@/plugins/i18n";
import roles from './demoData/roles.json';
import { ROLES_PATH } from '@/settings/backend-routes';

export default class RoleService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getRoles(){
    try {
      const data = roles;
      return data;
    } catch (error) {
      console.error('Error loading roles:', error);
      return [];
    }
  };

  public changeStatus(id: number, callback: HttpCallback) {
      this.getApp().blockScreen();
      this.axios.patch(`${ROLES_PATH}/${id}`)
        .then(response => {
          NotificationService.successSwal('Success', $t('ROLE.MODIFICATION_SUCCEED'));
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

  public editRole(role: any, idRole: number) {
    this.getApp().blockScreen();
    this.axios.put(`${ROLES_PATH}/${idRole}`, role)
      .then(response => {
          NotificationService.successSwal('Success', $t('ROLE.MODIFICATION_SUCCEED'));
      }) 
      .catch(error => {
        NotificationService.errorSwal('Error', error.response.data?.message);
      }).finally(() => {
        this.getApp().releaseScreen();
      });
  }

  public addRole(role: any, callback: HttpCallback) {
    this.getApp().blockScreen();
    this.axios.post(ROLES_PATH, role)
      .then(response => {
        NotificationService.successSwal('Success', $t('ROLE.ADDED_SUCCES'));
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