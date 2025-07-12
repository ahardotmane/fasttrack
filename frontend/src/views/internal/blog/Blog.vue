<template>
    <div class="card blogs">
        <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center mb-4">
            <AddNewElementBtn :text=" $t('BLOG.ADD')"  @click="redirectAddBlog" />
        </div>
        <div class="row g-4">
            <div class="col-12 col-md-6 col-lg-4" v-for="article in paginatedBlogs" :key="article.id">
                <div class="card h-100 shadow-sm border-0">
                <div class="position-relative">
                    <img :src="article.image" class="card-img-top" style="height:180px; object-fit:cover;">
                </div>
                <div class="card-body pt-4">
                    <h5 class="card-title">{{ article.title }}</h5>
                    <p class="card-text">{{ article.description }}</p>
                    <div class="d-flex justify-content-between align-items-center mt-3 fw-semibold">
                        <span><i class="mdi mdi-comment-outline"></i> {{ article.comments_count }}</span>
                        <span><i class="mdi mdi-clock-outline"></i> {{ article.date }}</span>
                        <span class="mdi mdi-details" @click="getDetail(article.id)">{{ $t('BLOG.DETAIL') }}</span>
                    </div>
                </div>
                </div>
            </div>
        </div>
    <PaginationComponent :total="blogs.length" v-model="pagination" />
  </div>
</template>

<script>
import BlogService from "@/services/business/BlogService";
import { paginateData } from "@/utils/globalFunctions.ts";
import {$t } from "@/plugins/i18n"

export default {
    name: "Blog",
    data() {
        return {
            blogs: [],
            blogService: new BlogService(),
            blogForm:{
                image: '',
                title: '',
                description: '',
                comments: '',
                content: ''
            },
            pagination: {
                currentPage: 1,
                pageSize: 6
            },
        };
    },
    computed:{
        paginatedBlogs() {
            return paginateData(this.blogs, this.pagination.pageSize, this.pagination.currentPage);
        }
    },
    methods: {
        fetchBlogs() {
            this.blogs = this.blogService.getBlogs(); 
        },
        getDetail(blogId){
            this.$router.push({ name: 'BlogDetail', params: { id: blogId } });
        },
        redirectAddBlog(){
            this.$router.push({ name: 'AddBlog' });
        }
    },
    created(){
        this.fetchBlogs();
    }
}

</script>

<style lang="css">
.card {
  border-radius: 0.5rem;
}
.blogs {
  max-width: 100%;
  padding: 2rem;
  font-family: sans-serif;
}
.card-img-top {
  border-top-left-radius: 0.5rem;
  border-top-right-radius: 0.5rem;
}
.position-relative .rounded-circle {
  transform: translateY(50%);
}
</style>