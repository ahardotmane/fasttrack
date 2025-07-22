<template>
  <div class="w-full flex flex-col mt-10">
    <div class="mx-auto md:w-[40%] max-md:w-[80%] flex">
      <h1 class="font-sans font-semibold text-3xl mx-auto">{{ $t('REVIEWS.OPINION_CLIENT') }}</h1>
    </div>
    <div class="w-fit flex flex-row gap-x-10 mx-auto my-10">
      <p
        @click="previousReview"
        class="my-auto cursor-pointer md:ml-auto max-md:ml-[1rem] text-5xl text-[#D4AF37] hover:opacity-75"
      >
        &lt;
      </p>
      <review-card 
        v-if="currentReview"
        :review="currentReview"
      />
      <p
        @click="nextReview"
        class="my-auto cursor-pointer md:ml-4 max-md:mr-4 text-5xl text-[#D4AF37] hover:opacity-75"
      >
        &gt;
      </p>
    </div>
    <div v-if="loading" class="text-center text-gray-500">
      Loading reviews...
    </div>
    <div v-if="error" class="text-center text-red-500">
      {{ error }}
    </div>
  </div>
</template>

<script>
import ReviewCard from './review-card/ReviewCard.vue'

export default {
  name: 'ReviewsCarousel',
  components: {
    ReviewCard
  },
  data() {
    return {
      reviews: [],
      currentIndex: 0,
      loading: false,
      error: null
    }
  },
  computed: {
    currentReview() {
      return this.reviews.length > 0 ? this.reviews[this.currentIndex] : null
    }
  },
  async mounted() {
    await this.fetchReviews()
  },
  methods: {
    async fetchReviews() {
      this.loading = true
      this.error = null
      
      try {
        const response = await fetch('https://fasttrack-app-f97fd32bffc8.herokuapp.com/api/rates')
        
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`)
        }
        
        const data = await response.json()
        this.reviews = data.map(review => ({
          ...review,
          // Ensure we have the required fields
          description: review.description || '',
          rate: review.rate || 5,
          createdAt: review.createdAt || new Date().toISOString()
        }))
      } catch (error) {
        console.error('Error fetching reviews:', error)
        this.error = 'Failed to load reviews. Please try again later.'
      } finally {
        this.loading = false
      }
    },
    
    nextReview() {
      if (this.reviews.length > 0) {
        this.currentIndex = (this.currentIndex + 1) % this.reviews.length
      }
    },
    
    previousReview() {
      if (this.reviews.length > 0) {
        this.currentIndex = this.currentIndex === 0 
          ? this.reviews.length - 1 
          : this.currentIndex - 1
      }
    }
  }
}
</script>

<style scoped>
</style>