<template>
  <div class="blog-details">
    <!-- Loading State -->
    <div v-if="loading" class="loading-container">
      <div class="loading-spinner"></div>
      <p>Loading blog post...</p>
    </div>

    <!-- Error State -->
    <div v-else-if="error" class="error-container">
      <div class="error-message">
        <v-icon class="error-icon">mdi-alert-circle</v-icon>
        <h2>{{ $t("ERRORS.BLOG_FETCH_FAILED_DETAILS") }}</h2>
        <p>{{ error }}</p>
        <button @click="fetchBlog" class="retry-button">{{ $t("ERRORS.TRY_AGAIN") }}</button>
      </div>
    </div>

    <!-- Blog Content -->
    <div v-else-if="blog">
      <!-- Hero Section -->
      <div class="hero-section">
        <div class="hero-overlay">
          <div class="container mx-auto px-4">
            <div class="hero-content">
              <div class="breadcrumbs">
                <router-link to="/articles" class="breadcrumb-link">{{ $t("NAVIGATION.BLOG") }}</router-link>
                <span class="breadcrumb-separator">/</span>
                <span class="breadcrumb-current">{{ blog.title }}</span>
              </div>

              <h1 class="blog-title">{{ blog.title }}</h1>

              <div class="blog-meta">
                <div class="meta-item">
                  <v-icon class="meta-icon">mdi-calendar</v-icon>
                  <span>{{ formatDate(blog.time) }}</span>
                </div>
                <div class="meta-item">
                  <v-icon class="meta-icon">mdi-tag</v-icon>
                  <span v-for="tag in blog.tags" :key="tag" class="text-white">
                    {{ tag }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
        <img :src="this.generateR2Link(blog.photoUrl)" :alt="blog.title" class="hero-image" />
      </div>

      <!-- Content Section -->
      <div class="content-section">
        <div class="container mx-auto px-4">
          <div class="content-grid">
            <!-- Main Content -->
            <article class="main-content">
              <!-- Article Summary -->
              <div class="article-summary flex">
                <p class="summary-text mx-auto">{{ blog.title }}</p>
              </div>

              <!-- Article Content -->
              <div class="article-content" v-html="blog.description"></div>

              <!-- Tags -->
              <div class="tags-section">
                <h3 class="tags-title">Tags</h3>
                <div class="tags-list">
                  <span v-for="tag in blog.tags" :key="tag" class="tag">
                    {{ tag }}
                  </span>
                </div>
              </div>
            </article>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
  
<script>
import BlogService from '@/services/business/BlogService'

export default {
  name: 'BlogDetails',
  data() {
    return {
      blog: null,
      loading: false,
      error: null,
      blogService: new BlogService(this)
    }
  },

  created() {
    this.fetchBlog()
  },
  watch: {
    $route() {
      this.fetchBlog()
    }
  },
  methods: {
    fetchBlog() {
      const blogId = this.$route.params.id

      // Check if blogId is present
      if (!blogId) {
        this.error = 'Blog ID is required'
        this.loading = false
        return
      }

      // Since blogId is a UUID, treat it as a string (no parsing)
      const id = blogId

      // Define the callback for BlogService
      const callback = {
        beforeSend: () => {
          this.loading = true
          this.error = null
          console.log('Fetching blog with ID:', id)
        },
        onSuccess: (data) => {
          console.log('Blog data received:', data)
          if (data) {
            this.blog = data
            console.log('Generated R2 URL:', this.generateR2Link(data.photoUrl))
          } else {
            this.error = 'Blog post not found'
          }
        },
        onError: (error) => {
          console.error('Error fetching blog:', error)
          if (error.response?.status === 404) {
            this.error = 'Blog post not found'
          } else if (error.response?.status === 500) {
            this.error = 'Server error. Please try again later.'
          } else {
            this.error = error.message || 'Failed to load blog post'
          }
        },
        onComplete: () => {
          this.loading = false
        }
      }

      // Fetch the blog using BlogService with UUID
      this.blogService.getBlogByIdR2(id, callback)
    },

    formatDate(dateString) {
      if (!dateString) return ''
      const date = new Date(dateString)
      return date.toLocaleDateString('en-US', {
        year: 'numeric',
        month: 'long',
        day: 'numeric'
      })
    }
  }
}
</script>
  
<style scoped>
.blog-details {
  min-height: 100vh;
  background: #f8f9fa;
}

/* Loading State */
.loading-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 60vh;
  gap: 20px;
}

.loading-spinner {
  border: 4px solid #f3f3f3;
  border-top: 4px solid #d4af37;
  border-radius: 50%;
  width: 50px;
  height: 50px;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

/* Error State */
.error-container {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 60vh;
}

.error-message {
  text-align: center;
  padding: 40px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  max-width: 500px;
}

.error-icon {
  font-size: 48px;
  color: #e74c3c;
  margin-bottom: 20px;
}

.error-message h2 {
  color: #333;
  margin-bottom: 15px;
}

.error-message p {
  color: #666;
  margin-bottom: 25px;
}

.retry-button {
  background: #d4af37;
  color: white;
  border: none;
  padding: 12px 24px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  transition: background 0.3s ease;
}

.retry-button:hover {
  background: #b8941f;
}

/* Hero Section */
.hero-section {
  position: relative;
  height: 60vh;
  min-height: 500px;
  overflow: hidden;
}

.hero-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.hero-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.6);
  display: flex;
  align-items: center;
  z-index: 1;
}

.hero-content {
  color: white;
  max-width: 800px;
}

.breadcrumbs {
  margin-bottom: 20px;
  font-size: 14px;
}

.breadcrumb-link {
  color: rgba(255, 255, 255, 0.8);
  text-decoration: none;
}

.breadcrumb-link:hover {
  color: white;
}

.breadcrumb-separator {
  margin: 0 10px;
  color: rgba(255, 255, 255, 0.6);
}

.breadcrumb-current {
  color: white;
}

.blog-title {
  font-size: 3rem;
  font-weight: 700;
  margin-bottom: 30px;
  line-height: 1.2;
}

.blog-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 30px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.meta-icon {
  font-size: 18px;
}

/* Content Section */
.content-section {
  padding: 80px 0;
}

.content-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 60px;
  max-width: 1200px;
  margin: 0 auto;
}

.main-content {
  background: white;
  padding: 40px;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.article-summary {
  margin-bottom: 40px;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
  border-left: 4px solid var(--fs-lux-color);
}

.summary-text {
  font-size: 18px;
  line-height: 1.6;
  color: #555;
  margin: 0;
}

.article-content {
  margin-bottom: 40px;
}

.article-content h2 {
  font-size: 28px;
  margin: 40px 0 20px 0;
  color: #333;
}

.article-content p {
  font-size: 16px;
  line-height: 1.8;
  margin-bottom: 20px;
  color: #555;
}

/* Tags Section */
.tags-section {
  margin-bottom: 40px;
  padding: 30px 0;
  border-top: 1px solid #eee;
}

.tags-title {
  font-size: 20px;
  margin-bottom: 15px;
  color: #333;
}

.tags-list {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.tag {
  background: var(--fs-lux-color);
  color: white;
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 14px;
  font-weight: 500;
}

/* Responsive Design */
@media (max-width: 768px) {
  .blog-title {
    font-size: 2rem;
  }

  .blog-meta {
    flex-direction: column;
    gap: 15px;
  }

  .content-grid {
    grid-template-columns: 1fr;
    gap: 40px;
  }

  .main-content {
    padding: 20px;
  }
}
</style>