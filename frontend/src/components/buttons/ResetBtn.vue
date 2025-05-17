<template>
    <v-btn class="ct-btn btn-reset">
        <slot></slot>
    </v-btn>
</template>
<script lang="ts">
export default {
    
}
</script>
<style lang="css" scoped>
    .btn-reset{
        background-color: #ff760c; 
        color: white!important; 
        font-size: 12px;
    }
</style>