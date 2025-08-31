<template>
  <div class="w-full flex flex-col" v-animateonscroll="{ enterClass: 'animate-fade-in-10 animate-spin-in-45 animate-slide-in-from-t-16' }">
    <h1 class="mt-10 font-sans font-semibold max-md:text-2xl md:text-3xl text-center">
      {{ $t('WHY_CHOOSE.TITLE') }}
    </h1>
    <p class="mx-auto max-md:text-base md:text-lg font-sans max-md:w-[80%] max-md:mx-auto max-md:text-center">
      {{ $t('WHY_CHOOSE.SUBTITLE') }}
    </p>
    <div class="gap-x-10 mx-auto flex md:flex-row max-md:flex-col max-md:gap-4">
      <why-features 
        :title="$t('WHY_CHOOSE.VIP_ARRIVAL.TITLE')"
        :description="$t('WHY_CHOOSE.VIP_ARRIVAL.DESCRIPTION')"
        :button-text="$t('WHY_CHOOSE.VIP_ARRIVAL.BUTTON')"
        image-src="/vip-arrival.jpg"
      />
      <why-features 
        :title="$t('WHY_CHOOSE.VIP_DEPARTURE.TITLE')"
        :description="$t('WHY_CHOOSE.VIP_DEPARTURE.DESCRIPTION')"
        :button-text="$t('WHY_CHOOSE.VIP_DEPARTURE.BUTTON')"
        image-src="/vip-departure.jpeg"
      />
      <why-features 
        :title="$t('WHY_CHOOSE.VIP_LOUNGE.TITLE')"
        :description="$t('WHY_CHOOSE.VIP_LOUNGE.DESCRIPTION')"
        :button-text="$t('WHY_CHOOSE.VIP_LOUNGE.BUTTON')"
        image-src="/vip-lounge.webp"
      />
    </div>
  </div>
</template>

<script>
import WhyFeatures from './features/WhyFeatures.vue'

export default {
  name: 'WhyChooseFastTrack',
  components: {
    WhyFeatures
  }
}
</script>

<style scoped>
</style>