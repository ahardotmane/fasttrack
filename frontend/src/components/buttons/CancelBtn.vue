<template>
    <v-btn class="ct-btn btn-cancel" :size="size">
        <slot></slot>
    </v-btn>
</template>
<script lang="ts">
export default {
  props: ["size"]
}
</script>
<style lang="css" scoped>
    .btn-cancel{
        background-color: var(--fs-error-color); 
        color: white!important; 
        font-size: 12px;
    }
</style>