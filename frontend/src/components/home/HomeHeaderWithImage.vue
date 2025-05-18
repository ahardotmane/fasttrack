<script setup>

 defineProps({data: Object})
</script>
<template>
    <div class="home-header d-flex flex-center">
            <div class="home-header-container d-flex">
                <div class="d-flex flex-columns flex-center">
                    <div class="home-header-title">
                        {{ data.title }}
                    </div>
                    <div class="home-header-description">
                        <div class="hi-content-text-el" v-for="(d, i) in data.data" :key="`hic${i}${d}`">
                            <check-icon />
                            {{ d }}
                        </div>                    </div>
                    <v-carousel style="height: 350px;" show-arrows="hover" cycle hide-delimiter-background>
                        <v-carousel-item v-for="(img, i) in data.images" :key="i+data.title" >
                            <v-img class="img-home" :src="img" contain :key="`${i}img-${data.title}`" />
                        </v-carousel-item>
                    </v-carousel>
                </div>
            </div>
        </div>
        <div class="separator-home" />
</template>
<style>
header.home-header {
    min-height: 100vh;
    min-height: 100svh;
    flex-direction: column;
}
.home-header-container {
    flex: 1;
    padding: 20px;
    max-width: 1200px;
    margin: auto;
    flex-direction: column;
    align-items: center;
    justify-content: space-around;
}
.home-header-title {
    font-size: 45px;
    font-weight: bold;
    max-width: 800px;
    width: 90%;
    min-width: 300px;
    padding: 20px 0;
    text-align: center;
    font-family: Inter, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Fira Sans', 'Droid Sans', 'Helvetica Neue', sans-serif;
}
span.primary {
    color: var(--fs-primary-color);
}
.home-header-description {
    max-width: 750px;
    text-align: center;
    width: 88%;
    min-width: 300px;
    color: #2a2a2a;
    padding: 20px 0;
}
.home-header-btns {
    width: fit-content;
    display: flex;
    gap: 11px;
    padding: 20px;
    margin: auto;
}
.home-btn {
    min-height: 45px;
    width: 150px;
    font-size: 14px !important;
    box-shadow: none!important;
}
.separator-home {
    width: 50%;
    height: 2px;
    background: #BDBDBD;
    margin: auto;
    margin-top: 45px;
    max-width: 500px;
}
#homeSimple .home-header-title {
    color: var(--fs-primary-color);
    font-size: 35px;
}
.separator-home:last-child {
    display: none;
}
#homeSimple nav.nb-default.w-100 {
    box-shadow: 0 0 2px #7b7b7b45;
    border-bottom: 1px solid #EEEEEE;
}
#homeSimple .home-header {
    padding-top: 25px!important;
}
</style>
