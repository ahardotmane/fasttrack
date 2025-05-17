<template>
    <v-btn class="ct-btn btn-expanded">
        <slot></slot>
    </v-btn>
</template>
<script lang="ts">
export default {
    
}
</script>
<style lang="css" scoped>
    .btn-expanded{
        background-color: #FFFFFF; 
        border: 1px solid grey; 
        font-size: 12px;
    }
</style>