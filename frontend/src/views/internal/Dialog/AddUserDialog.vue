<template>
    <Dialog v-model:visible="showDialog" :style="{ width: '450px' }" :header="idEdit?$t('USER.MODIFICATION'):$t('USER.ADD')" :modal="true" @after-hide="afterHide">
        <div class="flex flex-col gap-6">
            <div>
                <label for="firstName" class="block font-bold mb-3">{{$t('USER.FIRSTNAME')}}<span class="text-red">*</span></label>
                <InputText id="firstName" v-model.trim="userForm.firstName" required autofocus :invalid="submitted && !userForm.firstName" fluid />
                <small v-if="submitted && !userForm.firstName" class="text-red">{{$t('REQUIRED.FIRSTNAME')}}</small>
            </div>
            <div>
                <label for="lastName" class="block font-bold mb-3">{{$t('USER.LASTNAME')}}<span class="text-red">*</span></label>
                <InputText id="lastName" v-model.trim="userForm.lastName" required autofocus :invalid="submitted && !userForm.lastName" fluid />
                <small v-if="submitted && !userForm.lastName" class="text-red">{{$t('REQUIRED.LASTNAME')}}</small>
            </div>
            <div>
                <label for="email" class="block font-bold mb-3">{{$t('USER.EMAIL')}}<span class="text-red">*</span></label>
                <InputText id="email"  type="email" v-model.trim="userForm.email" required autofocus :invalid="submitted && !userForm.email" fluid />
                <small v-if="submitted && !userForm.email" class="text-red">{{$t('REQUIRED.EMAIL')}}</small>
                <br /><small v-if="submitted && !isValidEmail(userForm.email)" class="text-red">{{$t('REQUIRED.EMAIL_FORMAT')}}</small>
            </div>
            <div>
                <label for="roles" class="block font-bold mb-3">{{$t('USER.ROLE')}}<span class="text-red">*</span></label>
                <MultiSelect id="roles" v-model="userForm.roles" :options="roles" optionLabel="name" :invalid="submitted && !userForm.roles?.length" fluid></MultiSelect>
                <small v-if="submitted && !userForm.roles?.length" class="text-red">{{$t('REQUIRED.ROLE')}}</small>
            </div>
            <div v-if="!idEdit">
                <label for="password" class="block font-bold mb-3">{{$t('USER.PASSWORD')}}<span class="text-red">*</span></label>
                <Password v-model="userForm.password" required toggleMask autofocus :invalid="submitted && !userForm.password" fluid/>
                <small v-if="submitted && !userForm.password" class="text-red">{{$t('REQUIRED.PASSWORD')}}</small>
            </div>
            <div class="d-flex flex-aligned gap-2 mt-2">
                <label for="active" class="block font-bold mb-3">{{$t('USER.ACTIVE')}}</label>
                <ToggleSwitch v-model="userForm.active" id="active" :invalid="submitted && userForm.active === null"/>
            </div>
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
        roles:{
            type:Array,
            default: []
        }
    },
    data() {
        return {
            showDialog: false,
            submitted: false,
            idEdit:null,
            userForm: {
                firstName: '',
                lastName: '',
                email: '',
                password: '',
                roles: [],
                active: false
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
            const passwordNotNull = !this.idEdit ? this.userForm.password.trim() : true;
            const isValid =
                this.userForm.firstName.trim() &&
                this.userForm.lastName.trim() &&
                this.userForm.email.trim() &&
                this.userForm.roles?.length &&
                passwordNotNull;
            const isEmailValid = this.isValidEmail(this.userForm.email);
        
            if (!isValid || !isEmailValid) {
                return; 
            }

            if(this.idEdit){
                this.$emit("update",{data:this.userForm,id:this.idEdit});
            }
            else this.$emit("add",this.userForm);
        },
        hide(){
            this.afterHide();
            this.showDialog = false;
        },
        afterHide(){
            this.userForm = {};
            this.submitted = false;
            this.idEdit = null;
        },
        addNew(){
            this.afterHide();
            this.showDialog = true;
        },
        updateOne(data){
            this.afterHide();
            this.userForm = {...data};
            this.idEdit = data.id;
            this.showDialog = true;
        }
    }
}
</script>
<style lang="css" scoped>
    
</style>