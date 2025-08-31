<template>
    <v-btn class="mdi mdi-delete-empty-outline active"
    :size="size">
        <slot></slot>
    </v-btn>
</template>

<script>

export default {
    props:{
        size:{
            type: Number,
            default(){
                return 30;
            }
        }
    }
}
</script>

<style lang="css" scoped>
    .active {
        background-color: transparent;
        color: var(--fs-error-color)
    }
</style>