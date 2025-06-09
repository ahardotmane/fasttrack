<template>
    <div class="w-full flex flex-col mt-10">
      <div class="mx-auto w-[40%] flex flex-row">
        <h1 class="font-sans font-semibold text-3xl">Articles from trusted partners</h1>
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
        @wheel="onWheel"
      >
        <div
          class="carousel-track"
          :style="{
            transform: `translateX(${translateX}px)`
          }"
        >
          <blog-list-card v-for="(card, index) in cards" :key="index" class="blog-card" />
        </div>
      </div>
      <button
        class="flex w-fit mx-auto items-center gap-2 rounded-md border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-800 hover:bg-gray-600 transition"
      >
        <!-- Sparkle Icon (Heroicons Sparkles - Tailwind-compatible) -->
        <svg
          xmlns="http://www.w3.org/2000/svg"
          class="h-6 w-6"
          fill="currentColor"
          viewBox="0 0 20 20"
        >
          <path
            d="M11.3 1.046a.75.75 0 011.4 0l.755 2.308a2.25 2.25 0 001.348 1.348l2.308.755a.75.75 0 010 1.4l-2.308.755a2.25 2.25 0 00-1.348 1.348l-.755 2.308a.75.75 0 01-1.4 0l-.755-2.308a2.25 2.25 0 00-1.348-1.348l-2.308-.755a.75.75 0 010-1.4l2.308-.755a2.25 2.25 0 001.348-1.348l.755-2.308zM4.824 10.176a.5.5 0 01.936 0l.504 1.54a1.5 1.5 0 00.897.897l1.54.504a.5.5 0 010 .936l-1.54.504a1.5 1.5 0 00-.897.897l-.504 1.54a.5.5 0 01-.936 0l-.504-1.54a1.5 1.5 0 00-.897-.897l-1.54-.504a.5.5 0 010-.936l1.54-.504a1.5 1.5 0 00.897-.897l.504-1.54z"
          />
        </svg>
        <span class="text-lg">Show more locations</span>
      </button>
    </div>
  </template>
  
  <script>
  export default {
    name: 'BlogCarousel',
    data() {
      return {
        currentIndex: 0,
        totalCards: 5,
        cardsToShow: 2,
        cards: [{ id: 1 }, { id: 2 }, { id: 3 }, { id: 4 }, { id: 5 }],
        // Drag functionality
        isDragging: false,
        startX: 0,
        currentX: 0,
        dragOffset: 0,
        cardWidth: 0
      }
    },
    computed: {
      maxIndex() {
        return this.totalCards - this.cardsToShow
      },
      translateX() {
        const baseTranslate = -this.currentIndex * this.cardWidth
        return baseTranslate + this.dragOffset
      }
    },
    mounted() {
      this.calculateCardWidth()
      window.addEventListener('resize', this.calculateCardWidth)
    },
    beforeUnmount() {
      window.removeEventListener('resize', this.calculateCardWidth)
    },
    methods: {
      calculateCardWidth() {
        // Calculate card width based on container (50% for 2 cards)
        const container = this.$el.querySelector('.carousel-container')
        if (container) {
          this.cardWidth = container.offsetWidth / 2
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
      startDrag(e) {
        this.isDragging = true
        this.startX = e.clientX
        this.currentX = e.clientX
        e.preventDefault()
      },
      onDrag(e) {
        if (!this.isDragging) return
  
        e.preventDefault()
        this.currentX = e.clientX
        const deltaX = this.currentX - this.startX
  
        // Limit drag range
        const maxDrag = this.cardWidth * 0.8 // Allow drag up to 80% of card width
        this.dragOffset = Math.max(-maxDrag, Math.min(maxDrag, deltaX))
      },
      endDrag() {
        if (!this.isDragging) return
  
        this.isDragging = false
        const threshold = this.cardWidth * 0.3 // 30% threshold to trigger slide
  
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
      },
      onWheel(e) {
        e.preventDefault()
  
        // Throttle wheel events
        if (this.wheelTimeout) return
  
        this.wheelTimeout = setTimeout(() => {
          this.wheelTimeout = null
        }, 100)
  
        if (e.deltaY > 0) {
          // Scroll down/right - go to next
          this.next()
        } else {
          // Scroll up/left - go to previous
          this.previous()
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