<template>
    <v-btn class="ct-btn btn-primary" :size="size">
        <slot></slot>
    </v-btn>
</template>
<script lang="ts">
export default {
    props: ["size"]
}
</script>
<style lang="css" scoped>
    .btn-primary{
        background-color: var(--fs-primary-color); 
        color: white!important; 
        font-size: 12px;
    }
</style>