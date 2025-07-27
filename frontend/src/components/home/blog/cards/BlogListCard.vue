<template>
  <div 
    class="relative h-[22rem] w-[26rem] max-md:max-w-[18rem] max-md:h-[18rem] rounded-2xl p-3 flex flex-col cursor-pointer hover:shadow-lg transition-shadow duration-300"
    @click="navigateToBlog"
  >
    <div class="relative w-full h-[80%] max-md:max-w-[18rem] overflow-hidden rounded-3xl">
      <img 
        :src="this.generateR2Link(blog.photoUrl)" 
        :alt="blog.title"
        class="absolute h-full w-full object-cover hover:scale-110 transition-all duration-500 max-md:max-w-[18rem]"
        @error="handleImageError"
      />
    </div>
    <div class="flex-1 flex flex-col justify-between mt-2 max-md:max-w-[18rem]">
      <h3 class="text-2xl hover:text-[#1A1F71] hover:underline w-fit line-clamp-2 max-md:max-w-[18rem]">
        {{ blog.title }}
      </h3>
      <div class="flex items-center justify-between max-md:max-w-[18rem]">
        <h3 class="text-sm cursor-pointer w-fit text-gray-400 hover:text-[#1A1F71] font-sans font-semibold underline max-md:max-w-[18rem]">
          {{ $t("ARTICLES.READ_MORE") }}
        </h3>
        <span class="text-xs text-gray-500 max-md:max-w-[18rem]">
          {{ formatDate(blog.time) }}
        </span>
      </div>
    </div>
    
    <!-- Tags -->
    <div v-if="blog.tags && blog.tags.length > 0" class="flex flex-wrap gap-1 mt-2 max-md:max-w-[18rem]">
      <span 
        v-for="tag in blog.tags.slice(0, 3)" 
        :key="tag"
        class="px-2 py-1 bg-gray-100 text-gray-600 text-xs rounded-full max-md:max-w-[18rem]"
      >
        {{ tag }}
      </span>
    </div>
  </div>
</template>

<script setup>
import { defineProps } from 'vue'
import { useRouter } from 'vue-router'

const props = defineProps({
  blog: {
    type: Object,
    required: true
  }
})

const router = useRouter()

const navigateToBlog = () => {
  router.push(`/articles/${props.blog.id}`)
}

const handleImageError = (event) => {
  // Fallback to default image if the blog image fails to load
  event.target.src = '/dubai.jpeg'
}

const formatDate = (dateString) => {
  if (!dateString) return ''
  
  const date = new Date(dateString)
  return date.toLocaleDateString('en-US', {
    year: 'numeric',
    month: 'short',
    day: 'numeric'
  })
}
</script>

<style scoped>
.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>