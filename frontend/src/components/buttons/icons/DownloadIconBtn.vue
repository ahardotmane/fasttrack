<template>
    <GlobalIconBtn v-bind="$props" class="icon-download">
        <slot></slot>
    </GlobalIconBtn>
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
    .icon-download {
        background-color: #643a71;
        color: white; 
        font-size: 12px;
    }
</style>