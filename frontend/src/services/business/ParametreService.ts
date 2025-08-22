import {PARAM_PATH} from '@/settings/backend-routes';
import { ContextService } from '@/services/ContextService';
import type HttpCallback from '@/utils/HttpCallback';

export default class ParametreService extends ContextService{
    constructor(app: any) {
        super(app)
    }

    public getTicketTypes(callback: HttpCallback) {
        this.getApp().blockScreen();
        callback.beforeSend();
        this.axios.get(`${PARAM_PATH}/ticket-categories`)
        .then(response => {
            callback?.onSuccess(response.data);  
        }).catch(error => {
            callback?.onError(error);
        }).finally(() => {
            this.getApp().releaseScreen();
            callback.onComplete();
        });
    };
}