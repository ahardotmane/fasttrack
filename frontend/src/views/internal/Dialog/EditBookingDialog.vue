<template>
    <Dialog v-model:visible="showDialog" :style="{ width: '600px' }" :header="idEdit?$t('BOOKING.MODIFICATION'):$t('BOOKING.ADD')" :modal="true" @after-hide="afterHide">
        <div class="flex flex-col gap-6">
            <div class="flex-col">
                <div>
                    <label for="lastname" class="block font-bold mb-3">{{$t('USER.FIRSTNAME')}}<span class="text-red">*</span></label>
                    <InputText id="lastname" v-model.trim="bookingForm.lastname" required autofocus :invalid="submitted && !bookingForm.lastname" fluid />
                    <small v-if="submitted && !bookingForm.lastname" class="text-red">{{$t('REQUIRED.FIRSTNAME')}}</small>
                </div>
                <div>
                    <label for="firstname" class="block font-bold mb-3">{{$t('USER.FIRSTNAME')}}<span class="text-red">*</span></label>
                    <InputText id="firstname" v-model.trim="bookingForm.firstname" required autofocus :invalid="submitted && !bookingForm.firstname" fluid />
                    <small v-if="submitted && !bookingForm.firstname" class="text-red">{{$t('REQUIRED.FIRSTNAME')}}</small>
                </div>
            </div>
            <div>
                <label for="email" class="block font-bold mb-3">{{$t('USER.EMAIL')}}<span class="text-red">*</span></label>
                <InputText id="email"  type="email" v-model.trim="bookingForm.email" required autofocus :invalid="submitted && !bookingForm.email" fluid />
                <small v-if="submitted && !bookingForm.email" class="text-red">{{$t('REQUIRED.EMAIL')}}</small>
                <br /><small v-if="submitted && !isValidEmail(bookingForm.email)" class="text-red">{{$t('REQUIRED.EMAIL_FORMAT')}}</small>
            </div>
        
            <div>
                <label for="status" class="block font-bold mb-3">{{$t('BOOKING.STATUS')}}<span class="text-red">*</span></label>
                <Select id="status" v-model="bookingForm.status" :options="status" optionLabel="name" optionValue="value" fluid></Select>
                <small v-if="submitted && !bookingForm.status" class="text-red">{{$t('REQUIRED.STATUS')}}</small>
            </div>
            <div>
                <label for="type" class="block font-bold mb-3">{{$t('BOOKING.SERVICE_TYPE')}}<span class="text-red">*</span></label>
                <Select id="type" v-model="bookingForm.serviceType" :options="type" optionLabel="name" optionValue="value" fluid></Select>
                <small v-if="submitted && !bookingForm.serviceType" class="text-red">{{$t('REQUIRED.SERVICE_TYPE')}}</small>
            </div>
        </div>
        <div class="d-flex flex-aligned gap-2 mt-2">
            <label for="active" class="block font-bold mb-3">{{$t('GLOBAL.ACTIVE')}}</label>
            <ToggleSwitch v-model="bookingForm.active" id="active"/>
        </div>
        <template #footer>
            <CancelIconBtn icon="mdi mdi-close" @click="showDialog=false;">
                {{ $t('GLOBAL.CANCEL') }}
            </CancelIconBtn>
            <SaveIconBtn icon="mdi mdi-check" @click="save">
                {{ $t('GLOBAL.SAVE') }}
            </SaveIconBtn>
        </template>
    </Dialog>
</template>

<script>


    export default {
        emits:['add','update'],
        props:{
            status:{
                type:Array,
                default: []
            },
            type:{
                type:Array,
                default: []
            }
        },
        data() {
            return {
                showDialog: false,
                submitted: false,
                idEdit:null,
                bookingForm:{
                    lastname: '',
                    firstname: '', 
                    email: '',
                    status: '',
                    serviceType: ''
                }
            }
        },
        methods:{
            isValidEmail(email) {
                const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                return regex.test(email);
            },
            save(){
                this.submitted = true;
                const isValid = this.bookingForm.lastname 
                    && this.bookingForm.firstname 
                    && this.bookingForm.email 
                    && this.bookingForm.status 
                    && this.bookingForm.serviceType;
                
                const isEmailValid = isValidEmail(this.bookingForm.email);
                if(!isValid || !isEmailValid) return;

                if(this.idEdit){
                    this.$emit("update",{data:this.bookingForm,id:this.idEdit});
                }
                else this.$emit("add",this.bookingForm);
            },
            hide(){
                this.afterHide();
                this.showDialog = false;
            },
            afterHide(){
                this.bookingForm = {};
                this.submitted = false;
                this.idEdit = null;
            },
            updateOne(data){
                this.afterHide();
                this.bookingForm = {...data};
                this.idEdit = data.id;
                this.showDialog = true;
            }
        }
    }
</script>

<style lang="css" scoped>
    
</style>