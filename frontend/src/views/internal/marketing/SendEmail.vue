<template>
  <div class="d-flex flex-start gap-15 flex-mobile-stretch">
    <Card class="flex-3p d-flex flex-column gap-small">
        <template #content>
            <div>{{$t('MARKETING.TITLE')}}:</div>
            <InputText type="text" class="w-100" :placeholder="$t('MARKETING.TITLE')" v-model="form.title" :class="{'p-invalid': validationErrors.title}"/>
            <small v-if="validationErrors.title" class="red--text">{{ validationErrors.title }}</small>
            <div>{{$t('MARKETING.CONTENT_LABEL')}}</div>
            <Editor v-model="form.content" editorStyle="height:70vh" />
            <small v-if="validationErrors.content" class="red--text">{{ validationErrors.content }}</small>
        </template>
    </Card>
    <Card class="flex-1p">
        <template #content>
            <div class="d-flex flex-column gap-small">
                <div class="d-flex flex-aligned gap-small">
                    <span>{{$t('MARKETING.TIMEOUT')}}:</span>
                    <span v-tooltip.top="$t('MARKETING.TIMEOUT_TOOLTIP')" class="pi pi-info-circle"></span>
                </div>
                <InputNumber v-model="form.timeout"  :min="0" showButtons buttonLayout="horizontal" :step="1" :suffix="' '+$t('MARKETING.MSECONDS')" fluid :class="{'p-invalid': validationErrors.timeout}">
                    <template #incrementbuttonicon>
                        <span class="mdi mdi-plus" />
                    </template>
                    <template #decrementbuttonicon>
                        <span class="mdi mdi-minus" />
                    </template>
                </InputNumber>
                <small v-if="validationErrors.timeout" class="red--text">{{ validationErrors.timeout }}</small>
                <div class="d-flex flex-aligned gap-small">
                    <span>{{$t('MARKETING.BATCH')}}:</span>
                    <span v-tooltip.top="$t('MARKETING.BATCH_TOOLTIP')" class="pi pi-info-circle"></span>
                </div>
                <InputNumber v-model="form.batchUnit" :min="0" showButtons buttonLayout="horizontal" :step="1" fluid :class="{'p-invalid': validationErrors.batchUnit}">
                    <template #incrementbuttonicon>
                        <span class="mdi mdi-plus" />
                    </template>
                    <template #decrementbuttonicon>
                        <span class="mdi mdi-minus" />
                    </template>
                </InputNumber>
                <small v-if="validationErrors.batchUnit" class="red--text">{{ validationErrors.batchUnit }}</small>
            </div>
             <div class="d-flex flex-column flex-md-row justify-content-end gap-2 mt-3">
                <SaveIconBtn :loading="loading" icon="mdi-send" class="flex-fill flex-md-grow-0" @click="submit">{{$t('GLOBAL.SEND')}}</SaveIconBtn>
            </div>
        </template>
    </Card>
     
  </div>
</template>

<script>
import Textarea from 'primevue/textarea';
import {$t } from "@/plugins/i18n";
import NotificationService from '@/services/common/NotificationService';
import MarketingService from '@/services/business/MarketingService'

export default {
  data() {
    return {
        submitted:false,
        loading:false,
        defaultData:{
            title: '',
            content: '',
            timeout:3000,
            batchUnit:50
        },
        form: {},
        service:new MarketingService(this)
    }
  },
  methods: {
    submit(){
        this.submitted = true;
        const hasErrors = Object.values(this.validationErrors).some(error => error !== null);

        if (hasErrors) {
            NotificationService.error($t('MARKETING.FORM_ERROR'));
            return;
        }

        this.service.sendMail({
            onSuccess: (response) => {
                this.resetData();
                NotificationService.successSwal($t("GLOBAL.DONE"),$t("GLOBAL.OPERATION_SUCCESS"));
            },
            onError: (error) => {
            },
            onComplete: () => {
                this.loading = false;
            },
            beforeSend: () => {
                this.loading = true;
             }
        },this.form)
    },
    resetData(){
        this.form = {...this.defaultData};
    }
  },
    computed: {
        validationErrors() {
            const errors = {
                title: null,
                content: null,
                timeout: null,
                batchUnit: null
            };

            if(!this.submitted) return errors;

            if (!this.form.title || this.form.title.trim().length < 3) {
                errors.title = this.$t('MARKETING.ERROR_TITLE_REQUIRED');
            }

            if (!this.form.content || this.form.content.trim().length < 10) {
                errors.content = this.$t('MARKETING.ERROR_CONTENT_REQUIRED');
            }

            if (!(this.form.timeout > 0)) {
                errors.timeout = this.$t('MARKETING.ERROR_TIMEOUT_INVALID');
            }

            if (!(this.form.batchUnit > 0)) {
                errors.batchUnit = this.$t('MARKETING.ERROR_BATCH_INVALID');
            }

            return errors;
        }
    },
    created() {
        this.resetData();
    },
}
</script>

<style scoped>

</style>