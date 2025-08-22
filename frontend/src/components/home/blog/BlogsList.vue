<template>
  <div class="flex flex-col items-center justify-center min-h-screen bg-white p-4">
    <div class="mb-8 text-center">
      <h1 class="text-4xl font-bold text-slate-800 mb-2">{{ $t("ARTICLES.LATEST") }}</h1>
      <p class="text-slate-600">Explore our featured travel stories and guides</p>
    </div>

    <div class="relative w-full max-w-6xl h-96 md:h-[500px] flex items-center justify-center">
      <!-- Navigation buttons -->
      <button
        @click="prevSlide"
        class="absolute left-4 z-40 p-3 rounded-full bg-white/90 backdrop-blur-sm shadow-lg hover:bg-white transition-all duration-200 hover:scale-110"
      >
        <svg class="w-6 h-6 text-slate-700" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="m15 18-6-6 6-6"/>
        </svg>
      </button>

      <button
        @click="nextSlide"
        class="absolute right-4 z-40 p-3 rounded-full bg-white/90 backdrop-blur-sm shadow-lg hover:bg-white transition-all duration-200 hover:scale-110"
      >
        <svg class="w-6 h-6 text-slate-700" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="m9 18 6-6-6-6"/>
        </svg>
      </button>

      <!-- Cards container -->
      <div class="relative w-80 md:w-96 h-80 md:h-96 flex items-center justify-center">
        <div
          v-for="(blog, index) in blogsToShow"
          :key="blog.id"
          :class="['absolute w-72 md:w-80 transition-all duration-500 ease-in-out cursor-pointer', getCardPosition(index)]"
          @click="goToSlide(index)"
        >
          <!-- Card -->
          <div class="bg-white rounded-2xl shadow-xl overflow-hidden h-[22rem] md:h-[26rem]">
            <!-- Image -->
            <div class="relative h-32 md:h-40 overflow-hidden">
              <img
                :src="blog.photoUrl"
                :alt="blog.title"
                class="w-full h-full object-cover"
              />
              <div class="absolute top-3 right-3">
                <span class="bg-white/90 backdrop-blur-sm px-2 py-1 rounded-full text-xs font-medium text-gray-700">
                  {{ blog.tags[0] }}
                </span>
              </div>
            </div>

            <!-- Content -->
            <div class="p-4 md:p-6 h-48 max-md:h-[14rem] md:h-[15rem] flex flex-col">
              <!-- Date -->
              <div class="flex items-center text-sm text-gray-500 mb-3">
                <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <rect x="3" y="4" width="18" height="18" rx="2" ry="2"/>
                  <line x1="16" y1="2" x2="16" y2="6"/>
                  <line x1="8" y1="2" x2="8" y2="6"/>
                  <line x1="3" y1="10" x2="21" y2="10"/>
                </svg>
                {{ formatDate(blog.time) }}
              </div>

              <!-- Title -->
              <h3 class="font-bold text-lg md:text-xl text-gray-900 mb-3 line-clamp-2 leading-tight">
                {{ blog.title }}
              </h3>

              <!-- Description -->
              <p class="text-gray-600 text-sm md:text-base mb-4 line-clamp-1 flex-grow">
                {{ blog.description }}
              </p>

              <!-- Tags -->
              <div class="flex flex-wrap gap-1 mb-3">
                <span
                  v-for="(tag, tagIndex) in blog.tags.slice(0, 2)"
                  :key="tagIndex"
                  class="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium bg-blue-100 text-blue-800"
                >
                  <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5l4 4v12a2 2 0 01-2 2H7a2 2 0 01-2-2V5a2 2 0 012-2z"/>
                  </svg>
                  {{ tag }}
                </span>
                <span
                  v-if="blog.tags.length > 2"
                  class="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium bg-gray-100 text-gray-600"
                >
                  +{{ blog.tags.length - 2 }}
                </span>
              </div>

              <!-- Read more -->
              <button class="inline-flex items-center text-blue-600 hover:text-blue-800 font-medium text-sm transition-colors mt-auto">
                Read More
                <svg class="w-4 h-4 ml-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="m9 18 6-6-6-6"/>
                </svg>
              </button>
            </div>
          </div>

          <!-- Overlay for non-active cards -->
          <div v-if="index !== currentIndex" class="absolute inset-0 bg-black/20 rounded-2xl" />
        </div>
      </div>
    </div>

    <!-- Navigation dots -->
    <div class="flex space-x-3 mt-8">
      <button
        v-for="(blog, index) in blogsToShow"
        :key="`dot-${index}`"
        @click="goToSlide(index)"
        :class="[
          'w-3 h-3 rounded-full transition-all duration-300',
          index === currentIndex
            ? 'bg-slate-600 scale-125'
            : 'bg-slate-300 hover:bg-slate-400'
        ]"
      />
    </div>

    <!-- Show More Button -->
    <button class="flex w-fit items-center gap-2 rounded-md border border-gray-300 bg-white px-6 py-3 text-sm font-medium text-gray-800 hover:bg-gray-50 hover:border-gray-400 transition-all duration-200 mt-6 shadow-sm hover:shadow-md">
      <svg
        width="20"
        height="20"
        viewBox="0 0 16 14"
        fill="none"
        xmlns="http://www.w3.org/2000/svg"
        class="w-5 h-5"
      >
        <path
          fill-rule="evenodd"
          clip-rule="evenodd"
          d="M0 2C0 0.89543 0.895431 0 2 0H10C11.1046 0 12 0.895431 12 2V12C12 13.1046 12.8954 14 14 14H2C0.895431 14 0 13.1046 0 12V2ZM3 3H9V7H3V3ZM9 9H3V11H9V9Z"
          fill="currentColor"
        />
        <path
          d="M13 4H14C15.1046 4 16 4.89543 16 6V11.5C16 12.3284 15.3284 13 14.5 13C13.6716 13 13 12.3284 13 11.5V4Z"
          fill="currentColor"
        />
      </svg>
      <router-link to="/articles">
        <span class="text-lg">{{ $t("ARTICLES.SHOW_MORE") }}</span>
      </router-link>
    </button>

    <!-- Card counter -->
    <div class="mt-4 text-slate-600 text-sm">
      {{ currentIndex + 1 }} of {{ blogsToShow.length }}
    </div>
  </div>
</template>

<script>
import Blogs from '@/mixins/common/Blogs';

export default {
  mixins:[Blogs],
  name: 'BlogCarousel',
  data() {
    return {
      currentIndex: 0,
      cardsToShow: 2,
      // Drag functionality
      isDragging: false,
      startX: 0,
      currentX: 0,
      dragOffset: 0,
      cardWidth: 0,
      isMobile: false
    }
  },
  computed: {
    totalCards() {
      return this.blogsToShow.length
    },
    blogsToShow(){
      return this.blogs?.slice(0,6)??[];
    },
    maxIndex() {
      return this.totalCards - this.cardsToShow
    },
    translateX() {
      const baseTranslate = -this.currentIndex * this.cardWidth
      return baseTranslate + this.dragOffset
    }
  },
  created() {
    this.fetchBlogs();
  },
  mounted() {
    this.handleResize();
    window.addEventListener('resize', this.handleResize)
  },
  beforeUnmount() {
    window.removeEventListener('resize', this.handleResize)
  },
  methods: {
    nextSlide() {
      this.currentIndex = (this.currentIndex + 1) % this.blogsToShow.length
    },
    prevSlide() {
      this.currentIndex = (this.currentIndex - 1 + this.blogsToShow.length) % this.blogsToShow.length
    },
    goToSlide(index) {
      this.currentIndex = index
    },
    formatDate(dateString) {
      const date = new Date(dateString)
      return date.toLocaleDateString('en-US', {
        month: 'short',
        day: 'numeric'
      })
    },
    getCardPosition(index) {
      const diff = index - this.currentIndex
      
      if (diff === 0) {
        // Active card - center, full size
        return 'translate-x-0 scale-100 z-30 opacity-100'
      } else if (diff === -1 || (diff === this.blogsToShow.length - 1 && this.currentIndex === 0)) {
        // Left card
        return '-translate-x-20 scale-75 z-20 opacity-70'
      } else if (diff === 1 || (diff === -(this.blogsToShow.length - 1) && this.currentIndex === this.blogsToShow.length - 1)) {
        // Right card
        return 'translate-x-20 scale-75 z-20 opacity-70'
      } else if (diff === -2 || (diff === this.blogsToShow.length - 2 && this.currentIndex <= 1)) {
        // Far left card
        return '-translate-x-40 scale-50 z-10 opacity-40'
      } else if (diff === 2 || (diff === -(this.blogsToShow.length - 2) && this.currentIndex >= this.blogsToShow.length - 2)) {
        // Far right card
        return 'translate-x-40 scale-50 z-10 opacity-40'
      } else {
        // Hidden cards
        return 'translate-x-0 scale-50 z-0 opacity-0'
      }
    }
  }
}
</script>

<style scoped>
.line-clamp-1 {
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.line-clamp-3 {
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>