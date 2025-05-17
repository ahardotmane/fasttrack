<template>
    <v-btn class="ct-btn btn-normal">
        <slot></slot>
    </v-btn>
</template>
<script lang="ts">
export default {
    
}
</script>
<style lang="css" scoped>
    .btn-normal{
        background-color: white; 
        color: black;
        border: 1px solid black;
    }
</style>