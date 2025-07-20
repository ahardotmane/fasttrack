<template>
  <div class="relative group cursor-pointer md:h-[20rem] md:w-[60rem] max-md:w-[90%] bg-[#f1f2f6] rounded-2xl p-3 flex flex-col">
    <div class="flex flex-row">
      <!-- Dynamic star rating based on review.rate -->
      <v-icon 
        v-for="star in 5" 
        :key="star"
        :color="star <= review.rate ? '#4169E1' : '#d1d5db'"
      >
        mdi-star
      </v-icon>
      <v-icon class="ml-auto mr-2 -rotate-45 right-0 group-hover:text-[#4169E1]">mdi-arrow-right</v-icon>
    </div>
    
    <!-- Review description as the main content -->
    <p class="text-base overflow-hidden max-h-[62%] line-clamp mt-4 text-justify font-sans">
      {{ review.description }}
    </p>
    
    <!-- Formatted date -->
    <p class="text-gray-400 mt-auto mb-2">{{ formattedDate }}</p>
  </div>
</template>

<script>
export default {
  name: 'ReviewCard',
  props: {
    review: {
      type: Object,
      required: true,
      default: () => ({
        description: '',
        rate: 5,
        createdAt: new Date().toISOString()
      })
    }
  },
  computed: {
    formattedDate() {
      try {
        const date = new Date(this.review.createdAt)
        return date.toLocaleDateString('en-GB', {
          day: 'numeric',
          month: 'long',
          year: 'numeric'
        })
      } catch (error) {
        return 'Unknown date'
      }
    }
  }
}
</script>

<style scoped>
.line-clamp {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 6; /* Adjust this number based on how many lines you want before the ellipsis */
  text-overflow: ellipsis;
}
</style>