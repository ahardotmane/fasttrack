import { ContextService } from "@/services/ContextService";
import NotificationService from "@/services/common/NotificationService";
import SessionService from "@/services/common/SessionService";
import { USERS_PATH } from "@/settings/backend-routes";
import type HttpCallback from "@/utils/HttpCallback";
import type { Router } from "vue-router";

export default class AuthService extends ContextService{
    private router:Router;
    constructor(app: any,router:Router) {
        super(app);
        this.router = router;
    }

    login(username:string,password:string,link:string){
        this.getApp().blockScreen();
        this.axios.post('/login',{username:username,password:password},
            {headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            }})
        .then(response => {
            let redirection = link?link:'/dashboard';
            SessionService.storeLoginData(response.data);
            if(this.router) {
                this.router?.push(redirection);
                return;
            }
            window.location.href = redirection;
        })
        .catch(error => {
            NotificationService.errorSwal('Error',error.response?.data?.message);
        }).finally(()=>{
            this.getApp().releaseScreen();
        });
    }

    resetPassword(callback:HttpCallback,request: any) {
        callback.beforeSend();
        this.getApp().blockScreen();
        this.axios.put(`${USERS_PATH}/reset-password`, request)
        .then((response) => {
            callback.onSuccess(response);
        })
        .catch(error => {
            callback.onError(error);
        })
        .finally(() => {
            this.getApp().releaseScreen();
            callback.onComplete();
        });
    }

    askResetPassword(callback:HttpCallback,request: any) {
        callback.beforeSend();
        this.getApp().blockScreen();
        this.axios.post(`${USERS_PATH}/reset-password`, request)
        .then((response) => {
            callback.onSuccess(response);
        })
        .catch(error => {
            callback.onError(error);
        })
        .finally(() => {
            this.getApp().releaseScreen();
            callback.onComplete();
        });
    }

    signUp(link:string,request: any) {
        this.getApp().blockScreen();
        this.axios.post(`${USERS_PATH}/signup`, request)
        .then((response) => {
            let redirection = link?link:'/dashboard';
            SessionService.storeLoginData(response.data);
            if(this.router) {
                this.router?.push(redirection);
                return;
            }
            window.location.href = redirection;
            
        })
        .catch(error => {
            
        })
        .finally(() => {
            this.getApp().releaseScreen();
        });
    }

    signUpNoRedirect(callback: HttpCallback,request: any) {
        this.getApp().blockScreen();
        callback?.beforeSend();
        this.axios.post(`${USERS_PATH}/signup`, request)
        .then((response) => {
            SessionService.storeLoginData(response.data);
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

    loginNoRedirect(callback: HttpCallback,request:any){
        this.getApp().blockScreen();
        callback?.beforeSend();
        this.axios.post('/login',request,
            {headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            }})
        .then(response => {
            SessionService.storeLoginData(response.data);
            callback?.onSuccess(response.data);
        })
        .catch(error => {
            callback?.onError(error);
        }).finally(()=>{
            this.getApp().releaseScreen();
            callback?.onComplete();
        });
    }

}