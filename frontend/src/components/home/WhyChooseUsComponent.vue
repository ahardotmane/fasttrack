<template>
    <div class="home-reasons">
            <div class="home-title">Why Choose Us</div>
            <div class="home-description" style="margin-bottom: 10px;">
                Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae
            </div>
            <div class="home-reasons-container d-flex flex-wrap mx-auto">
                <WhyChooseUsElement v-for="(reason, index) in reasons" :key="`wcu${index}`" :reason="reason" />
            </div>
        </div>
</template>

<script setup>
    import {ref} from 'vue';
    import WhyChooseUsElement from '@/components/home/element-component/WhyChooseUsElement.vue';
    import WhyChooseUsReasons from '@/globalvars/home/why-choose-us';

    const reasons = ref(WhyChooseUsReasons);
</script>

<style lang="css" scoped>
    .home-reasons {
        padding: 30px 20px;
        position: relative;
        overflow: hidden;
    }
    .home-reasons-container {
        gap: 15px;
        justify-content: space-between;
        max-width: 1000px;
    }
</style>