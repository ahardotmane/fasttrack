<template>
    <div class="blog-details">
      <!-- Hero Section -->
      <div class="hero-section">
        <div class="hero-overlay">
          <div class="container mx-auto px-4">
            <div class="hero-content">
              <div class="breadcrumbs">
                <router-link to="/blog" class="breadcrumb-link">Blog</router-link>
                <span class="breadcrumb-separator">/</span>
                <span class="breadcrumb-current">{{ blog.title }}</span>
              </div>
              
              <h1 class="blog-title">{{ blog.title }}</h1>
              
              <div class="blog-meta">
                <div class="meta-item">
                  <v-icon class="meta-icon">mdi-calendar</v-icon>
                  <span>{{ formatDate(blog.publishedAt) }}</span>
                </div>
                <div class="meta-item">
                  <v-icon class="meta-icon">mdi-clock-outline</v-icon>
                  <span>{{ blog.readTime }} min read</span>
                </div>
                <div class="meta-item">
                  <v-icon class="meta-icon">mdi-tag</v-icon>
                  <span>{{ blog.category }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
        <img :src="blog.mainImage" :alt="blog.title" class="hero-image">
      </div>
  
      <!-- Content Section -->
      <div class="content-section">
        <div class="container mx-auto px-4">
          <div class="content-grid">
            <!-- Main Content -->
            <article class="main-content">
              <!-- Article Summary -->
              <div class="article-summary">
                <p class="summary-text">{{ blog.summary }}</p>
              </div>
  
              <!-- Article Content -->
              <div class="article-content" v-html="blog.content"></div>
  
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
  </template>
  
  <script>
  export default {
    name: 'BlogDetails',
    data() {
      return {
        blog: {
          id: 1,
          title: 'The Future of Web Development: Trends to Watch in 2025',
          summary: 'Explore the latest trends and technologies shaping the future of web development, from AI integration to progressive web apps.',
          content: `
            <h2 id="introduction">Introduction</h2>
            <p>Web development continues to evolve at a rapid pace, with new technologies and frameworks emerging regularly. As we move into 2025, several key trends are shaping the landscape of modern web development.</p>
            
            <h2 id="ai-integration">AI Integration in Web Development</h2>
            <p>Artificial Intelligence is revolutionizing how we build and interact with websites. From chatbots to personalized user experiences, AI is becoming an integral part of modern web applications.</p>
            
            <h2 id="progressive-web-apps">Progressive Web Apps</h2>
            <p>PWAs continue to bridge the gap between web and mobile applications, offering native-like experiences with the accessibility of web technologies.</p>
            
            <h2 id="serverless-architecture">Serverless Architecture</h2>
            <p>The adoption of serverless computing is changing how we deploy and scale web applications, offering cost-effective and scalable solutions.</p>
            
            <h2 id="conclusion">Conclusion</h2>
            <p>The future of web development is exciting and full of possibilities. By staying informed about these trends, developers can create more engaging and efficient web experiences.</p>
          `,
          mainImage: 'https://images.unsplash.com/photo-1461749280684-dccba630e2f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80',
          author: 'John Doe',
          authorImage: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=150&q=80',
          authorBio: 'John is a senior web developer with over 8 years of experience in building scalable web applications. He specializes in modern JavaScript frameworks and cloud technologies.',
          publishedAt: '2024-12-15T10:30:00Z',
          category: 'Technology',
          readTime: 8,
          tags: ['Web Development', 'AI', 'PWA', 'Serverless', 'JavaScript']
        }
      }
    },
    methods: {
      formatDate(dateString) {
        const date = new Date(dateString);
        return date.toLocaleDateString('en-US', {
          year: 'numeric',
          month: 'long',
          day: 'numeric'
        });
      }
    }
  }
  </script>
  
  <style scoped>
  .blog-details {
    min-height: 100vh;
    background: #f8f [!important]9fa;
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
    border-left: 4px solid #D4AF37;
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
    background: #D4AF37;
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