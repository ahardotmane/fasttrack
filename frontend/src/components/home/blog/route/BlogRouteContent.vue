<template>
    <div class="2xl:w-[92%] xl:w-[70%] mx-auto px-4">
      <h1 class="text-3xl 2xl:text-5xl font-bold text-center my-10">Blog Articles</h1>
      <p class="text-center 2xl:text-2xl text-gray-600 mb-10">
        Explore our latest articles and insights from trusted partners.
      </p>
      
      <!-- Desktop/Tablet: Grid layout -->
      <div class="max-md:hidden md:grid grid-cols-1 lg:grid-cols-2 2xl:grid-cols-3 3xl:grid-cols-4 gap-6 justify-items-center">
        <blog-list-card
          v-for="(card, index) in 6"
          :key="index"
          class="w-full max-w-[26rem] h-[22rem]"
        />
      </div>
      
      <!-- Mobile: Single column layout -->
      <div class="md:hidden space-y-4">
        <blog-list-card
          v-for="(card, index) in 6"
          :key="index"
          class="w-full h-[22rem]"
        />
      </div>
    </div>
  </template>
  
  <script setup>
  import BlogListCard from '../cards/BlogListCard.vue'
  </script>
  
  <style scoped>
  </style>