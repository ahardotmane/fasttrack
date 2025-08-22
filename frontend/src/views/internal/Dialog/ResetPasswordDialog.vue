<template>
    <Dialog v-model:visible="showDialog" :style="{ width: '450px' }" :header="$t('USER.CHANGE_PASSWORD')" :modal="true" @after-hide="afterHide">
        <div class="flex flex-col gap-6">
            <div>
                <label for="password" class="block font-bold mb-3">{{$t('USER.NEW_PASSWORD')}}<span class="text-red">*</span></label>
                <Password v-model="resetForm.rawPassword" required toggleMask autofocus :invalid="submitted && !resetForm.rawPassword" fluid/>
                <small v-if="submitted && !resetForm.rawPassword" class="text-red">{{$t('REQUIRED.PASSWORD')}}</small>
            </div>
            <div>
                <label for="newPassword" class="block font-bold mb-3">{{$t('USER.CONFIRM_NEW_PASSWORD')}}<span class="text-red">*</span></label>
                <Password v-model="resetForm.newRawPassword" required toggleMask autofocus :invalid="submitted && (!resetForm.newRawPassword || resetForm.newRawPassword !== resetForm.rawPassword)" fluid/>
                <small v-if="submitted && (!resetForm.newRawPassword || resetForm.newRawPassword !== resetForm.rawPassword)" class="text-red">{{$t('USER.NO_IDENTICAL_PASSWORD')}}</small>
            </div>
            <small v-if="submitted && !checkPasswordStrength(resetForm.rawPassword)" class="text-red">{{ $t('AUTH.VALIDATION.PASSWORD_WEAK') }}</small>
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
import ValidationFunctions from  '@/mixins/functions/ValidationFunctions';
export default {
    emits:['updatePassword'],
    mixins: [ValidationFunctions],
    data() {
        return {
            showDialog: false,
            submitted: false,
            idUser: null,
            resetForm:{
                rawPassword: '',
                newRawPassword: ''
            }
        }
    },
    methods:{
        save(){
            this.submitted = true;
            const isValid = this.resetForm.rawPassword && this.resetForm.newRawPassword && this.resetForm.newRawPassword === this.resetForm.rawPassword;
            if(!isValid || !this.checkPasswordStrength(this.resetForm.rawPassword)) return;
            this.$emit("updatePassword", {id:this.idUser, pwd:this.resetForm.rawPassword});
        },
        hide(){
            this.afterHide();
            this.showDialog = false;
        },
        afterHide(){
            this.resetForm = {
                rawPassword: '',
                newRawPassword: ''
            };
            this.idUser = null;
            this.submitted = false;
        },
        resetPwd(idUser){
            this.afterHide();
            this.idUser = idUser;
            this.showDialog = true;
        },
        isPasswordValid(password) {
            const hasClasses = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/.test(password);
            const distinctCount = new Set(password).size;
            return hasClasses && distinctCount >= 5;
        }
    }
}
</script>
<style lang="css" scoped>
    
</style>