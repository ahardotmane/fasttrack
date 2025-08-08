<template>
    <Dialog v-model:visible="showDialog" :style="{ width: '35vw'}" size="small" position='top' :header="idEdit?$t('SETTINGS.MODIFICATION'):$t('SETTINGS.ADD')" :modal="true" @after-hide="afterHide" :breakpoints="{ '1199px': '75vw', '575px': '90vw' }">
        <div class="flex flex-col gap-6">
            <div>
                <label for="type" class="block font-bold mb-3">{{$t('SETTINGS.TYPE')}}<span class="text-red">*</span></label>
                <Select id="type" size="small" v-model="settingForm.type" :options="inputsType" option-label="value" option-value="code" filter fluid display="chip" @change="settingForm.value = ''"></Select>
                <small v-if="submitted && !settingForm.type" class="text-red">{{$t('REQUIRED.TYPE')}}</small>
            </div>
            <div>
                <label for="code" class="block font-bold mb-3">{{$t('SETTINGS.LABEL')}}<span class="text-red">*</span></label>
                <InputText id="code" size="small" v-model.trim="settingForm.name" required autofocus :invalid="submitted && !settingForm.name" fluid :disabled="idEdit?true:false"/>
                <small v-if="submitted && !settingForm.name" class="text-red">{{$t('REQUIRED.CODE')}}</small>
                <br /><small v-if="submitted && hasMultipleWords(settingForm.name)" class="text-red">{{ $t('REQUIRED.INVALID_CODE') }}</small>
            </div>
            <div>
                <label for="value" class="block font-bold mb-3">{{$t('SETTINGS.VALUE')}}<span class="text-red">*</span></label>
                <InputText v-if="settingForm.type === 'TEXT'" id="value" size="small" v-model.trim="settingForm.value" required autofocus :invalid="submitted && !settingForm.value" fluid />
                <InputNumber v-if="settingForm.type === 'NUMBER'" id="value" size="small" v-model.trim="settingForm.value" required autofocus :invalid="submitted && !settingForm.value" fluid />
                <InputMask v-if="settingForm.type === 'TELEPHONE'" id="value" size="small" mask="(999) 999-9999" placeholder="(999) 999-9999" v-model.trim="settingForm.value" required autofocus :invalid="submitted && !settingForm.value" fluid />
                <DatePicker v-if="settingForm.type === 'DATE'" id="value" v-model="settingForm.value" size="small" :invalid="submitted && !settingForm.value" required fluid showIcon showButtonBar/>
                <small v-if="submitted && !settingForm.value" class="text-red">{{$t('REQUIRED.VALUE')}}</small>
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

<script lang="js">

import { $t } from '@primevue/themes';

export default {
    emits:['add','update'],
    props:{
        inputsType:{
            type:Array,
            default: []
        }
    },
    data() {
        return {
            showDialog: false,
            submitted: false,
            idEdit:null,
            settingForm: {
                name: '',
                value: '', 
                type: ''
            }
        }
    },
    methods:{
        hasMultipleWords(label) {
            if (!label) return false;
            return label.trim().split(/\s+/).length > 1;
        },
        save(){
            this.submitted = true;
            const isValid = this.settingForm.name && this.settingForm.value && this.settingForm.type;
            const isInvalidLabel = this.hasMultipleWords(this.settingForm.name); 
            if(!isValid || isInvalidLabel) return;
            if(this.idEdit){
                this.$emit("update",{data:this.settingForm,id:this.idEdit});
            }
            else this.$emit("add",this.settingForm);
        },
        hide(){
            this.afterHide();
            this.showDialog = false;
        },
        afterHide(){
            this.settingForm = {
                name: '',
                value: '', 
                type: ''
            };
            this.submitted = false;
            this.idEdit = null;
        },
        addNew(){
            this.afterHide();
            this.showDialog = true;
        },
        updateOne(data){
            this.afterHide();
            this.settingForm = {...data};
            this.idEdit = data.name;
            this.showDialog = true;
        }
    }
}

</script>