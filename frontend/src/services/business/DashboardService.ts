import { ContextService } from '@/services/ContextService'
import type { Axios } from "axios";
import type HttpCallback from '@/utils/HttpCallback'
import dashboard from './demoData/dashboard.json';
import { DASHBOARD_ROUTE } from '@/settings/backend-routes';
export default class DashboardService extends ContextService {
  constructor(app: any) {
    super(app)
  }

    public getStatistics(callback: HttpCallback) {
        this.getApp().blockScreen();
        callback.beforeSend();
        this.axios.get(DASHBOARD_ROUTE).then(response => {
            callback.onSuccess(response.data.length > 0 ? response.data : dashboard);
        }).catch(error => {
            callback.onError(error);
        }).finally(() => {
            this.getApp().releaseScreen();
            callback.onComplete();
        });
    };
}