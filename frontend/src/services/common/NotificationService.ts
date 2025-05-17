import { toast } from 'vue3-toastify';
import Swal from 'sweetalert2';
import type ConfirmationCallback from '@/utils/ConfirmationCallback';
import type ConfirmationCallbackReason from '@/utils/ConfirmationCallback';

enum MessageType {
    Success = 'success',
    Info = 'info',
    Error = 'error',
    Warning = 'warning',
  }

export const defaultConfirmationCallback:ConfirmationCallback = {
    done: () => {},
    cancel: () => {},
}

class NotificationService{
    private swal = Swal;

    success(message: string): void {
        toast.success(message);
    }

    error(message: string): void {
        toast.error(message);
    }

    warning(message: string): void {
        toast.warn(message);
    }

    inform(message: string): void {
        toast.info(message);
    }

    private fireSwal(title:string,message: string,type:MessageType): void{
        if(!message) message="Something Went wrong";
        if(!this.swal) {
            switch (type) {
                case MessageType.Success:
                    return this.success(message);
                case MessageType.Info:
                    return this.inform(message);
                case MessageType.Error:
                    return this.error(message);
                case MessageType.Warning:
                    return this.warning(message);
                default:
                  return;
              }

        }
        this.swal.fire(title, message, type);
    }

    successSwal(title:string,message: string): void {
        return this.fireSwal(title,message,MessageType.Success)
    }

    errorSwal(title:string,message: string): void {
        return this.fireSwal(title,message,MessageType.Error)
    }

    warningSwal(title:string,message: string): void {
        return this.fireSwal(title,message,MessageType.Warning)
    }

    informSwal(title:string,message: string): void {
        return this.fireSwal(title,message,MessageType.Info);
    }

    confirm(message:string,callback:ConfirmationCallback){
        Swal.fire({
            title: 'Confirmation',
            text: message,
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Yes',
        }).then((data)=>{
            if(data.isConfirmed){
                callback.done();
                return;
            }
            callback.cancel();
        }).catch(()=>{
            callback.cancel();
        })
    }

    confirmReason(message:string,callback:ConfirmationCallbackReason,obligatory=true){
        Swal.fire({
            title: 'Confirmation',
            text: message,
            input: "textarea",
            icon:"warning",
            inputPlaceholder:"Please tell us a reason for this action.",
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Yes',
            inputValidator: (value) => {
                return new Promise((resolve) => {
                  if (obligatory&&(!value||value?.trim()=='')) {
                    resolve("You need to specify a reason");
                  } else {
                    resolve(null);
                  }
                });
              }
        }).then((result) => {
            if(result.isConfirmed){
                callback.done(result.value);
                return;
            }
            callback.cancel();
        }).catch(()=>{
            callback.cancel();
        });
    }

    confirmCritical(message:string,callback:ConfirmationCallback){
        Swal.fire({
            title: 'Confirmation',
            text: message,
            icon: 'warning',
            allowOutsideClick: false,
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            cancelButtonText:'No',
            confirmButtonText: 'Yes',
        }).then((data)=>{
            if(data.isConfirmed){
                callback.done();
                return;
            }
            callback.cancel();
        }).catch(()=>{
            callback.cancel();
        })
    }

}


//make it singeleton
export default new NotificationService();