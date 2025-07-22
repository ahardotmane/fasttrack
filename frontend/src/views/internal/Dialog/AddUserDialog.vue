<template>
    <Dialog v-model:visible="showDialog" :style="{ width: '450px' }" :header="idEdit?$t('USER.MODIFICATION'):$t('USER.ADD')" :modal="true" @after-hide="afterHide">
        <div class="flex flex-col gap-6">
            <div>
                <label for="firstname" class="block font-bold mb-3">{{$t('USER.FIRSTNAME')}}<span class="text-red">*</span></label>
                <InputText id="firstname" v-model.trim="userForm.firstname" required autofocus :invalid="submitted && !userForm.firstname" fluid />
                <small v-if="submitted && !userForm.firstname" class="text-red">{{$t('REQUIRED.FIRSTNAME')}}</small>
            </div>
            <div>
                <label for="lastname" class="block font-bold mb-3">{{$t('USER.LASTNAME')}}<span class="text-red">*</span></label>
                <InputText id="lastname" v-model.trim="userForm.lastname" required autofocus :invalid="submitted && !userForm.lastname" fluid />
                <small v-if="submitted && !userForm.lastname" class="text-red">{{$t('REQUIRED.LASTNAME')}}</small>
            </div>
            <div>
                <label for="email" class="block font-bold mb-3">{{$t('USER.EMAIL')}}<span class="text-red">*</span></label>
                <InputText id="email"  type="email" v-model.trim="userForm.email" required autofocus :invalid="submitted && !userForm.email" fluid />
                <small v-if="submitted && !userForm.email" class="text-red">{{$t('REQUIRED.EMAIL')}}</small>
                <br /><small v-if="submitted && !isValidEmail(userForm.email)" class="text-red">{{$t('REQUIRED.EMAIL_FORMAT')}}</small>
            </div>
            <div>
                <label for="phone" class="block font-bold mb-3">{{$t('USER.PHONE')}}<span class="text-red">*</span></label>
                <!--
                <PhoneInput id="phone"  type="telephone" v-model.trim="userForm.phone" required autofocus :invalid="submitted && !userForm.phone" fluid />
                -->
                <InputMask id="phone" v-model.trim="userForm.phone" required mask="(999) 999-9999" placeholder="(999) 999-9999" :invalid="submitted && !userForm.phone" fluid />
                <small v-if="submitted && !userForm.phone" class="text-red">{{$t('REQUIRED.PHONE')}}</small>
            </div>
            <div>
                <label for="roles" class="block font-bold mb-3">{{$t('USER.ROLE')}}<span class="text-red">*</span></label>
                <MultiSelect id="roles" v-model="userForm.roles" :options="roles" optionLabel="name" :invalid="submitted && !userForm.roles?.length" fluid></MultiSelect>
                <small v-if="submitted && !userForm.roles?.length" class="text-red">{{$t('REQUIRED.ROLE')}}</small>
            </div>
            <div>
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
            <Button :label="$t('GLOBAL.CANCEL')" severity="danger" icon="mdi mdi-close" text @click="showDialog=false;" />
            <Button :label="$t('GLOBAL.SAVE')" icon="mdi mdi-check" @click="save" />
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
                firstname: '',
                lastname: '',
                email: '',
                phone: '',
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

            const isValid =
                this.userForm.firstname &&
                this.userForm.lastname &&
                this.userForm.email &&
                this.userForm.phone &&
                this.userForm.password &&
                this.userForm.roles?.length;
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
            console.log('Updating user with data:', this.userForm);
            this.idEdit = data.id;
            this.showDialog = true;
        }
    }
}
</script>
<style lang="css" scoped>
    
</style>