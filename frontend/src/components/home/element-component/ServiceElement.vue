<template>
    <div class="service-element">
        <div class="service-icon">
            <v-icon>{{service.icon}}</v-icon>
        </div>
        <div class="service-title">{{ service.title }}</div>
        <div class="service-description">{{ service.description }}</div>
    </div>
</template>

<script setup>
    defineProps({service: Object});
</script>

<style lang="css" scoped>
    .service-element {
        display: flex;
        flex-direction: column;
        border-radius: 14px;
        padding: 15px 20px;
        background: #fff;
        border: 1px solid #E0E0E0;
        flex: 1;
        min-width: 300px;
    }
    .service-icon {
        width: 45px;
        height: 45px;
        background: #f9faff;
        border-radius: 8px;
        display: flex;
        align-items: center;
        justify-content: center;
        color: var(--fs-primary-color);
        border: 1px solid #E0E0E0;
        font-size: 18px;
        margin-bottom: 10px;
    }
    .service-title {
        font-weight: 700;
        font-size: 17px;
    }
    .service-description {
        flex: 1;
        font-size: 14px;
        margin-top: 5px;
        color: #616161;
    }
</style>