<template>
    <home-header />
    <div class="public-wrapper">
        <router-view></router-view>
    </div>
    <footer-component />
</template>

<script>
import HomeHeader from '@/components/home/HomeHeader.vue';

export default{
    components:{HomeHeader},
    created(){
        this.fetchPlans();
        this.fetchPlansDesc();
        this.loadSettings();
        this.fetchAirlines();
    }
}
</script>

<style scoped>
    .public-wrapper{
       padding-top: 100px;
       min-height: calc(100vh - 72px);
    }
    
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
        position: fixed;
        background: white;
        z-index: 1000;
        width: 100%;
        top: 0;
        max-height: 100px;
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
