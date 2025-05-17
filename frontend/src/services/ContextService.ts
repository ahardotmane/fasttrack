import axios from "axios";

export class ContextService{
    private context:any;
    protected axios:Axios = axios;

    constructor(app:any){
        this.context = app;
    }

    protected getApp():any{
        return this.context;
    }
}