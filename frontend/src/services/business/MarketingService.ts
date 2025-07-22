import { ContextService } from '@/services/ContextService'
import { MARKETING_PATH } from '@/settings/backend-routes';
import type HttpCallback from '@/utils/HttpCallback';

export default class BlogService extends ContextService {
    constructor(app: any) {
        super(app)
    }

    sendMail(callback:HttpCallback,data){
        callback.beforeSend();
        this.getApp().blockScreen();
        this.axios.post(`${MARKETING_PATH}/send`,data)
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