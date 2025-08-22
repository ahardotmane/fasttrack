<template lang="">
    <div class="d-flex flex-column gap-small attachment-container">
        <el-tooltip popper-class="attachment-tooltip" effect="dark" :content="name" placement="top" :z-index="4001" >
            <div class="attachment-wrapper">
                <div class="fs-img-displaywrapper">
                    <div class="overlay-d-img overlay">
                        <div class="d-flex flex-center gap-small">
                            <el-icon v-if="isImage" class="fz-24 white pointer" @click="showZoomImage(link)"><ZoomIn /></el-icon>
                            <el-icon class="fz-24 white pointer" @click="downloadImg()"><Download /></el-icon>
                            <el-icon class="fz-24 white pointer" @click="copyToClipBoard(link)"><CopyDocument /></el-icon>
                            <el-icon class="fz-24 red--text pointer" @click="$emit('remove')"><Delete /></el-icon>
                        </div>
                    </div>
                    <el-image v-if="isImage" :src="link" fit="contain" class="image-fit" />
                    <span v-else class="pi pi-paperclip fz-30"></span>
                </div>
            </div>
        </el-tooltip>
        <div class="d-flex flex-center">
            <Chip :label="getSize(size)" icon="pi pi-cloud" />
        </div>
    </div>
</template>
<script>
import {  Download,  ZoomIn,Delete,CopyDocument } from '@element-plus/icons-vue';
import { getSize } from "@/utils/FileUtils";
import { BASE_URL } from '@/config/env';
import { ASSETS_PATH } from '@/settings/backend-routes';

export default {
    emits:["remove"],
    components:{Download,  ZoomIn,Delete,CopyDocument},
    data() {
        return {
            isImage:false
        }
    },
    props:{
        name:{
            type:String,
            required:true
        },
        path:{
            type:String,
            required:true
        },
        size:{
            type:Number,
            required:true
        }
    },
    methods: {
        getSize(sizeInBytes){
            return getSize(sizeInBytes);
        },
        downloadImg(){
            window.open(`${BASE_URL}${ASSETS_PATH}/download?key=${this.path}`,"_blank");
        }
    },
    created() {
        this.checkImage(this.link, (data) => {
             this.isImage = data;
        });
    },
    computed: {
        link(){
            return this.generateR2Link(this.path);
        }
    },
}
</script>
<style lang="css">
.attachment-wrapper{
    width: 202px;
    height: 202px;
    border: 1px #333 solid;
    border-radius: 15px;
}
.attachment-container{
    max-width: 200px;
}
.fs-img-displaywrapper{
    width: 200px;
    height: 200px;
    position: relative;
    display: inline-block;
    display: flex;
    justify-content: center;
    align-items: center;
    border-radius: 15px;
}
.overlay-d-img {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 10000;
  opacity: 0;
  transition: opacity 0.3s ease;
  border-radius: 15px;
}
.fs-img-displaywrapper:hover .overlay {
  opacity: 1;
}
.image-fit,.image-fit img{
    max-width: 200px;
    max-height: 200px;
    object-fit: contain;
}
.attachment-tooltip {
  z-index: 9000 !important;
}
</style>