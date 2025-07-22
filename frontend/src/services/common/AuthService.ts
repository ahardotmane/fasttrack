import { ContextService } from "@/services/ContextService";
import NotificationService from "@/services/common/NotificationService";
import SessionService from "@/services/common/SessionService";
import type { Axios } from "axios";
import type { Router } from "vue-router";

export default class AuthService extends ContextService{
    private router:Router;
    constructor(app: any,router:Router) {
        super(app);
        this.router = router;
    }

    login(username:string,password:string,link:string){
        /*this.getApp().blockScreen();
        this.axios.post('/login',{username:username,password:password},
        {headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
          }})
        .then(response => {
            let redirection = link?link:'/dashboard';
            SessionService.storeLoginData(response.data)
            if(this.router) {
                this.router.push(redirection);
                return;
            }
            window.location.href = redirection;
        })
        .catch(error => {
            NotificationService.errorSwal('Error',error.response.data?.message);
        }).finally(()=>{
            this.getApp().releaseScreen();
        });*/
        console.log('ddsdsd')
        SessionService.storeLoginData({
            "header": "Authorization",
            "prefix": "Bearer ",
            "token": "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJtYWF5YWNoZUB3dW5kZXJtYW5jb21tZXJjZS5jb20iLCJyb2xlcyI6WyJBQ0NFU1NfRklOQU5DSUFMX09WRVJWSUVXIiwiQUxMQ1VTVE9NRVJBQ0NFU1MiLCJDVF9TVVBFUl9BRE1JTiIsIlBUX0NVU1RPTUVSIiwiVVNFUldPUktMT0ciXSwiaXNzIjoiL2xvZ2luIiwiZXhwIjoxNzQ3NjExMzQwfQ.wXgjyzK8oSPbPs_VbPeDufMg8BrKQ3GFMgCysDcI1M0",
            "email": "mohammedamine.ayache@wundermanthompson.com",
            "expiredAt": 1797611340054
        })
        window.location.href = "/dashboard"
    }
}