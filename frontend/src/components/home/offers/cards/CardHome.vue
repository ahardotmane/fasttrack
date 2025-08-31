<template>
  <div class="card-container">
    <span class="card-header" :style="{ background: `radial-gradient(ellipse, white, ${badgeColor})` }"/>
    <h3 class="title">{{ displayTitle }}</h3>
    <div class="subtitle" :style="{ color: subtitleColor }">{{ displaySubtitle }}</div>
    <p class="description">{{ displayDescription }}</p>
    <router-link :to="'/services/'+code" class="mx-auto">
      <outlined-btn type="primary">{{
        $t('FAST_TRACK.READ_MORE')}}
      </outlined-btn>
    </router-link>
  </div>
</template>

<script>
export default {
  name: 'CardHome',
  props: {
    badgeColor: {
      type: String,
      default: '#00000' // Default to slate-500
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
      default: '#000000' // Default to slate-600
    },
    description: {
      type: String,
      default: ''
    },
    code: {
      type: String,
      default: ''
    }
  },
  computed: {
    displayTitle() {
      return this.title 
    },
    displaySubtitle() {
      return this.subtitle
    },
    displayDescription() {
      return this.description
    }
  }
}
</script>

<style scoped>
.card-container {
  @apply relative p-6 w-80 flex flex-col bg-white border border-gray-200 rounded-md;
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
  @apply text-justify font-sans mt-4 h-[150px] line-clamp-6 overflow-hidden;
}

.read-more-btn {
  @apply bg-transparent mt-auto  text-black rounded-md px-4 py-2;
}
</style>