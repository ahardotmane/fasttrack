<template>
  <div class="w-full flex flex-col mt-10">
    <div class="mx-auto md:w-[40%] max-md:w-[80%] flex">
      <h1 class="font-sans font-semibold text-3xl mx-auto">{{ $t('REVIEWS.OPINION_CLIENT') }}</h1>
    </div>
    
    <!-- Show carousel when there are reviews -->
    <div v-if="reviews.length > 0" class="w-fit flex flex-row gap-x-10 mx-auto my-10">
      <p
        @click="previousReview"
        class="my-auto cursor-pointer md:ml-auto max-md:ml-[1rem] text-5xl text-[var(--fs-lux-color)] hover:opacity-75"
      >
        &lt;
      </p>
      <review-card 
        v-if="currentReview"
        :review="currentReview"
      />
      <p
        @click="nextReview"
        class="my-auto cursor-pointer md:ml-4 max-md:mr-4 text-5xl text-[var(--fs-lux-color)] hover:opacity-75"
      >
        &gt;
      </p>
    </div>
    
    <!-- Show empty state when no reviews and not loading -->
    <div v-else-if="!loading && reviews.length === 0" class="flex flex-col items-center my-10">
      <p class="text-3xl text-gray-950 font-medium mb-2">{{ $t("REVIEWS.NONE_YET") }}</p>
      <p class="text-lg text-gray-500">{{ $t("REVIEWS.BE_FIRST") }}</p>
    </div>
    
    <div v-if="loading" class="text-center text-gray-500">
      {{ $t("GLOBAL.LOADING") }}
    </div>
    <div v-if="error" class="text-center text-red-500">
      {{ error }}
    </div>
  </div>
</template>

<script>
import ReviewCard from './review-card/ReviewCard.vue';
import ReviewService from '@/services/business/ReviewService'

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
      error: null,
      reviewsService:new ReviewService(this)
    }
  },
  computed: {
    currentReview() {
      return this.reviews.length > 0 ? this.reviews[this.currentIndex] : null
    }
  },
  created() {
    this.fetchReviews()
  },
  methods: {
    fetchReviews() {
      this.reviewsService.getReviewsUnblocking({
        beforeSend:()=>{
          this.loading = true;
          this.error = null;
        },
        onComplete:()=>{
          this.loading = false;
        },
        onSuccess:(data)=>{
          this.reviews = data.map(review => ({
            ...review,
            // Ensure we have the required fields
            description: review.description || '',
            rate: review.rate || 5,
            createdAt: review.createdAt || new Date().toISOString()
          }))
        },
        onError:(err)=>{
          this.error = this.$t('ERRORS.FETCH_REVIEWS')
        }
      })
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