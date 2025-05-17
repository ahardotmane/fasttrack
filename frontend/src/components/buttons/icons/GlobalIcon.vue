<template>
    <v-btn class="icon-btn" :style="{'background-color':color}">
        <div class="d-flex gap-small flex-aligned p-1">
            <div>
                <v-icon :style="{'font-size':iconSize+'!important'}" class="fz-22" v-if="icon">{{ icon }}</v-icon>
            </div>
            <div v-if="!iconOnly">
                <slot></slot>
            </div>
        </div>
    </v-btn>
</template>
<script lang="ts">
export default {
    props:{
        icon:{
            type:String,
            required:true
        },
        iconOnly:{
            type:Boolean,
            default(){
                return false;
            }
        },
        color:{
            type:String,
            default(){
                return null;
            }
        },
        iconSize:{
            type:String,
            default(){
                return "22px";
            }
        }
    },
}
</script>
<style lang="css" scoped>

</style>