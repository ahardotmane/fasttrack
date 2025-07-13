<template>
    <v-btn class="mdi" 
    :class="{'active':isActive,'inactive':!isActive}"
    :size="size"
    @click="confirm"
    :aria-pressed="activate">
        <slot></slot>
    </v-btn>
</template>

<script>

export default {
    props: {
        size:{
            type: Number,
            default(){
                return 30;
            }
        }, 
        isActive:{
            type: Boolean,
            default(){
                return false;
            }
        },
        activate: {
            type: Boolean,
            default(){
                return false;
            }
        },
    },
    methods: {
        confirm(){
            this.$emit('update:activate', !this.activate);
        },
    }
}
</script>

<style lang="css" scoped>
    .active {
        color: var(--fs-succes-color);
        background-color: transparent;
    }

    .inactive {
        color: var(--fs-error-color);
        background-color: transparent;
    }
</style>