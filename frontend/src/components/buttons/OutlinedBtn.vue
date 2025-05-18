<template>
<v-btn class="btn-outlined" :class={[type]:true}>
    <slot></slot>
</v-btn>
</template>

<script setup>
const props = defineProps({
    type: String,
    default: "primary"
})
</script>

<style lang="css">
.btn-outlined {
    background-color: transparent;
    color: black;
    font-size: 14px;
    box-shadow: unset!important;
    border: 2px solid #000;
    border-radius: 6px;
    font-weight: 600;
}
.btn-outlined.primary{
    color: var(--fs-primary-color);
    border-color: var(--fs-primary-color);
    transition: .6s, background-position 0s;
    background: linear-gradient(var(--fs-primary-color) 0 0) var(--p, 0) / var(--p, 0) no-repeat;
}
.btn-outlined.primary:hover{
    color: #fff;
    --p: 100%;
    background-color: #0A47EC !important;
}
</style>
