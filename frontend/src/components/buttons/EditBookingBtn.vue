<template>
    <v-btn class="mdi mdi-airplane-cog active"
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
        color: var(--fs-primary-color);
        background-color: transparent;
    }
</style>