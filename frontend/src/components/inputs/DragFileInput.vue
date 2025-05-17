<template lang="">
    <el-upload ref="elUpload" v-model:file-list="files" :accept="accept" :on-exceed="LimitReach" class="d-flex flex-column gap-small flex-aligned" :limit="limit" :multiple="multiple" action="#" list-type="picture-card" drag 
        :auto-upload="false" :on-preview="zoom" :class="{'hidden-upload':files?.length===limit}">
        <el-icon><Plus /></el-icon>
        <template #tip>
            <el-alert v-if="!hideTip" :title="tip" class="upload-tip" type="info" show-icon/>
        </template>
    </el-upload>
    <div class="d-flex flex-center">
        <SaveIconBtn icon="mdi-cloud-upload" class="mt-2 mb-2" v-if="!hideSubmitBtn&&files?.length>0" @click="$emit('submitted',getFiles(files))">
            Submit
        </SaveIconBtn>
    </div>
</template>
<script>
import { Plus } from '@element-plus/icons-vue';
import NotificationService from '@/services/common/NotificationService';

export default {
    emits:["onchange","submitted"],
    components:{Plus},
    props:{
        limit:{
            type:Number,
            default: 1
        },
        tip:{
            type:String,
            default:"Click or drag to upload"
        },
        hideTip:{
            type:Boolean,
            default: false
        },
        multiple:{
            type:Boolean,
            default: false
        },
        accept:{
            type:String,
            default: "*"
        },
        hideSubmitBtn:{
            type:Boolean,
            default: false
        }
    },
    data() {
        return {
            files:[]
        }
    },
    watch:{
        files(){
           this.$emit("onchange",this.getFiles(this.files))
        }
    },
    methods: {
        clear(){
            this.$refs?.elUpload?.clearFiles();
        },
        LimitReach(){
            NotificationService.warning(`You already reached upload limit: ${this.limit} file${this.limit>1?'s':''}`)
        },
        zoom(data){
            this.showZoomImage(data?.url)
        },
        getFiles(files){
            if(files?.length<0) return this.limit===1?null:[];
            if(this.limit===1) files[0].raw;
            return files.map(e=>e.raw);
        }
    },
}
</script>
<style lang="css">
.upload-tip{
    width:fit-content;
}
.hidden-upload .el-upload.el-upload--picture-card.is-drag
{
    display:none!important;
}
</style>