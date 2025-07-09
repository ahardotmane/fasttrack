<script setup>
    import HomeHeader from '@/components/home/HomeHeader.vue';
</script>

<template>
    <div>
        <home-header />
        <top-image />
        <offers />
        <customer-reviews />
        <why-component />
        <blogs-list />
        <router-view></router-view>
        <footer-component />
    </div>
</template>

<style scoped>
    .home-title {
        font-size: 30px;
        text-align: center;
        font-weight: 700;
    }
    .home-description {
        max-width: 700px;
        text-align: center;
        margin: auto;
        margin-bottom: 30px;
        color: #424242;
        font-size: 16px;
    }
    .home-header {
        padding-top: 80px;
    }
    .home-header .nb-default {
        border-bottom: 1px solid #F5F5F5;
        box-shadow: 0 0 2px #00000047;
        position: fixed;
        background: #ffff;
        z-index: 1000;
        top: 0;
    }
</style>
