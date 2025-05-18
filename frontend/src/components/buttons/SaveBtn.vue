<template>
    <v-btn style="color: white" class="ct-btn btn-save" :size="size">
        <slot></slot>
    </v-btn>
</template>
<script lang="ts">
export default {
    props: ["size"]
}
</script>
<style lang="css" scoped>
    .btn-save{
        background-color: var(--fs-save-color); 
        color: black;
        font-size: 12px;
    }
</style>