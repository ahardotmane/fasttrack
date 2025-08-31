<template>
  <div class="border-b border-gray-200">
    <button
      @click="toggleExpand"
      class="w-full px-4 py-4 text-left flex justify-between items-center hover:bg-gray-50 focus:outline-none focus:bg-gray-50 transition-colors duration-200"
    >
      <span class="text-sm font-medium text-gray-900 pr-4">{{ title }}</span>
      <span class="flex-shrink-0">
        <!-- Plus Icon -->
        <svg
          v-if="!isExpanded"
          class="h-5 w-5 text-gray-400 transition-transform duration-300"
          :class="{ 'rotate-0': !isExpanded }"
          fill="none"
          viewBox="0 0 24 24"
          stroke="currentColor"
        >
          <path
            stroke-linecap="round"
            stroke-linejoin="round"
            stroke-width="2"
            d="M12 4v16m8-8H4"
          />
        </svg>
        <!-- Minus Icon -->
        <svg
          v-else
          class="h-5 w-5 text-gray-400 transition-transform duration-300"
          :class="{ 'rotate-180': isExpanded }"
          fill="none"
          viewBox="0 0 24 24"
          stroke="currentColor"
        >
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 12H4" />
        </svg>
      </span>
    </button>

    <!-- Description Content with Animation -->
    <transition name="faq-expand" @enter="onEnter" @leave="onLeave">
      <div v-show="isExpanded" class="px-4 pb-4 overflow-hidden" ref="content">
        <div class="text-sm text-gray-600 leading-relaxed whitespace-pre-line">{{description}}</div>
      </div>
    </transition>
  </div>
</template>

<script>
export default {
  name: 'FAQItem',
  props: {
    title: {
      type: String,
      required: true
    },
    description: {
      type: String,
      required: true
    },
    initiallyExpanded: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      isExpanded: this.initiallyExpanded
    }
  },
  methods: {
    toggleExpand() {
      this.isExpanded = !this.isExpanded
    },
    onEnter(el) {
      // Set initial height to 0
      el.style.height = '0'
      // Force reflow
      el.offsetHeight
      // Set height to content height
      el.style.height = `${el.scrollHeight}px`
    },
    onLeave(el) {
      // Set height to current height
      el.style.height = `${el.scrollHeight}px`
      // Force reflow
      el.offsetHeight
      // Set height to 0
      el.style.height = '0'
    }
  }
}
</script>

<style scoped>
/* Animation styles for smooth expansion */
.faq-expand-enter-active,
.faq-expand-leave-active {
  transition: height 0.3s ease-in-out, opacity 0.3s ease-in-out;
}

.faq-expand-enter-from,
.faq-expand-leave-to {
  opacity: 0;
  height: 0 !important;
}

.faq-expand-enter-to,
.faq-expand-leave-from {
  opacity: 1;
}

/* Ensure content div has smooth transition */
div[ref='content'] {
  transition: height 0.3s ease-in-out;
}
</style>