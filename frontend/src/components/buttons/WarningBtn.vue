<template>
    <v-btn class="ct-btn btn-warning">
        <slot></slot>
    </v-btn>
</template>
<script lang="ts">
export default {
    
}
</script>
<style lang="css" scoped>
    .btn-warning{
        background-color: rgb(219 195 65); 
        color: black; 
        font-size: 12px;
    }
</style>