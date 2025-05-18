<template>
    <GlobalIconBtn v-bind="$props" class="icon-outlined-primary">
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
    .icon-outlined-primary {
        color: var(--fs-primary-color)!important; 
        background: white; 
        border: 1px solid var(--fs-primary-color);
        font-size: 12px;
        transition: .6s, background-position 0s;
    }
    .icon-outlined-primary:hover {
        background-color: var(--fs-primary-color); 
        color: white!important; 
        font-size: 12px;
    }
</style>