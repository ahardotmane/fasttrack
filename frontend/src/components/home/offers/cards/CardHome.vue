<template>
  <div class="card-container">
    <span
      class="card-header"
      :style="{ background: `radial-gradient(circle, white, ${badgeColor})` }"
    />
    <h2 class="package-badge" :style="{ backgroundColor: badgeColor }">
      {{ displayPackageName }}
    </h2>
    <h3 class="title">{{ displayTitle }}</h3>
    <div class="subtitle" :style="{ color: subtitleColor }">{{ displaySubtitle }}</div>
    <p class="description">{{ displayDescription }}</p>
    <router-link to="/airport-services" class="nb-link read-more-btn mx-auto">
      <v-btn class="">{{ $t('FAST_TRACK.READ_MORE') }}</v-btn>
    </router-link>
  </div>
</template>

<script>
export default {
<<<<<<<< HEAD:frontend/src/components/home/offers/cards/CardHome.vue
  name: 'CardHome',
========
  name: 'CardService',
>>>>>>>> refs/heads/main:frontend/src/components/home/offers/cards/CardService.vue
  props: {
    packageName: {
      type: String,
      default: ''
    },
    badgeColor: {
      type: String,
      default: '#6b7280' // Default to slate-500
    },
    title: {
      type: String,
      default: ''
    },
    subtitle: {
      type: String,
      default: ''
    },
    subtitleColor: {
      type: String,
      default: '#FB8C00' // Default to slate-600
    },
    description: {
      type: String,
      default: ''
    }
  },
  computed: {
    displayPackageName() {
      return this.packageName || this.$t('FAST_TRACK.SILVER_PACKAGE')
    },
    displayTitle() {
      return this.title || this.$t('FAST_TRACK.VIP_MEET_GREET')
    },
    displaySubtitle() {
      return this.subtitle || this.$t('FAST_TRACK.VIP_MEET_GREET_SUBTITLE')
    },
    displayDescription() {
      return this.description || this.$t('FAST_TRACK.VIP_MEET_GREET_DESCRIPTION')
    }
  }
}
</script>

<style scoped>
.card-container {
  @apply relative p-6 w-80 h-[30rem] flex flex-col bg-white border border-gray-200 rounded-md;
}

.card-header {
  @apply absolute top-0 right-0 w-full h-4 rounded-t-md;
}

.package-badge {
  @apply text-base text-white px-2 py-0.5 rounded-full w-fit uppercase;
}

.title {
  @apply text-2xl font-sans;
}

.subtitle {
  @apply font-sans font-semibold text-lg mt-2;
}

.description {
  @apply text-justify font-sans mt-4;
}

.read-more-btn {
  @apply bg-transparent mt-auto  text-black rounded-md px-4 py-2;
}
</style>