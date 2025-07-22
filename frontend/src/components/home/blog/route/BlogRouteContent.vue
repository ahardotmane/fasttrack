<template>
  <div class="2xl:w-[92%] xl:w-[70%] mx-auto px-4">
    <h1 class="text-3xl 2xl:text-5xl font-bold text-center my-10">Blog Articles</h1>
    <p class="text-center 2xl:text-2xl text-gray-600 mb-10">
      Explore our latest articles and insights from trusted partners.
    </p>
    
    <!-- Loading state -->
    <div v-if="loading" class="flex justify-center items-center min-h-[200px]">
      <div class="text-xl text-gray-600">Loading articles...</div>
    </div>
    
    <!-- Error state -->
    <div v-else-if="error" class="flex justify-center items-center min-h-[200px]">
      <div class="text-xl text-red-600">{{ error }}</div>
    </div>
    
    <!-- Articles -->
    <template v-else>
      <!-- Desktop/Tablet: Grid layout -->
      <div class="max-md:hidden md:grid grid-cols-1 lg:grid-cols-2 2xl:grid-cols-3 3xl:grid-cols-4 gap-6 justify-items-center">
        <blog-list-card
          v-for="blog in blogs"
          :key="blog.id"
          :blog="blog"
          class="w-full max-w-[26rem] h-[22rem] " 
        />
      </div>
      
      <!-- Mobile: Single column layout -->
      <div class="md:hidden mx-auto flex flex-col space-y-4 ">
        <blog-list-card
          v-for="blog in blogs"
          :key="blog.id"
          :blog="blog"
          class="h-[22rem] w-full"
        />
      </div>
    </template>
  </div>
</template>

<script>
import BlogListCard from '../cards/BlogListCard.vue';
import BlogService from '@/services/business/BlogService'

export default {
  components: {
    BlogListCard
  },
  data() {
    return {
      blogs: [],
      loading: true,
      error: null,
      blogService:new BlogService(this)
    };
  },
  methods: {
    fetchBlogs() {
      this.blogService.getBlogs({
        beforeSend: () => {
          this.error = null;
          this.loading = true;
        },
        onSuccess: (data) => {
          this.blogs = data;
        },
        onError: (error) => {
          this.error = this.$t('ERRORS.BLOG_FETCH_FAILED');
        },
        onComplete: () => {
          this.loading = false;
        }
      });
    }
  },
  created() {
    this.fetchBlogs();
  }
};
</script>


<style scoped>
</style>