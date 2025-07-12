import { ContextService } from "@/services/ContextService";
import NotificationService from "@/services/common/NotificationService";
import SessionService from "@/services/common/SessionService";
import { RIGHTS_PATH } from "@/settings/backend-routes";
import type HttpCallback from "@/utils/HttpCallback";

export default class RightsService extends ContextService{
    constructor(app: any) {
        super(app);
    }

    async getRights(callback:HttpCallback){
        callback.beforeSend();
        this.getApp().blockScreen();
        await this.axios.get(RIGHTS_PATH+'/me')
        .then(response => {
            callback.onSuccess(response);
        })
        .catch(error => {
            callback.onError(error);
        }).finally(()=>{
            this.getApp().releaseScreen();
            callback.onComplete();
        });
    }
}