import { ContextService } from '@/services/ContextService';
import type HttpCallback from '@/utils/HttpCallback';
import { TICKETS_PATH } from '@/settings/backend-routes';
import type { Axios } from "axios";
import tickets from './demoData/tickets.json';
export default class TicketService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getTickets(callback: HttpCallback) {
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.get(`${TICKETS_PATH}/all`)
      .then(response => { callback?.onSuccess(tickets); })
      .catch(error => { callback?.onError(error); })
      .finally(() => {
        this.getApp().releaseScreen();
        callback?.onComplete();
      });
  };

  public getTicketById(idTicket: any, callback: HttpCallback){
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.get(`${TICKETS_PATH}/${idTicket}`)
      .then(response => {callback?.onSuccess(response.data)})
      .catch(error => {callback?.onError(tickets.find(item => item.id === idTicket))})
      .finally(() => {
        this.getApp().releaseScreen();
        callback?.onComplete();
      });
  };

  public addTicketComment(idTicket: any, formData: any,callback: HttpCallback){
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.post(`${TICKETS_PATH}/${idTicket}/comment`,  formData, {
      headers: {  'Content-Type': 'multipart/form-data' }
    })
      .then(response => {callback?.onSuccess(response.data)})
      .catch(error => {callback?.onError(error)})
      .finally(() => {
        this.getApp().releaseScreen();
        callback?.onComplete();
      });
  };

  public updateTicketStatus(idTicket: string,statusTicket: string,callback: HttpCallback){
    this.getApp().blockScreen();
    callback?.beforeSend();
    this.axios.put(`${TICKETS_PATH}/${idTicket}/status`, null, null, {
      params: { status: statusTicket }
    })
    .then(response => {callback?.onSuccess(response.data)})
    .catch(error => {callback?.onError(error)})
    .finally(() => {
        this.getApp().releaseScreen();
        callback?.onComplete();
    });
  }

  public openTicket(ticket: any, callback: HttpCallback){
    this.getApp().blockScreen();
    callback?.beforeSend(); 
    this.axios.post(`${TICKETS_PATH}`, ticket, {
      headers: {  'Content-Type': 'multipart/form-data' }
    })
    .then(response => {callback?.onSuccess(response.data)})
    .catch(error => {callback?.onError(error)})
    .finally(() => {
        this.getApp().releaseScreen();
        callback?.onComplete();
    });
  }

}