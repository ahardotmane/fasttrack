<template>
  <div class="container my-4">
    <div class="bg-light rounded-2 p-4">
      <div class="row g-4">
        <div class="col-12 col-lg-8">
          <div class="mb-3">
            <FileUpload
              mode="advanced"
              name="cover"
              accept="image/*"
              :multiple="false" 
              :auto="false"
              :customUpload="true"
              @select="onImageSelect"
              :showUploadButton="false"
              :showCancelButton="false"
              :showChooseButton="true"
              class="w-100"
              chooseLabel="Choose"
              uploadLabel="Upload"
              cancelLabel="Cancel"
              :invalid="submitted && !form.photoUpload"
              :maxFileSize="1000000"
              :fileLimit="1">
            >
              <template #empty>
                <div class="text-center py-5">
                  <i class="mdi mdi-image-area" style="font-size:2rem"></i>
                  <div class="mt-2 fw-semibold">{{$t('BLOG.IMAGE_UPLOAD_MESSAGE')}}</div>
                </div>
              </template>
            </FileUpload>
            <small v-if="submitted && !form.photoUpload" class="text-red">{{$t('REQUIRED.IMAGE')}}</small>
          </div>
          <InputText type="text" class="form-control mb-3" :placeholder="$t('BLOG.LABEL')" v-model="form.title" :invalid="submitted && !form.title" required="true"/>
          <small v-if="submitted && !form.title" class="text-red">{{$t('REQUIRED.TITLE')}}</small>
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
          {{ $t('GLOBAL.CANCEL') }}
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
import {appendDataToForm} from '@/utils/globalFunctions';
import BlogService from '@/services/business/BlogService';
import notificationService from '@/services/common/NotificationService'

export default {
  components: { FileUpload, Editor, Button, CustomCard },
  data() {
    return {
      submitted: false,
      form: {
        title: '',
        description: '',
        photoUpload: '',
        tags: [],
        tag: '',
        metaTitle: '',
        metaDescription: ''
      },
      blogService: new BlogService(this, this.$router)
    }
  },
  methods: {
    onImageSelect(event) {
      if (event.files && event.files.length > 0) {
        this.form.photoUpload = event.files[0];
      } else {
        this.form.photoUpload  = null;
      }
    },
    removeTag(idx) {
      this.form.tags.splice(idx, 1);
    },
    saveData(){
      this.submitted = true;
      console.log(this.form.photoUpload.name);
      const isValid = this.form.title && this.form.photoUpload && this.form.description && this.form.metaTitle && this.form.metaDescription
      && this.form.tags?.length > 0;
      if (!isValid) return;
      const dataForm = new FormData();

      this.blogService.saveAdminBlog(appendDataToForm(dataForm, this.form), {
        onSuccess: (data) => {
          notificationService.success(this.$t('BLOG.CREATED_SUCCES'));
          this.reset();
        },
        onError: (error) => { notificationService.error(error.message); }
      });
    },
    reset() {
      this.form = {
        title: '',
        description: '',
        photoUpload: '',
        tags: [],
        tag: '',
        metaTitle: '',
        metaDescription: ''
      };
      this.submitted = false;
      this.$router.push({ name: 'Blog' });
    },
  }
}
</script>

<style scoped>
    .bg-light {
        background: #f8fbfd !important;
    }
</style>