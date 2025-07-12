<template>
  <div class="card my-4">
    <div class="bg-light rounded-4 p-4">
      <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center mb-3">
        <h3 class="fw-bold mb-2 mb-md-0">{{ blog.title }}</h3>
      </div>
      <div class="mb-3 d-flex flex-wrap gap-3">
        <span class="badge bg-light text-dark border"><i class="far fa-clock me-1"></i> {{ daysAgo(blog.date) }} ago</span>
        <span class="badge bg-light text-dark border"><i class="mdi mdi-comment me-1"></i> {{ blog.comments_count }}</span>
        <span class="badge bg-light text-dark border"><i class="mdi mdi-thumb-up me-1"></i> 124</span>
      </div>
      <img :src="blog.image" class="img-fluid rounded mb-4" style="max-height:500px; object-fit:cover; width:100%;">
      <div class="mb-4">
        <p class="mb-3 text-secondary">{{ blog.description }}</p>
        <p>{{ blog.content }}</p>
        <h6 class="fw-bold mt-4">Commodo ultrices orci tempus et fermentum, pellentesque ultricies.</h6>
        <ul>
          <li>Fermentum neque odio laoreet morbi sit. Venenatis in quam ut non.</li>
          <li>Enim in porta facilisi a vulputate fermentum, morbi. Consequat, id praesent tristique euismod pellentesque.</li>
          <li>Implements This is an external link</li>
          <li>Scelerisque ultricies tincidunt lectus faucibus non morbi sed nibh varius. Quam a, habitasse egestas eleifend.</li>
        </ul>
        <div class="mt-3">
          <button class="btn btn-success btn-sm"><i class="fas fa-edit"></i> Edit Post</button>
        </div>
      </div>
      <!-- Comments Section -->
      <div>
        <div class="mb-3">
            {{ $t('BLOG.COMMENTS') }} <Badge severity="secondary">{{blog.comments.length}}</Badge>
        </div>
        <div v-for="comment in blog.comments" :key="comment.id" class="bg-white rounded-3 p-3 mb-2 border">
          <div class="d-flex align-items-center mb-2">
            <img :src="comment.avatar" class="rounded-circle me-2" style="width:36px; height:36px;">
            <div>
              <div class="fw-semibold">{{ comment.name }}</div>
              <div class="text-muted small">{{ comment.date }}</div>
            </div>
          </div>
          <div class="text-secondary">{{ comment.text }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import BlogService from "@/services/business/BlogService";

export default {
  data() {
    return {
        blogService: new BlogService(),
        blog: {}
    }
  },
  methods: {
    getBlogDetail(id){
        this.blog = this.blogService.getBlogById(id);
    },
    daysAgo(dateStr) {
      const date = new Date(dateStr.split('/').reverse().join('-'));
      const now = new Date();
      const diff = Math.floor((now - date) / (1000 * 60 * 60 * 24));
      return diff > 0 ? `${diff} day${diff > 1 ? 's' : ''}` : 'Today';
    }
  },
  created() {
    this.getBlogDetail(parseInt(this.$route.params.id));
  }
}
</script>

<style scoped>
.bg-light {
  background: #f8fbfd !important;
}
</style>