<template>
  <div class="card-container">
    <span
      class="card-header"
      :style="{ background: `radial-gradient(circle, white, ${badgeColor})` }"
    />
    <h2 class="package-badge" :style="{ backgroundColor: badgeColor }">
      {{ packageName }}
    </h2>
    <h3 class="title">{{ title }}</h3>
    <div class="subtitle" :style="{ color: subtitleColor }">{{ subtitle }}</div>
    <p class="description">{{ description }}</p>
    <v-btn class="read-more-btn">Read More</v-btn>
  </div>
</template>
  
  <script>
export default {
  name: 'CardService',
  props: {
    packageName: {
      type: String,
      default: 'Silver Package'
    },
    badgeColor: {
      type: String,
      default: '#6b7280' // Default to slate-500
    },
    title: {
      type: String,
      default: 'VIP Meet & Greet'
    },
    subtitle: {
      type: String,
      default: 'Seamless assistance for all journeys 🔥'
    },
    subtitleColor: {
      type: String,
      default: '#FB8C00' // Default to slate-600
    },
    description: {
      type: String,
      default:
        'Experience personalized airport assistance with our VIP Meet & Greet Service. Our professional team will warmly welcome you upon your arrival to the airport, help with luggage, assist through airport formalities, ensuring a smooth passage.'
    }
  }
}
</script>
  
  <style scoped>
.card-container {
  @apply relative p-6 w-80 h-[28rem] flex flex-col bg-white border border-gray-200 rounded-md;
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