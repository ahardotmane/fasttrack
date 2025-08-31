<template>
    <div v-if="loading" class="card blogs">
        <SkeletonCard :nbRow="3"></SkeletonCard>
    </div>
    <div v-else class="card blogs">
        <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center mb-2">
            <AddNewElementBtn :text=" $t('BLOG.ADD')"  @click="redirectAddBlog" class="mb-2"/>
            <FloatLabel variant="on" class="w-90 w-md-50 w-lg-30 mb-2">
                <IconField>
                    <InputText v-model="filters.search" class="w-100" fluid size="small" />
                    <InputIcon class="me-2">
                        <i class="mdi mdi-book-search-outline"></i>
                    </InputIcon>
                </IconField>
                <label for="dd-research">{{$t('BLOG.SEARCH_PLACEHOLDER')}}</label>
            </FloatLabel>
        </div>
        <div class="row g-4">
            <div class="col-12 col-md-6 col-lg-4" v-if="filterdBlogs.length" v-for="article in paginatedBlogs" :key="article.id">
                <CustomCard class="h-100">
                    <template #title>
                        <div class="fw-bold mb-2">{{ article.title }}</div>
                    </template>
                    <template #content>
                        <div class="d-flex flex-column h-100">
                            <img :src="this.generateR2Link(article.photoUrl)" class="img-fluid mb-3" style="height:180px; object-fit:cover;">
                            <h6 class="text-muted mb-2">{{ article.meta.title }}</h6>
                            <p class="mb-3">{{ article.meta.description.slice(0, 100) }}  ... </p>
                            <div class="d-flex justify-content-between align-items-center mt-auto fw-semibold">
                                <span><i class="mdi mdi-clock-outline"></i> {{ formatDate(article.time) }}</span>
                                <span class="mdi mdi-delete-circle" v-if="hasRight('DELETE_BLOGS')" style="cursor: pointer" @click="deleteBlog(article.id)">{{  $t('GLOBAL.DELETE') }}</span>
                                <span class="mdi mdi-book-edit-outline" style="cursor: pointer" @click="getDetail(article.id)"> {{  $t('BLOG.DETAIL') }}</span>
                            </div>
                        </div>
                    </template>
                </CustomCard>
            </div>
            <div class="col-12 empty-skelet-containerty" v-else>
                  <el-empty :description="$t('GLOBAL.NO_RECORD_FOUND')" />
            </div>
        </div>
        <PaginationComponent :total="filterdBlogs.length" v-model="pagination" />
    </div>
</template>

<script>
import { default as CustomCard } from 'primevue/card';
import BlogService from "@/services/business/BlogService";
import NotificationService from '@/services/common/NotificationService'
import { paginateData } from "@/utils/globalFunctions.ts";
import SkeletonCard from '../CommonSkeleton/SkeletonCard.vue';
import {$t } from "@/plugins/i18n";

export default {
    name: "Blog",
    components: { CustomCard, SkeletonCard },
    data() {
        return {
            blogs: [],
            blogService: new BlogService(this),
            pagination: {
                currentPage: 1,
                pageSize: 6,
            },
            filters: {
                search: ''
            },
            loading: false,
        };
    },
    computed:{
        filterdBlogs() {
            return this.blogs.filter(blog => {
                const searchTerm = this.filters.search.toLowerCase();
                return blog.title.toLowerCase().includes(searchTerm) ||
                       blog.meta.description.toLowerCase().includes(searchTerm) ||
                       blog.tags.some(tag => tag.toLowerCase().includes(searchTerm)) ||
                       blog.meta.description.toLowerCase().includes(searchTerm) ||
                       blog.meta.title.toLowerCase().includes(searchTerm);
            });
        }
        ,paginatedBlogs() {
            return paginateData(this.filterdBlogs, this.pagination.pageSize, this.pagination.currentPage);
        }
    },
    methods: {
        fetchBlogs() {
            this.blogService.getBlogs({
                beforeSend: () => { this.loading = true; },
                onSuccess: (data) => {  this.blogs = data; },
                onError: (error) => {},
                onComplete: () => { this.loading = false; }
            }); 
        },
        getDetail(blogId){
            this.$router.push({ name: 'BlogDetail', params: { id: blogId } });
        },
        redirectAddBlog(){
            this.$router.push({ name: 'AddBlog' });
        },
        daysAgo(dateStr) {
            const date = new Date(dateStr.split('/').reverse().join('-'));
            const now = new Date();
            const diff = Math.floor((now - date) / (1000 * 60 * 60 * 24));
            return diff > 0 ? `${diff}  ${diff > 1 ? $t('GLOBAL.DAYS') : $t('GLOBAL.DAY')}` : $t('GLOBAL.TODAY');
        },
        deleteBlog(blogId){
            this.blogService.deleteBlog(blogId, {
                beforeSend: () => {},
                onSuccess: () => { NotificationService.success($t('GLOBAL.DELETED_SUCCES'));},
                onError: () => {},
                onComplete: () => {}
            });
        }
    },
    created() {
        this.fetchBlogs();
    }
}

</script>

<style scoped >
.card {
  border-radius: 0.5rem;
}
.blogs {
  max-width: 100%;
  padding: 2rem;
  font-family: sans-serif;
}
</style>