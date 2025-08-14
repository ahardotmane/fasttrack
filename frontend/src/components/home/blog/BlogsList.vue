<template>
  <div class="w-full flex flex-col mt-10 mb-10">
    <div class="mx-auto max-md:w-[80%] md:w-[40%] flex flex-row">
      <h1 class="font-sans font-semibold md:text-3xl max-md:text-xl my-auto">
        {{ $t("ARTICLES.LATEST") }}
      </h1>
      <button
        @click="previous"
        :disabled="currentIndex === 0"
        :class="[
          'nav-button my-auto cursor-pointer ml-auto text-2xl rounded-full p-2 px-4 border border-gray-400',
          { 'opacity-50 cursor-not-allowed bg-gray-100': currentIndex === 0 }
        ]"
      >
        &lt;
      </button>
      <button
        @click="next"
        :disabled="currentIndex >= maxIndex"
        :class="[
          'nav-button my-auto cursor-pointer ml-4 text-2xl rounded-full p-2 px-4 border border-gray-400',
          { 'opacity-50 cursor-not-allowed bg-gray-100': currentIndex >= maxIndex }
        ]"
      >
        >
      </button>
    </div>
    <div
      class="carousel-container w-[80%] mx-auto my-10"
      @mousedown="startDrag"
      @mousemove="onDrag"
      @mouseup="endDrag"
      @mouseleave="endDrag"
      @touchstart="startDrag"
      @touchmove="onDrag"
      @touchend="endDrag"
    >
      <div
        class="carousel-track"
        :style="{
          transform: `translateX(${translateX}px)`
        }"
      >
        <blog-list-card
          v-for="(blog, index) in blogs" 
          :key="blog.id" 
          :blog="blog"
          class="blog-card" 
        />
      </div>
    </div>
    <button
      class="flex w-fit mx-auto items-center gap-2 rounded-md border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-800 hover:bg-gray-600 transition"
    >
      <svg
        data-v-9282985b=""
        data-v-1cfec909=""
        width="20"
        height="20"
        viewBox="0 0 16 14"
        fill="none"
        xmlns="http://www.w3.org/2000/svg"
        class="ButtonPrimary__icon"
      >
        <path
          data-v-9282985b=""
          fill-rule="evenodd"
          clip-rule="evenodd"
          d="M0 2C0 0.89543 0.895431 0 2 0H10C11.1046 0 12 0.895431 12 2V12C12 13.1046 12.8954 14 14 14H2C0.895431 14 0 13.1046 0 12V2ZM3 3H9V7H3V3ZM9 9H3V11H9V9Z"
          fill="currentColor"
        ></path>
        <path
          data-v-9282985b=""
          d="M13 4H14C15.1046 4 16 4.89543 16 6V11.5C16 12.3284 15.3284 13 14.5 13C13.6716 13 13 12.3284 13 11.5V4Z"
          fill="currentColor"
        ></path>
      </svg>
      <router-link to="/articles">
        <span class="text-lg">{{ $t("ARTICLES.SHOW_MORE") }}</span>
      </router-link>
    </button>
  </div>
</template>

<script>
import BlogService from "@/services/business/BlogService";

export default {
  name: 'BlogCarousel',
  data() {
    return {
      blogs: [],
      blogService:new BlogService(this),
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
      return this.blogs.length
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
    fetchBlogs() {
      this.blogService.getBlogs({
        beforeSend: () => {
          
        },
        onSuccess: (data) => {
          this.blogs = data.slice(0,6);
        },
        onError: (error) => {
          
        },
        onComplete: () => {
          
        }
      });
    },
    checkMobile() {
      this.isMobile = window.innerWidth <= 768
      // Keep cardsToShow as 2 for desktop, 1 for mobile
      this.cardsToShow = this.isMobile ? 2 : 2
    },
    handleResize() {
      this.checkMobile()
      this.calculateCardWidth()
    },
    calculateCardWidth() {
      // Calculate card width based on container
      const container = this.$el.querySelector('.carousel-container')
      if (container) {
        this.cardWidth = this.isMobile ? container.offsetWidth : container.offsetWidth / 2
      }
    },
    previous() {
      if (this.currentIndex > 0) {
        this.currentIndex--
        this.dragOffset = 0
      }
    },
    next() {
      if (this.currentIndex < this.maxIndex) {
        this.currentIndex++
        this.dragOffset = 0
      }
    },
    getEventX(e) {
      // Handle both mouse and touch events
      if (e.type.includes('touch')) {
        return e.touches[0]?.clientX || e.changedTouches[0]?.clientX || 0
      }
      return e.clientX
    },
    startDrag(e) {
      this.isDragging = true
      this.startX = this.getEventX(e)
      this.currentX = this.startX
      e.preventDefault()
    },
    onDrag(e) {
      if (!this.isDragging) return

      e.preventDefault()
      this.currentX = this.getEventX(e)
      const deltaX = this.currentX - this.startX

      // Different drag limits for mobile vs desktop
      const maxDrag = this.isMobile ? this.cardWidth * 1.2 : this.cardWidth * 0.8
      this.dragOffset = Math.max(-maxDrag, Math.min(maxDrag, deltaX))
    },
    endDrag() {
      if (!this.isDragging) return

      this.isDragging = false
      
      // Different thresholds for mobile vs desktop
      const threshold = this.isMobile ? this.cardWidth * 0.25 : this.cardWidth * 0.3

      if (this.dragOffset > threshold && this.currentIndex > 0) {
        // Dragged right significantly, go to previous
        this.previous()
      } else if (this.dragOffset < -threshold && this.currentIndex < this.maxIndex) {
        // Dragged left significantly, go to next
        this.next()
      } else {
        // Snap back to current position
        this.dragOffset = 0
      }
    }
  }
}
</script>

<style scoped>
.carousel-container {
  overflow: hidden;
  user-select: none;
}
.carousel-track {
  display: flex;
  transition: transform 0.3s ease-out;
  will-change: transform;
}
.carousel-track:active {
  transition: none;
}
.blog-card {
  width: calc(50vw - 20px);
  min-width: calc(50vw - 20px);
  max-width: calc(50vw - 20px);
  margin: 0 10px;
  flex-shrink: 0;
}

@media (max-width: 768px) {
  .blog-card {
    width: calc(35vw - 20px);
    min-width: calc(35vw - 20px);
    max-width: calc(35vw - 20px);
  }
}

.nav-button {
  transition: all 0.3s ease;
}
.nav-button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
  background-color: #f3f4f6;
}
.nav-button:not(:disabled):hover {
  background-color: #e5e7eb;
  transform: scale(1.05);
}

/* Smooth scrolling for wheel events */
.carousel-container {
  scroll-behavior: smooth;
}
</style>