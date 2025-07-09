<template>
    <div class="w-full flex flex-col mt-10">
      <div class="mx-auto w-full flex flex-row">
        <h1 class="font-sans font-semibold text-3xl">
          Popular Places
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
        class="carousel-container w-full mx-auto my-10"
        @mousedown="startDrag"
        @mousemove="onDrag"
        @mouseup="endDrag"
        @mouseleave="endDrag"
      >
        <div
          class="carousel-track"
          :style="{
            transform: `translateX(${translateX}px)`
          }"
        >
          <popular-places 
            v-for="(card, index) in cards" 
            :key="card.id" 
            :card="card"
            class="blog-card" 
          />
        </div>
      </div>
    </div>
  </template>
  
  <script>
  import PopularPlaces from './PopularPlaces.vue'
  
  export default {
    components: { PopularPlaces },
    name: 'BlogCarousel',
    data() {
      return {
        currentIndex: 0,
        totalCards: 5,
        cardsToShow: 3, // Changed from 2 to match CSS (30% width = ~3 cards)
        cards: [
          { id: 1, title: 'Place 1' }, 
          { id: 2, title: 'Place 2' }, 
          { id: 3, title: 'Place 3' }, 
          { id: 4, title: 'Place 4' }, 
          { id: 5, title: 'Place 5' }
        ],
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
        return Math.max(0, this.totalCards - this.cardsToShow)
      },
      translateX() {
        const baseTranslate = -this.currentIndex * this.cardWidth
        return baseTranslate + this.dragOffset
      }
    },
    mounted() {
      this.$nextTick(() => {
        this.calculateCardWidth()
      })
      window.addEventListener('resize', this.calculateCardWidth)
    },
    beforeUnmount() {
      window.removeEventListener('resize', this.calculateCardWidth)
    },
    methods: {
      calculateCardWidth() {
        // Calculate actual card width including margins
        const card = this.$el.querySelector('.blog-card')
        if (card) {
          const cardRect = card.getBoundingClientRect()
          const cardStyle = window.getComputedStyle(card)
          const marginLeft = parseFloat(cardStyle.marginLeft)
          const marginRight = parseFloat(cardStyle.marginRight)
          this.cardWidth = cardRect.width + marginLeft + marginRight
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
        const maxDrag = this.cardWidth * 0.8
        this.dragOffset = Math.max(-maxDrag, Math.min(maxDrag, deltaX))
      },
      endDrag() {
        if (!this.isDragging) return
  
        this.isDragging = false
        const threshold = this.cardWidth * 0.2
  
        if (this.dragOffset > threshold && this.currentIndex > 0) {
          this.previous()
        } else if (this.dragOffset < -threshold && this.currentIndex < this.maxIndex) {
          this.next()
        } else {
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
    width: calc(33% - 20px);
    min-width: calc(33% - 20px);
    max-width: calc(33% - 20px);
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
  
  .carousel-container {
    scroll-behavior: smooth;
  }
  </style>