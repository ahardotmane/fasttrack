<template>
  <div v-if="loading" class="card my-4">
    <BlogDetailsSkeleton></BlogDetailsSkeleton>
  </div>
  <div v-else class="card my-4">
    <div class="bg-light rounded-4 p-4">
      <div class="row g-4">
        <div class="col-12 col-lg-8">
          <InputText type="text" class="form-control mb-3" :placeholder="$t('BLOG.LABEL')" v-model="form.title" :invalid="submitted && !form.title" required="true"/>
          <small v-if="submitted && !form.title" class="text-red">{{$t('REQUIRED.TITLE')}}</small>
          <div class="mb-3">
            <FileUpload mode="basic" accept="image/*"  @select="onFileSelect" :invalid="submitted && !form.photoUpload" customUpload auto severity="secondary" class="w-100 mb-2" />
            <img v-if="src" :src="src" alt="Image" class="shadow-md rounded-xl w-full" style="height: 300px;" />
            <small v-if="submitted && !form.photoUpload" class="text-red">{{$t('REQUIRED.IMAGE')}}</small>
          </div>
          <Editor v-model="form.description" editorStyle="height:180px" class="mb-3" aria-required="true" :invalid="submitted && !form.description"/>
          <small v-if="submitted && !form.description" class="text-red">{{$t('REQUIRED.DESCRIPTION')}}</small>
        </div>
        <div class="col-12 col-lg-4">
            <CustomCard style="overflow: hidden; margin-bottom: 1rem;">
                <template #title><div class="fw-bold mb-2">{{ $t('BLOG.TAG')}}</div></template>
                <template #content>
                    <InputGroup class="mb-3" :invalid="submitted && !form.tags?.length">
                        <InputText
                          :placeholder="$t('BLOG.TAG')"
                          v-model="form.tag"
                        />
                        <InputGroupAddon>
                            <Button icon="mdi mdi-check-circle" severity="secondary"  @click="form.tag ? form.tags.push(form.tag) : ''; form.tag = ''" />
                        </InputGroupAddon>
                    </InputGroup>
                    <small v-if="submitted && !form.tags?.length" class="text-red">{{$t('REQUIRED.TAG')}}</small>
                    <div>
                      <span v-for="(tag, idx) in form.tags" :key="tag" class="d-inline-block mb-2 me-1">
                        <Tag :value="tag" severity="info" class="mb-2 me-1">
                          <span class="d-flex align-items-center">
                            {{ tag }}
                            <i
                              class="mdi mdi-close ms-2"
                              style="cursor:pointer; font-size:1rem; font-family: 'Material Design Icons';"
                              @click.stop="removeTag(idx)"
                              title="Remove tag"
                            ></i>
                          </span>
                        </Tag>
                      </span>                 
                    </div>
                </template>
            </CustomCard>
            <CustomCard>
                <template #title><div class="fw-bold mb-2">{{ $t('BLOG.META') }}</div></template>
                <template #content>
                  <InputText class="form-control mb-2" :placeholder="$t('BLOG.LABEL')" v-model="form.metaTitle" :invalid="submitted && !form.metaTitle" required="true"/>
                  <small v-if="submitted && !form.metaTitle" class="text-red">{{$t('REQUIRED.META_TITLE')}}</small>
                  <Textarea class="form-control mb-2" rows="3" cols="30" :placeholder="$t('BLOG.DESCRIPTION')" v-model="form.metaDescription" :invalid="submitted && !form.metaDescription" required="true"/>
                  <small v-if="submitted && !form.metaDescription" class="text-red">{{$t('REQUIRED.META_DESCRIPTION')}}</small>
                </template>
            </CustomCard>
        </div>
      </div>
      <div class="d-flex flex-column flex-md-row justify-content-end gap-2 mt-3">
        <CancelIconBtn  icon="mdi mdi-close" @click="reset" >
          {{ $t('GLOBAL.BACK') }}
        </CancelIconBtn>
        <SaveIconBtn icon="mdi mdi-check" @click="saveData">
          {{ $t('GLOBAL.SAVE') }}
        </SaveIconBtn>
      </div>
    </div>
  </div>
</template>

<script>
import FileUpload from 'primevue/fileupload';
import { default as CustomCard } from 'primevue/card';
import Editor from 'primevue/editor';
import Button from 'primevue/button';
import Textarea from 'primevue/textarea';
import {$t } from "@/plugins/i18n";
import BlogDetailsSkeleton from '../CommonSkeleton/BlogDetailsSkeleton.vue';
import notificationService from '@/services/common/NotificationService'
import BlogService from "@/services/business/BlogService";
import { appendDataToForm } from '@/utils/globalFunctions';

export default {
  components: {
    FileUpload,
    CustomCard,
    Editor,
    Button,
    Textarea,
    BlogDetailsSkeleton
  },
  data() {
    return {
      src: null,
      blog: {},
      submitted: false,
      loading: false,
      form: {
        title: '',
        description: '',
        photoUpload: '',
        tags: [],
        tag: '',
        metaTitle: '',
        metaDescription: ''
      },
      blogService: new BlogService(this)
    }
  },
  methods: {
    getBlogDetail(id){
        this.blogService.getBlogById(id, {
          beforeSend: () => { this.loading = true;},
          onSuccess: (data) => {
            this.blog = data;
            this.form = {
              id: this.blog.id,
              title: this.blog.title,
              description: this.blog.description,
              photoUpload: '',
              tags: this.blog.tags || [],
              tag: '',
              metaTitle: this.blog.meta.title,
              metaDescription: this.blog.meta.description
            }
            this.src = this.generateR2Link(this.blog.photoUrl);
          },
          onError: (error) => {},
          onComplete: ()  => { this.loading = false }
        });
        
    },
    onFileSelect(event) {
      const file = event.files[0];
      const reader = new FileReader();
      reader.onload = async (e) => {
          this.src = e.target.result;
      };
      reader.readAsDataURL(file);
      this.form.photoUpload = file;
    },
    removeTag(idx) {
      this.form.tags.splice(idx, 1);
    },
    saveData(){
      this.submitted = true;
      console.log(this.form);
      const isValid = this.form.title && this.form.description && this.form.metaTitle && this.form.metaDescription
      && this.form.tags?.length > 0;

      if (!isValid) return;
    
      const dataForm = new FormData();
      this.blogService.editAdminBlog(appendDataToForm(dataForm, this.form),this.blog.id, {
        onSuccess: (data) => {
          this.blog = data;
          notificationService.success($t('BLOG.MODIFIED_SUCCES'));
        },
        onError: (error) => {}
      });
    },
    reset(){
      this.$router.push({ name: 'Blog' });
    }
  },
  created() {
    this.getBlogDetail(this.$route.params.id);
  }
}
</script>

<style scoped>
.bg-light {
  background: #f8fbfd !important;
}
</style>