//import router from "@/router";

class SessionService{
    private static KEYS_TO_STORE:string[] = ["prefix","token","expiredAt","email","header"];

    private getElementFromLocal(key:string){
        let value = localStorage.getItem(key);
        if(!value) return null;
        return value;
    }

    public isAuthenticated():Boolean{
        return this.getToken()!==null;
    }

    public getToken(){
        return this.getElementFromLocal("token");
    }

    public getEmail(){
        return this.getElementFromLocal("email");
    }

    public getHeader(){
        return this.getElementFromLocal("header");
    }

    public generateToken():any{
        return ""+this.getPrefix()+this.getToken();
    }

    private getPrefix(){
        return this.getElementFromLocal("prefix");
    }

    public isExpired():Boolean{
        let expiredAt =  this.getElementFromLocal("expiredAt");
        let outExpired = new Date();
        try{
            outExpired = parseInt(""+expiredAt);
        }
        catch(e){
            outExpired = expiredAt;
        }
        let dateExpired = new Date(outExpired);
        return new Date() > dateExpired;
    }

    private clearSession(){
        for(let i of SessionService.KEYS_TO_STORE){
            localStorage.removeItem(i);
        }
    }

    public destroySession(){
        this.clearSession();
        //router.push("/login");
        location.href = "/login";
    }

    public storeLoginData(data:any){
        for(let i of SessionService.KEYS_TO_STORE){
            localStorage.setItem(i,data[i]);
        }
    }

}


//make it singeleton
export default new SessionService();