<template>
    <GlobalIconBtn v-bind="$props" class="icon-blank">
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
    }
}
</script>
<style lang="css" scoped>
    .icon-blank {
        background-color: #fff; 
        color: black!important; 
        font-size: 12px;
    }
</style>