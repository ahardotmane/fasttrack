<template>
  <div class="container my-4">
    <div class="bg-light rounded-2 p-4">
      <h5 class="fw-bold mb-4">{{ $t('BLOG.ADD') }}</h5>
      <div class="row g-4">
        <div class="col-12 col-lg-8">
          <div class="mb-3">
            <FileUpload
              mode="advanced"
              name="cover"
              accept="image/*"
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
            >
              <template #empty>
                <div class="text-center py-5">
                  <i class="mdi mdi-image-area" style="font-size:2rem"></i>
                  <div class="mt-2 fw-semibold">{{$t('BLOG.IMAGE_UPLOAD_MESSAGE')}}</div>
                </div>
              </template>
            </FileUpload>
          </div>
          <InputText type="text" class="form-control mb-3" :placeholder="$t('BLOG.LABEL')" v-model="form.title" />
          <Textarea class="form-control mb-3" rows="3" :placeholder="$t('BLOG.CONTENT')" v-model="form.richContent" />
          <Editor v-model="form.richContent" editorStyle="height:180px" class="mb-3" />
        </div>
        <div class="col-12 col-lg-4">
            <CustomCard style="overflow: hidden; margin-bottom: 1rem;">
                <template #title><div class="fw-bold mb-2">{{ $t('BLOG.PUBLISH') }}</div></template>
                <template #content>
                    <div class="d-flex justify-content-between align-items-center mb-2 p-2 bg-light rounded">
                        <span>{{ $t('BLOG.STATUS') }}: <span class="fw-normal">{{ form.status }}</span></span>
                        <Button icon="mdi mdi-pencil-outline" class="p-button-text p-0" @click="editStatus" />
                    </div>
                    <div class="d-flex justify-content-between align-items-center p-2 bg-light rounded">
                        <span>{{ $t('BLOG.VISIBILITY') }}: <span class="fw-normal">{{ form.visibility }}</span></span>
                        <Button icon="mdi mdi-pencil-outline" class="p-button-text p-0" @click="editVisibility" />
                    </div>
                </template>
            </CustomCard>
            <CustomCard style="overflow: hidden; margin-bottom: 1rem;">
                <template #title><div class="fw-bold mb-2">{{ $t('BLOG.TAG')}}</div></template>
                <template #content>
                    <div>
                        <span v-for="tag in form.tags" :key="tag">
                            <Tag :value="tag" severity="info" class="mb-2 me-1"></Tag>
                        </span>
                    </div>
                </template>
            </CustomCard>
            <CustomCard>
                <template #title><div class="fw-bold mb-2">{{ $t('BLOG.META') }}</div></template>
                <template #content>
                    <InputText type="text" class="form-control mb-2" :placeholder="$t('BLOG.LABEL')" v-model="form.metaTitle" />
                    <Textarea class="form-control"  rows="5" cols="30"  :placeholder="$t('BLOG.DESCRIPTION')" v-model="form.metaDescription" />
                </template>
            </CustomCard>
        </div>
      </div>
      <div class="d-flex flex-column flex-md-row justify-content-end gap-2 mt-3">
        <Button :label="$t('GLOBAL.CANCEL')" severity="danger" icon="mdi mdi-close" class="p-button-outlined p-button-danger flex-fill flex-md-grow-0" text />
        <Button :label="$t('GLOBAL.SAVE')" icon="mdi mdi-check" class="flex-fill flex-md-grow-0" />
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
import {$t } from "@/plugins/i18n"

export default {
  components: { FileUpload, Editor, Button, CustomCard },
  data() {
    return {
      form: {
        title: '',
        content: '',
        richContent: '',
        status: 'Draft',
        visibility: 'Private',
        tags: ['Software', 'Web'],
        metaTitle: '',
        metaDescription: ''
      }
    }
  },
  methods: {
    onImageSelect(event) {
    },
    editStatus() {
    },
    editVisibility() {
    }
  }
}
</script>

<style scoped>
    .bg-light {
        background: #f8fbfd !important;
    }
</style>