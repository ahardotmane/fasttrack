import type HttpCallback from "@/utils/HttpCallback";
import axios from "axios";
import airlines from "@/data/airlines"

export default class AirlinesService{
    getAirlines(callback:HttpCallback,num:Number,skip:Number){
        callback.onSuccess(airlines)
    }
}