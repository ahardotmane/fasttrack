<template>
    <div class="home-services">
            <div class="home-title">Our Services</div>
            <div class="home-description">
                Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae
            </div>
            <div class="home-services-container d-flex flex-wrap mx-auto">
                <service-element v-for="(service, index) in services" :key="`sv${index}`" :service="service" />
            </div>
            <div class="service-circle"></div>
        </div>
</template>

<script setup>
    import {ref} from 'vue';
    import ServiceElement from '@/components/home/element-component/ServiceElement.vue';
    import ourServices from '@/globalvars/home/our-services';

    const services = ref(ourServices);
</script>

<style lang="css" scoped>
    .home-services {
        background: #f1f4fe75;
        border: 1px solid #EEEEEE;
        border-left: 0;
        border-right: 0;
        padding: 30px 20px;
        position: relative;
        overflow: hidden;
    }
    .home-services-container {
        gap: 15px;
        justify-content: space-between;
        max-width: 1000px;
    }
    .service-circle {
        position: absolute;
        width: 300px;
        height: 400px;
        border-radius: 50px;
        background: #a3baf9;
        right: -120px;
        bottom: -100px;
        z-index: -1;
        rotate: 45deg;
    }
</style>