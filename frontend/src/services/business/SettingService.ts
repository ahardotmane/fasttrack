import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import settings from './demoData/settings.json'
import { SETTINGS_PATH, USERS_PATH } from '@/settings/backend-routes';
import NotificationService from '../common/NotificationService';
import type { Axios } from "axios";
import {$t } from "@/plugins/i18n";

export default class SettingService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getSetting(){
    try {
      const data = settings;
      return data;
    } catch (error) {
      console.error('Error loading roles:', error);
      return [];
    }
  };

  // New method to fetch public settings from API
  public getPublicSettings(callback: HttpCallback) {
    this.axios.get('https://fasttrack-app-f97fd32bffc8.herokuapp.com/api/settings/public')
      .then(response => {
        if (callback) {
          callback.onSuccess(response.data);
        }
      })
      .catch(error => {
        console.error('Error fetching public settings:', error);
        NotificationService.errorSwal('Error', 'Failed to load contact information');
        if (callback) {
          callback.onError(error);
        }
      });
  }

  public changeSetting(setting: any, callback: HttpCallback) {
      this.getApp().blockScreen();
      this.axios.post(SETTINGS_PATH, setting)
        .then(response => {
          NotificationService.successSwal('Success', $t('SETTINGS.SUCCES'));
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