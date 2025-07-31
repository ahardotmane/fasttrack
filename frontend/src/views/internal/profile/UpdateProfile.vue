<template lang="">
    <div class="d-flex flex-mobile flex-stretch gap-10">
        <Card class="w-100">
            <template #title>
                <div class="d-flex flex-aligned gap-2 mb-4">
                    <i class="pi pi-user-edit"></i>
                    <span>{{$t('PROFILE.TITLE')}}</span>
                </div>
            </template>
            <template #content>
                <div class="d-flex flex-column gap-15">
                    <FloatLabel variant="on" class="w-100">
                        <InputText id="firstname" v-model="form.firstName" class="w-100"/>
                        <label for="firstname">{{$t('AUTH.FIRST_NAME')}}</label>
                    </FloatLabel>
                    <Message v-if="checkEmpty(form.firstName)&&submitted" severity="error" size="small" variant="simple">{{ $t('AUTH.VALIDATION.FIRST_NAME_REQUIRED') }}</Message>
                    <FloatLabel variant="on" class="w-100">
                        <InputText id="lastName" v-model="form.lastName" class="w-100"/>
                        <label for="lastName">{{$t('AUTH.LAST_NAME')}}</label>
                    </FloatLabel>
                    <Message v-if="checkEmpty(form.lastName)&&submitted" severity="error" size="small" variant="simple">{{ $t('AUTH.VALIDATION.LAST_NAME_REQUIRED') }}</Message>
                    <FloatLabel variant="on" class="w-100">
                        <InputText id="email" v-model="form.email" class="w-100"/>
                        <label for="email">{{$t('AUTH.EMAIL')}}</label>
                    </FloatLabel>
                    <Message v-if="checkEmpty(form.email)&&submitted" severity="error" size="small" variant="simple">{{ $t('AUTH.VALIDATION.EMAIL_REQUIRED') }}</Message>
                    <Message v-if="!checkEmail(form.email)&&submitted" severity="error" size="small" variant="simple">{{ $t('AUTH.VALIDATION.EMAIL_INVALID') }}</Message>
                    <div class="d-flex mt-2 flex-aligned flex-end gap-2">
                        <CancelIconBtn icon="mdi-close" @click="setProfileData">
                            {{$t('GLOBAL.CANCEL')}}
                        </CancelIconBtn>
                        <SaveIconBtn icon="mdi-content-save" @click="submitProfile">
                            {{$t('GLOBAL.UPDATE')}}
                        </SaveIconBtn>
                    </div>
                </div>
            </template>
        </Card>
        <Card class="w-100">
            <template #title>
                <div class="d-flex flex-aligned gap-2 mb-4">
                    <i class="pi pi-lock"></i>
                    <span>{{$t('PROFILE.TITLE_PASSWORD_UPDATE')}}</span>
                </div>
            </template>
            <template #content>
                <div class="d-flex flex-column gap-15">
                        <FloatLabel variant="on" class="w-100">
                            <Password fluid inputId="oldPassword" v-model="passwordForm.oldPassword" :feedback="false" class="w-100" />
                            <label for="oldPassword">{{ $t('AUTH.OLD_PASSWORD_PLACEHOLDER') }}</label>
                        </FloatLabel>
                        <Message v-if="checkEmpty(passwordForm.oldPassword) && submittedPassword" severity="error" size="small" variant="simple">
                        {{ $t('AUTH.VALIDATION.OLD_PASSWORD_REQUIRED') }}
                        </Message>

                        <FloatLabel variant="on" class="w-100">
                            <Password fluid inputId="rawPassword" v-model="passwordForm.rawPassword" />
                            <label for="rawPassword">{{ $t('AUTH.PASSWORD_PLACEHOLDER') }}</label>
                        </FloatLabel>
                        <Message v-if="checkEmpty(passwordForm.rawPassword) && submittedPassword" severity="error" size="small" variant="simple">
                            {{ $t('AUTH.VALIDATION.PASSWORD_REQUIRED') }}
                        </Message>
                        <Message v-if="!checkPasswordStrength(passwordForm.rawPassword) && !checkEmpty(passwordForm.rawPassword) && submittedPassword" severity="error" size="small" variant="simple">
                            {{ $t('AUTH.VALIDATION.PASSWORD_WEAK') }}
                        </Message>

                        <FloatLabel variant="on" class="w-100">
                            <Password fluid inputId="confirmationPassword" v-model="passwordForm.confirmationPassword" :feedback="false" class="w-100" />
                            <label for="confirmationPassword">{{ $t('AUTH.CONFIRMATION_PASSWORD_PLACEHOLDER') }}</label>
                        </FloatLabel>
                        <Message v-if="checkEmpty(passwordForm.confirmationPassword) && submittedPassword" severity="error" size="small" variant="simple">
                            {{ $t('AUTH.VALIDATION.CONFIRM_PASSWORD_REQUIRED') }}
                        </Message>
                        <Message v-if="passwordForm.confirmationPassword !== passwordForm.rawPassword && !checkEmpty(passwordForm.confirmationPassword) && submittedPassword" severity="error" size="small" variant="simple">
                            {{ $t('AUTH.VALIDATION.PASSWORDS_NOT_MATCH') }}
                        </Message>
                        <div class="d-flex mt-2 flex-aligned flex-end gap-2">
                            <CancelIconBtn icon="mdi-close" @click="clearPasswordForm">
                                {{$t('GLOBAL.CANCEL')}}
                            </CancelIconBtn>
                            <SaveIconBtn icon="mdi-content-save"  @click="submitPassword">
                                {{$t('GLOBAL.UPDATE')}}
                            </SaveIconBtn>
                        </div>
                    </div>
            </template>
        </Card>
    </div>

</template>
<script>
import UsersService from '@/services/business/UsersService';
import ValidationFunctions from '@/mixins/functions/ValidationFunctions';
import NotificationService from '@/services/common/NotificationService';

export default {
    mixins:[ValidationFunctions],
    data() {
        return {
            userService: new UsersService(this),
            data:null,
            form:{
                email:'',
                firstName:'',
                lastName:''
            },
            submitted:false,
            submittedPassword:false,
            passwordForm:{
                oldPassword:'',
                rawPassword:'',
                confirmationPassword:''
            }
        }
    },
    methods: {
        fetchData(){
            this.userService.getProfileData({
                onSuccess: (data) => {
                    this.data = data;
                },
                onError: (error) => {},
                onComplete: () => {},
                beforeSend: () => {this.data=null;}
            })
        },
        setProfileData(){
            this.submitted = false;
            this.form = {...this.data};
        },
        clearPasswordForm(){
            this.submittedPassword = false;
            this.passwordForm = {
                oldPassword:'',
                rawPassword:'',
                confirmationPassword:''
            };
        },
        submitProfile(){
            this.submitted = true;
            const { firstName, lastName, email } = this.form;
            let valid = true;
            if (this.checkEmpty(firstName) || this.checkEmpty(lastName) || this.checkEmpty(email) || !this.checkEmail(email)) {
                valid = false;
            }
            if(!valid){
                NotificationService.error(this.$t('GLOBAL.FORM_INVALID'));
                return;
            }
            this.userService.updateProfileData({
                onSuccess: (data) => {
                    this.data = {...this.form};
                    NotificationService.success(this.$t('PROFILE.PROFILE_UPDATED'));
                },
                onError: (error) => {},
                onComplete: () => {},
                beforeSend: () => {}
            },this.form)
        },
        submitPassword(){
            this.submittedPassword = true;
            const { oldPassword, rawPassword, confirmationPassword } = this.passwordForm;
            let valid = true;
            if (this.checkEmpty(oldPassword) || this.checkEmpty(rawPassword) || this.checkEmpty(confirmationPassword)) {
                valid = false;
            }
            if (rawPassword !== confirmationPassword) {
                valid = false;
            }
            if (!this.checkPasswordStrength(rawPassword)) {
                valid = false;
            }
            if (!valid) {
                NotificationService.error(this.$t('GLOBAL.FORM_INVALID'));
                return;
            }
            this.userService.updatePasswordProfile({
                onSuccess: (data) => {
                    this.clearPasswordForm();
                    NotificationService.success(this.$t('PROFILE.PASSWORD_CHANGED'));
                },
                onError: (error) => {},
                onComplete: () => {},
                beforeSend: () => {}
            },this.passwordForm)
        }
    },
    created() {
        this.fetchData();
    },
    watch:{
        data:{
            handler(){
                this.setProfileData();
            },
            immediate:true,
            deep:true
        }
    }
}
</script>
<style lang="">
    
</style>