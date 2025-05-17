<script setup>
 defineProps({data: Object})
</script>

<template>
<div class="hi-content d-flex" :class="{'hi-content-reverse': data.reverse}">
    <div class="hi-content-text" :style="{color: data.color, background: data.background}">
        <div class="hi-content-text-title">{{ data.title }}</div>
        <div class="hi-content-text-el" v-for="(d, i) in data.data" :key="`hic${i}${d}`">
            <check-icon />
            {{ d }}
        </div>
    </div>
    <div class="hi-content-slider">
        <v-carousel show-arrows="hover" cycle hide-delimiter-background>
            <v-carousel-item v-for="(img, i) in data.images" :key="i+data.title" >
                <v-img class="img-home" :src="img" contain :key="`${i}img-${data.title}`" />
            </v-carousel-item>
        </v-carousel>

        <!-- <el-carousel motion-blur>
            <el-carousel-item v-for="(img, i) in data.images" :key="i" >
                <el-image class="img-home" :src="img" fill="fill" :key="`${i}img-${data.title}`"/>
            </el-carousel-item>
        </el-carousel> -->
    </div>
</div>
</template>
<style>
.hi-content {
    max-height: 450px;
}
.hi-content-slider{
    flex: 1;
    position: relative;
}
.hi-content-text {
    display: flex;
    flex-direction: column;
    justify-content: center;
    flex: 1;
    padding: 20px;
    min-height: 350px;
    max-width: 50%;
}
.hi-content-text-title {
    font-size: 23px;
    font-weight: 900;
    margin-bottom: 10px;
}
.hi-content-text-el {
    font-size: 16px;
    font-weight: 500;
    opacity: .95;
    margin: 2px 5px;
}
.hi-content-reverse {
    flex-direction: row-reverse;
}
.hi-content .el-image.img-home {
    width: 100% !important;
    height: 100% !important;
}
.hi-content .v-window.v-window--show-arrows-on-hover.v-theme--light.v-carousel.v-carousel--hide-delimiter-background {
    height: 450px !important;
    max-height: 100%;
    max-width: 100%!important;
}
.hi-content button.v-btn.v-btn--elevated.v-btn--icon.v-theme--light.v-btn--density-default.v-btn--size-default.v-btn--variant-elevated {
    border-radius: 10px!important;
    background: white!important;
    width: 35px;
    height: 35px!important;
}

@media screen and (max-width: 700px) {
    .hi-content {
        flex-direction: column !important;
        max-height: fit-content;
    }
    .hi-content-text {
        height: min-content;
        max-width: 100%;
    }
}
</style>
