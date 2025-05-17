<template lang="">
    <OutlinedPrimaryIconBtn v-if="!hidden" class="to-top-btn" transition="slide-y-reverse-transition" icon="mdi-chevron-double-up" icon-only @click="goTop"/>
</template>
<script>
export default {
    data() {
        return {
            hidden:true
        }
    },
    methods: {
        goTop() {
          window.scrollTo({
            top: 0,
            behavior: 'smooth'
          });
        },
        checkHidden() {
          const scrollPosition = window.scrollY;
          if (scrollPosition < 300) {
            this.hidden = true;
          } else {
            this.hidden = false;
          }
        }
    },
    mounted() {
        this.checkHidden();
        window.addEventListener('scroll', this.checkHidden);
    },
    beforeUnmount() {
        window.removeEventListener('scroll', this.handleScroll);
    }
}
</script>
<style lang="css" scoped>
    .to-top-btn{
        position: fixed;
        bottom: 20px;
        right: 20px;
        z-index:100000;
    }
</style>