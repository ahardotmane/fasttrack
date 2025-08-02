<template>
    <Dialog v-model:visible="showDialog" :style="{ width: '450px' }" :header="idEdit?$t('ROLE.MODIFICATION'):$t('ROLE.ADD')" :modal="true" @after-hide="afterHide">
        <div class="flex flex-col gap-6">
            <div>
                <label for="code" class="block font-bold mb-3">{{$t('ROLE.CODE')}}<span class="text-red">*</span></label>
                <InputText id="code" v-model.trim="roleForm.code" required autofocus :invalid="submitted && !roleForm.code" fluid/>
                <small v-if="submitted && !roleForm.code" class="text-red">{{$t('REQUIRED.CODE')}}</small>
            </div>
            <div>
                <label for="name" class="block font-bold mb-3">{{$t('ROLE.LABEL')}}<span class="text-red">*</span></label>
                <InputText id="name" v-model.trim="roleForm.name" required autofocus :invalid="submitted && !roleForm.name" fluid />
                <small v-if="submitted && !roleForm.name" class="text-red">{{$t('REQUIRED.LABEL')}}</small>
            </div>
            <div>
                <label for="access" class="block font-bold mb-3">{{$t('ROLE.ACCES')}}<span class="text-red">*</span></label>
                <MultiSelect id="access" v-model="roleForm.privileges" :options="privileges" optionLabel="name" filter fluid display="chip"></MultiSelect>
                <small v-if="submitted && !roleForm.privileges?.length" class="text-red">{{$t('REQUIRED.ACCES')}}</small>
            </div>
            <div class="d-flex flex-aligned gap-2 mt-2">
                <label for="active" class="block font-bold mb-3">{{$t('GLOBAL.ACTIVE')}}</label>
                <ToggleSwitch v-model="roleForm.active" id="active"/>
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
        privileges:{
            type:Array,
            default: []
        }
    },
    data() {
        return {
            showDialog: false,
            submitted: false,
            idEdit:null,
            roleForm:{
                id: '',
                code:'',
                name:'',
                privileges:[]
            }
        }
    },
    methods:{
        save(){
            this.submitted = true;
            const isValid = this.roleForm.code && this.roleForm.name && this.roleForm.privileges?.length;
            if(!isValid) return;
            if(this.idEdit){
                this.$emit("update",{data:this.roleForm,id:this.idEdit});
            }
            else this.$emit("add",this.roleForm);
        },
        hide(){
            this.afterHide();
            this.showDialog = false;
        },
        afterHide(){
            this.roleForm = {};
            this.submitted = false;
            this.idEdit = null;
        },
        addNew(){
            this.afterHide();
            this.showDialog = true;
        },
        updateOne(data){
            this.afterHide();
            this.roleForm = {...data};
            this.idEdit = data.id;
            this.showDialog = true;
        }
    }
}
</script>
<style lang="css" scoped>
    
</style>