<template lang="">
    <vue-easy-lightbox :class="{'ct-zoomer-flexible':flexibleMode}"
      :visible="zoomerVisible"
      :imgs="zoomerData"
      :index="index"
      @hide="hideZoom"
      :mask-closable="!flexibleMode"
    >
    <template v-if="flexibleMode" v-slot:close-btn="{  }"></template>
    <template v-slot:toolbar="{ toolbarMethods }">
        <div class="vel-toolbar">
            <div role="button" @click="toolbarMethods.zoomIn" aria-label="zoom in button" class="toolbar-btn toolbar-btn__zoomin">
                <svg class="vel-icon icon" aria-hidden="true"><use xlink:href="#icon-zoomin"></use></svg>
            </div>
            <div role="button" @click="toolbarMethods.zoomOut" aria-label="zoom out button" class="toolbar-btn toolbar-btn__zoomout">
                <svg class="vel-icon icon" aria-hidden="true"><use xlink:href="#icon-zoomout"></use></svg>
            </div>
            <div role="button" @click="toolbarMethods.resize" aria-label="resize image button" class="toolbar-btn toolbar-btn__resize">
                <svg class="vel-icon icon" aria-hidden="true"><use xlink:href="#icon-resize"></use></svg>
            </div>
            <div role="button" @click="toolbarMethods.rotateLeft" aria-label="image rotate left button" class="toolbar-btn toolbar-btn__rotate">
                <svg class="vel-icon icon" aria-hidden="true"><use xlink:href="#icon-rotate-left"></use></svg>
            </div>
            <div role="button" @click="toolbarMethods.rotateRight" aria-label="image rotate right button" class="toolbar-btn toolbar-btn__rotate">
                <svg class="vel-icon icon" aria-hidden="true"><use xlink:href="#icon-rotate-right"></use></svg>
            </div>
            <div role="button" @click="copyToClipBoard(providedName)" v-if="providedName" aria-label="image rotate right button" class="toolbar-btn toolbar-btn__rotate">
                <el-tooltip content="Copy image name" placement="top">
                    <v-icon class="ct-toolbar-icon">mdi-content-copy</v-icon>
                </el-tooltip>
            </div>
            <!--<el-popover :visible="showComment" :show-arrow="false" v-if="commentItem" persistent popper-class="zoomer-comment-popover" placement="top" title="Comments" :tabindex="4000000000" :width="500" trigger="click">
                <template #reference>
                    <div role="button" @click="showComment=true;" aria-label="image rotate right button" class="toolbar-btn toolbar-btn__rotate">
                        <el-tooltip content="Open comments" placement="top">
                            <v-icon class="ct-toolbar-icon">mdi-comment-text-multiple</v-icon>
                        </el-tooltip>
                    </div>
                </template>
                <template>
                    <div class="d-flex flex-column gap-small">
                        <v-textarea hide-details class="w-100" :auto-grow="true" :rows="1" :max-rows="3" :dense="true" variant="outlined" label="Comment" v-model="comment"></v-textarea>
                        <div class="d-flex w-100 flex-end gap-small">
                            <el-button class="m-0" type="danger" circle @click="showComment=false;comment=commentItem.comment;">
                                <template #icon>
                                    <Close />
                                </template>
                            </el-button>
                            <el-button class="m-0" type="success" circle @click="callback(this.comment)">
                                <template #icon>
                                    <Check />
                                </template>
                            </el-button>
                        </div>
                    </div>
                </template>
            </el-popover>-->
            <div role="button" @click="flexibleMode=!flexibleMode" aria-label="image rotate close button" class="toolbar-btn toolbar-btn__rotate">
                <el-tooltip :content="flexibleMode?'Disable flexible display mode':'Enable flexible display mode'" placement="top">
                    <v-icon class="ct-toolbar-icon">mdi-circle-expand</v-icon>
                </el-tooltip>
            </div>
            <div v-if="flexibleMode" role="button" @click="setZoomerVisibility(false)" aria-label="image rotate close button" class="toolbar-btn toolbar-btn__rotate">
                <svg class="vel-icon icon" aria-hidden="true"><use xlink:href="#icon-close"></use></svg>
            </div>
        </div>
    </template>
</vue-easy-lightbox>
</template>
<script>
import ZoomerModeIcon from '@/components/icons/common/ZoomerModeIcon.vue';
import {
  Check,
  Close
} from '@element-plus/icons-vue'

export default {
    components:{ZoomerModeIcon,Check,Close},
    data() {
        return {
            index: 0,
            comment:null,
            showComment:false
        }
    },
    watch: {
        'commentItem.comment':{
            handler(){
                this.showComment=false;
                if(this.commentItem?.comment)
                    this.comment = this.commentItem.comment;
                else
                    this.comment = null;
            },
            immediate:true
        },
        zoomerVisible(){
            if(!this.zoomerVisible){
                this.showComment=false;
            }
        }
    },
    computed: {
        providedName(){
            if(!this.zoomerData?.length) return null;
            const selected = this.zoomerData[this.index];
            if(selected['title']) return selected.title;
            return null;
        },
        commentItem(){
            if(!this.zoomerData?.length) return null;
            const selected = this.zoomerData[this.index];
            if(selected['comment']) return selected.comment;
            return null;
        },
        callback(){
            if(!this.zoomerData?.length) return null;
            const selected = this.zoomerData[this.index];
            if(selected['callback']) return selected.callback;
            return null;
        }
    },
}
</script>
<style lang="css">
.ct-toolbar-icon{
    font-size: 1em;
}
.zoomer-comment-popover{
    z-index:40000000!important;
    inset:auto 10px 30px auto!important;
}
</style>