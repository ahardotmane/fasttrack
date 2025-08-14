import { useBlogs } from "@/stores/blogs";
import { mapActions, mapState } from "pinia";
import BlogService from '@/services/business/BlogService';

export default {
    data() {
        return {
            blogService: new BlogService(this),
            loadingBlogs: true,
            errorBlogs: null
        }
    },
    computed: {
      ...mapState(useBlogs, ['fetchedBlogs']),
      blogs(){
        return this.fetchedBlogs??[];
      },
      error(){
        return this.errorBlogs;
      },
      loading(){
        return this.loadingBlogs && this.fetchedBlogs==null;
      }
    },
    methods: {
        ...mapActions(useBlogs, ['setBlogs']),
        fetchBlogs(){
            if(this.fetchedBlogs==null){
                this.blogService.getBlogs({
                    onSuccess: (data) => {
                        this.setBlogs(data);
                    },
                    onError: (error) => {
                        this.errorBlogs = this.$t('ERRORS.BLOG_FETCH_FAILED');
                    },
                    onComplete: () => {
                        this.loadingBlogs = false;
                    },
                    beforeSend: () => {
                        this.errorBlogs = null;
                        this.loadingBlogs = true;
                    }
                })
            }
        }
    }
};