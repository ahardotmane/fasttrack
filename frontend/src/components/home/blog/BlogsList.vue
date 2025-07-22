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
      <span class="text-lg">{{ $t("ARTICLES.SHOW_MORE") }}</span>
    </button>
  </div>
</template>

<script>
export default {
  name: 'BlogCarousel',
  data() {
    return {
      currentIndex: 0,
      cardsToShow: 2,
      blogs: [
        {
          id: "blog-1",
          title: "Ultimate Travel Guide to Dubai: Hidden Gems and Must-Visit Attractions",
          description: "Discover the most amazing places in Dubai, from luxurious hotels to traditional souks and modern architectural marvels.",
          time: "2025-07-15T10:30:00.000Z",
          photoUrl: "/public/dubai.jpeg",
          tags: ["Travel", "Dubai", "Guide", "Tourism"],
          meta: {
            title: "Dubai Travel Guide - Hidden Gems",
            description: "Complete guide to Dubai's best attractions and hidden gems"
          }
        },
        {
          id: "blog-2",
          title: "Essential Airport Tips: Navigate Any Terminal Like a Pro",
          description: "Master the art of air travel with these insider tips for making your airport experience smooth and stress-free.",
          time: "2025-07-12T14:20:00.000Z",
          photoUrl: "/public/airport-tips.jpg",
          tags: ["Travel", "Airport", "Tips", "Flying"],
          meta: {
            title: "Airport Navigation Tips",
            description: "Professional tips for smooth airport experiences"
          }
        },
        {
          id: "blog-3",
          title: "Best Business Class Lounges Around the World",
          description: "Experience luxury at 30,000 feet with our comprehensive review of the world's most exclusive airline lounges.",
          time: "2025-07-10T09:15:00.000Z",
          photoUrl: "/public/business-lounge.jpg",
          tags: ["Business Class", "Lounges", "Luxury", "Airlines"],
          meta: {
            title: "World's Best Business Lounges",
            description: "Luxury airline lounge reviews and recommendations"
          }
        },
        {
          id: "blog-4",
          title: "Digital Nomad's Guide to Remote Work Destinations",
          description: "Find the perfect destination for remote work with reliable wifi, great coffee, and inspiring environments.",
          time: "2025-07-08T16:45:00.000Z",
          photoUrl: "/public/remote-work.jpg",
          tags: ["Remote Work", "Digital Nomad", "Travel", "Productivity"],
          meta: {
            title: "Best Remote Work Destinations",
            description: "Top destinations for digital nomads and remote workers"
          }
        },
        {
          id: "blog-5",
          title: "Sustainable Travel: How to Reduce Your Carbon Footprint",
          description: "Learn how to travel responsibly and minimize your environmental impact while still exploring the world.",
          time: "2025-07-05T11:30:00.000Z",
          photoUrl: "/public/sustainable-travel.jpg",
          tags: ["Sustainable", "Eco-Friendly", "Travel", "Environment"],
          meta: {
            title: "Sustainable Travel Guide",
            description: "Tips for eco-friendly and responsible travel"
          }
        },
        {
          id: "blog-6",
          title: "Food Tourism: Culinary Adventures Around the Globe",
          description: "Embark on a delicious journey exploring local cuisines, street food, and fine dining experiences worldwide.",
          time: "2025-07-02T13:20:00.000Z",
          photoUrl: "/public/food-tourism.jpg",
          tags: ["Food", "Cuisine", "Travel", "Culture"],
          meta: {
            title: "Global Food Tourism Guide",
            description: "Culinary travel experiences and food destinations"
          }
        }
      ],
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
  mounted() {
    this.checkMobile()
    this.calculateCardWidth()
    window.addEventListener('resize', this.handleResize)
  },
  beforeUnmount() {
    window.removeEventListener('resize', this.handleResize)
  },
  methods: {
    checkMobile() {
      this.isMobile = window.innerWidth <= 768
      // Keep cardsToShow as 2 for desktop, 1 for mobile
      this.cardsToShow = this.isMobile ? 1 : 2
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
  width: calc(50% - 20px);
  min-width: calc(50% - 20px);
  max-width: calc(50% - 20px);
  margin: 0 10px;
  flex-shrink: 0;
}

@media (max-width: 768px) {
  .blog-card {
    width: calc(100% - 20px);
    min-width: calc(100% - 20px);
    max-width: calc(100% - 20px);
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