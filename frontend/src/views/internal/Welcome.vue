<template>
  <div class="d-flex flex-center flex-column gap-15 h-80vh">
    <div class="svg-access-denied-container">
      <WelcomeSvg />
    </div>

    <div class="mx-auto md:w-[60%] max-md:w-[90%] text-center px-4">
      <h1 class="text-3xl md:text-4xl font-semibold font-sans leading-tight mb-4">
        {{ $t('GLOBAL.WELCOME') }} <span class="domain-name">{{ capitalizedDomain }}</span>
      </h1>
      <p class="description">
        {{ $t('GLOBAL.ENJOY') }} <span class="vip">{{ $t('VIP.TITLE') }} </span> {{ $t('GLOBAL.DESCRIPTION_VIP') }}
      </p>
    </div>
  </div>
</template>

<script>
import {$t } from "@/plugins/i18n";

export default {
  name: "WelcomePage",
  computed: {
    capitalizedDomain() {
      const hostname = window.location.hostname.replace('www.', '');
      const nameOnly = hostname.split('.')[0]; 
      return nameOnly
      .split('-')                          
      .map(part => part.charAt(0).toUpperCase() + part.slice(1))
      .join('-');                        
}

  },
};
</script>

<style scoped>
h1 {
  font-family: 'Inter', sans-serif;
  color: #222;
}

.domain-name {
  color: #C9A227;
  font-weight: 700;
}

.description {
  font-size: 18px;
  color: #555;
  max-width: 600px;
  margin: 0 auto;
}

.vip {
  color: #C9A227;
  font-weight: 600;
}

.mx-auto {
  margin-left: auto;
  margin-right: auto;
}
</style>
