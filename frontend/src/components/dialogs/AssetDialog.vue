<template lang="">
    <Dialog v-model:visible="visible" :draggable="false" :base-z-index="150" :close-on-escape="false" @update:visible="onDialogUpdate" maximizable modal :style="{ width: '70rem' }" :breakpoints="{ '1199px': '80vw', '575px': '90vw' }">
        <div class="d-flex flex-end">
            <IconField class="attachment-search">
                <InputIcon class="pi pi-search" />
                <InputText v-model="search" class="w-100" placeholder="Search" />
            </IconField>
        </div>
        <template v-if="!loading">
            <template v-if="filteredData?.length>0">
                <div class="d-flex flex-center gap-15 flex-wrap" >
                    <AttachmentDisplay v-for="(item,i) in paginatedData" :name="item.name" :path="item.path" :size="item.size" :key="item.path" @remove="removeByKey(item.path)"/>
                </div>
                <div class="d-flex flex-center mt-2">
                    <PaginationComponent :total="filteredData.length" v-model="pagination" />
                </div>
            </template>
            <div v-else class="empty-skelet-container">
                <el-empty :description="$t('GLOBAL.EMPTY')" />
            </div>
        </template>
        <div class="d-flex flex-center" v-else>
            <ProgressSpinner  />
        </div>
        <template #header>
            <div class="d-flex flex-aligned gap-small">
                <span class="p-dialog-title">{{$t('ASSETS.TITLE')}}</span>
                <FileUpload mode="basic" name="file" :disabled="loading" :url="backendPath" :maxFileSize="1000000000000" @upload="onUpload" @before-send="beforeUpload" @error="onErrorUpload" :auto="true" :chooseLabel="$t('ASSETS.UPLOAD')" />
            </div>
        </template>
    </Dialog>
</template>
<script>
import AttachmentDisplay from '@/components/common/AttachmentDisplay.vue';
import AssetsService from '@/services/business/AssetsService';
import { paginateData } from "@/utils/globalFunctions.ts";
import { BASE_URL } from '@/config/env';
import { ASSETS_PATH } from '@/settings/backend-routes';
import NotificationService from '@/services/common/NotificationService'

export default {
    data() {
        return {
            assetsService:new AssetsService(this),
            assets:[],
            search:"",
            pagination: {
                currentPage: 1,
                pageSize: 10,
            },
            loading:false
        }
    },
    props:{
        modelValue:{
            type:Boolean,
            default: false
        }
    },
    components:{
        AttachmentDisplay
    },
    methods: {
        onUpload({xhr}){
            this.releaseScreen();
            this.assets.unshift(JSON.parse(xhr.response))
            NotificationService.success(this.$t('ASSETS.UPLOADED'))
        },
        onErrorUpload(){
            this.releaseScreen();
            NotificationService.error(this.$t('ASSETS.UPLOADED_ERROR'))
        },
        beforeUpload(){
            this.blockScreen();
        },
        onDialogUpdate(val) {
            this.visible = val;
        },
        fetchAssets(){
            this.assetsService.getAssets({
                onSuccess: (data) => {
                    this.assets = data;
                },
                onError: (error) => {},
                onComplete: () => {this.loading=false;},
                beforeSend: () => {this.loading=true;}
            })
        },
        removeByKey(key){
            NotificationService.confirm(this.$t('GLOBAL.DELETE_MESSAGE'),{
                done:()=>{
                    this.assetsService.deleteAsset({
                        onSuccess: (data) => {
                            NotificationService.success(this.$t("GLOBAL.DELETED_SUCCES"))
                            this.assets = this.assets.filter(e=>e.path!==key);
                        },
                        onError: (error) => {
                            NotificationService.error(this.$t("GLOBAL.DELETED_ERROR"))
                        },
                        onComplete: () => {},
                        beforeSend: () => {}
                    },key)
                },
                cancel:()=>{

                }
            })
        }
    },
    computed: {
        visible: {
            get() {
                return this.modelValue;
            },
            set(val) {
                this.$emit('update:modelValue', val);
            },
        },
        filteredData(){
            if(this.search?.trim()?.length>0){
                return this.assets.filter(e=>e.name.includes(this.search?.trim()));
            }
            return this.assets;
        },
        paginatedData() {
            return paginateData(this.filteredData, this.pagination.pageSize, this.pagination.currentPage);
        },
        backendPath(){
            return BASE_URL+ASSETS_PATH+"/upload";
        }
    },
    created() {
        this.fetchAssets();
    },
}
</script>
<style lang="css">
.attachment-search{
    max-width: 500px;
    width: 100%;
    margin-bottom: 10px;
}
.attachment-upload-button{
    font-size: 24px;
    padding:10px;
    border:1px solid black;
    border-radius: 50%;
    cursor: pointer;
}
</style>