<template>
  <div v-if="loading" class="card ticket-detail modern-card">
    <TicketDetailSkeleton></TicketDetailSkeleton>
  </div>

  <div v-else class="card ticket-detail modern-card">
    <div class="d-flex justify-content-end">
        <GoBackBtn
            routeName="TicketsAdmin"
            :text="$t('GLOBAL.BACK')"
        />
    </div>
    <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center mb-4 gap-3">
      <div>
        <h3 class="mb-2 d-flex align-items-center gap-2">
          {{ ticket.title }}
          <Badge v-if="ticket.urgent" :value="$t('TICKETS.URGENT')" severity="danger" class="rounded-pill"/>
        </h3>
        <div class="d-flex flex-wrap gap-2">
          <Tag :value="ticket.typeLabel" severity="secondary" rounded />
          <Tag :value="ticket.statusLabel" severity="info" rounded />
          <FloatLabel v-if="ticket.status!=='CLOSED'"  class="w-full ms-1 md:w-56" variant="on">
            <Select inputId="status" v-model="newTicketStatus" :options="ticketStatus" optionLabel="label" 
            optionValue="value" 
            fluid 
            size="small" 
            @change="onStatusChange"/>
            <label for="status">{{ $t('TICKETS.CHANGE_STATUS_LABEL') }}</label>
          </FloatLabel>
        </div>
      </div>
      <div class="text-muted small d-flex flex-column align-items-md-end">
        <el-tooltip
          class="box-item mb-2"
          :content="$t('GLOBAL.ADDING_DATE')"
          placement="left-start"
        >
          <el-button><span><i class="mdi mdi-calendar-plus-outline"></i> {{ formatDate(ticket.createdAt) }}</span></el-button>
        </el-tooltip>
        <el-tooltip
          v-if="ticket.updatedAt"
           class="box-item"
          :content="$t('GLOBAL.MODIFING_DATE')"
          placement="left-start"
        >
          <el-button><span><i class="mdi mdi-calendar-sync-outline"></i> {{ formatDate(ticket.updatedAt) }}</span></el-button>
        </el-tooltip>
      </div>
    </div>

    <div class="row g-4 mb-4">
      <div class="col-lg-8" :style="!ticket.booking ? 'width:100%' : ''">
        <div class="section-card p-3">
          <div class="row">
            <div class="col-sm-6 mb-3">
              <div class="text-uppercase text-muted small fw-semibold mb-1">{{ $t('GLOBAL.ADD_BY') }}</div>
              <div class="fw-medium">
                {{ ticket.createdBy?.firstName }} {{ ticket.createdBy?.lastName }}
                <span class="text-muted">({{ ticket.createdBy?.email }})</span>
              </div>
            </div>
            <div class="col-sm-6 mb-3" v-if="ticket.updatedBy">
              <div class="text-uppercase text-muted small fw-semibold mb-1">{{ $t('GLOBAL.MODIFIYING_BY') }}</div>
              <div class="fw-medium">
                {{ ticket.updatedBy?.firstName }} {{ ticket.updatedBy?.lastName }}
                <span class="text-muted">({{ ticket.updatedBy?.email }})</span>
              </div>
            </div>
          </div>

          <Divider class="my-3" />

          <div class="text-uppercase text-muted small fw-semibold mb-2">{{ $t('TICKETS.DESCRIPTION') }}</div>
          <div class="desc-box">
            {{ ticket.description }}
          </div>
        </div>
      </div>

      <div class="col-lg-4" v-if="ticket.booking">
        <div class="section-card p-3 h-100">
          <div class="d-flex justify-content-between align-items-center mb-2">
            <h6 class="mb-0">{{$t('BOOKING.TITLE')}}</h6>
            <ConsultDetailBtn :size="20" @click="openConsultBookingDialog(ticket.booking)" />
          </div>
          <ul class="list-unstyled small mb-0">
            <li class="mb-1"><strong>{{ $t('BOOKING.STATUS') }}:</strong> {{ $t('BOOKING.'+ticket.booking.status) }}</li>
            <li class="mb-1"><strong>{{ $t('BOOKING.AIRPORT') }}:</strong> {{ ticket.booking.airport }}</li>
            <li class="mb-1"><strong>{{ $t('BOOKING.TYPE') }}:</strong> {{ $t('BOOKING.'+ticket.booking.serviceType) }}</li>
            <li class="mb-1"><strong>{{ $t('BOOKING.LUGGAGE_NUMBER') }}:</strong> {{ ticket.booking.luggageNumber }}</li>
            <li class="mb-1"><strong>{{ $t('BOOKING.HAS_PET') }}:</strong> {{ ticket.booking.hasPet ? $t('GLOBAL.YES') : $t('GLOBAL.NO') }}</li>
            <li v-if="ticket.booking.passengers" class="mb-1">
              <strong>{{ $t('BOOKING.PASSENGERS') }}:</strong> {{ ticket.booking.passengers.length }}
            </li>
          </ul>
        </div>
      </div>
    </div>

    <div class="section-card p-3 mb-4">
      <div class="d-flex justify-content-between align-items-center mb-2">
        <h6 class="mb-0">{{ $t('TICKETS.ATTACHMENT') }}</h6>
      </div>
      <div v-if="ticket.attachments && ticket.attachments.length" class="d-flex flex-wrap gap-2">
        <Chip
          v-for="file in ticket.attachments"
          :key="file.id"
          :label="file.name"
          icon="mdi mdi-paperclip"
          class="attachment-chip rounded-pill cursor-pointer"
          @click="downloadAssets(file.link)"
        />
      </div>
      <div v-else class="text-muted small">
        {{ $t('GLOBAL.NO_RECORD_FOUND') }}
      </div>
    </div>

    <div class="row g-4 mb-2">
      <div class="col-lg-12">
        <div class="section-card p-3">
          <div class="d-flex align-items-center gap-2 ">
            <h6 class="mb-0">{{ $t('TICKETS.COMMENT') }}</h6>
            <Badge :value="(ticket.comments && ticket.comments.length) || 0" size="large" severity="secondary" class="rounded-pill" />
          </div>
            <div v-if="ticket.comments && ticket.comments.length" class="mb-3">
              <ScrollPanel style="width: 100%; height: 400px">
              <div
                  v-for="comment in ticket.comments"
                  :class="{
                    'my-comment': currentUsername === comment.creator?.email
                  }"
                  :key="comment.id"
                  class="comment-item rounded-3 p-3 mb-3 w-50"
                >
                <div class="d-flex">
                  <Avatar
                    class="me-3 flex-shrink-0"
                    :label="(comment.creator?.firstName || 'U').charAt(0)"
                    size="large"
                  />
                  <div class="rounded-3">
                    <div class="fw-semibold">{{ comment.creator.lastName + ' ' + comment.creator.firstName }}</div>
                    <div class="text-muted small mb-2">{{ formatDate(comment.time) }}</div>
                    <div class="text-body mb-2">{{ comment.comment }}</div>

                    <div v-if="comment.attachments && comment.attachments.length" class="d-flex flex-wrap gap-2">
                      <Chip
                        v-for="cf in comment.attachments"
                        :key="cf.id"
                        :label="cf.name"
                        icon="mdi mdi-link-variant"
                        class="attachment-chip rounded-pill cursor-pointer"
                        @click="downloadAssets(cf.link)"
                      />
                    </div>
                  </div>
                </div>
              </div>
              </ScrollPanel>
            </div>
            <div v-else>
              <el-empty :description="$t('GLOBAL.NO_RECORD_FOUND')" />
            </div>
          <Divider class="my-3 mt-12" />
          <div v-if="ticket.status !=='CLOSED'" class="d-flex flex-column gap-2" style="width: 100%;">
            <Textarea
              v-model="newCommentForm.comment"
              rows="4"
              autoResize
              :placeholder="$t('TICKETS.COMMENT_PLACEHOLDER')"
              :invalid="submitted && !newCommentForm.comment"
            />
            <small v-if="submitted && !newCommentForm.comment" class="text-danger">{{ $t('REQUIRED.DESCRIPTION') }}</small>
            <FileUpload
              mode="advanced"
              v-model:files="newCommentForm.files"
              customUpload
              severity="secondary"
              @select="onFileSelect"
              :showChooseButton="true"
              :showUploadButton="false"
              :showCancelButton="false"
              :chooseLabel="$t('GLOBAL.CHOOSE')"
              multiple
            >
              <template #header="{ chooseCallback, files }">
                <div class="d-flex gap-2">
                  <Button :label="$t('GLOBAL.CHOOSE')" icon="pi pi-upload" severity="secondary" @click="chooseCallback()" />
                </div>
              </template>
              <template #content="{ files }">
                <div v-if="files?.length" class="d-flex flex-wrap gap-2">
                  <Chip
                    v-for="file in files"
                    :key="fileKey(file)"
                    :label="file.name"
                    removable
                    class="attachment-chip rounded-pill"
                    @remove="removeFile(file)"
                  />
                </div>
              </template>
            </FileUpload>
            
            <div class="d-flex justify-content-end">
              <SaveIconBtn icon="mdi mdi-send" @click="saveData">
                {{ $t('GLOBAL.SEND') }}
              </SaveIconBtn>
            </div>
          </div>
        </div>
      </div>
    </div>
  <!--  <div class="row g-4 mb-2">
      <div class="col-lg-12">
        <div class="section-card p-3 d-flex flex-column gap-2">
          <div class="d-flex align-items-center justify-content-between">
            <h6 class="mb-0">{{ $t('TICKETS.POST_COMMENT') }}</h6>
          </div>

          <Textarea
            v-model="newCommentForm.comment"
            rows="4"
            autoResize
            :placeholder="$t('TICKETS.COMMENT_PLACEHOLDER')"
            :invalid="submitted && !newCommentForm.comment"
          />
          <small v-if="submitted && !newCommentForm.comment" class="text-danger">{{ $t('REQUIRED.DESCRIPTION') }}</small>
          <h6 class="mb-0">{{ $t('TICKETS.ATTACHMENT') }}</h6>
          <FileUpload
            mode="basic"
            severity="secondary"
            :auto="false"
            :customUpload="true"
            @select="onFileSelect"
            :showChooseButton="true"
            :chooseLabel="$t('GLOBAL.CHOOSE')"
          />

          <div class="d-flex justify-content-end">
            <SaveIconBtn icon="mdi mdi-send" @click="saveData">
              {{ $t('GLOBAL.SEND') }}
            </SaveIconBtn>
          </div>
        </div>
      </div>
    </div>
  -->
  </div>
  <ViewBookingDetails ref="dialogOpenBookingRef" />
</template>

<script>
import TicketDetailSkeleton from '../CommonSkeleton/TicketDetailSkeleton.vue';
import Tag from 'primevue/tag';
import Textarea from 'primevue/textarea';
import FileUpload from 'primevue/fileupload';
import Avatar from 'primevue/avatar';
import Badge from 'primevue/badge';
import Divider from 'primevue/divider';
import Chip from 'primevue/chip';
import ScrollPanel from 'primevue/scrollpanel';

import TicketService from '@/services/business/TicketService';
import notificationService from '@/services/common/NotificationService';
import { formatDate as formatDateUtil, appendDataToForm, paginateData } from '@/utils/globalFunctions.ts';
import ViewBookingDetails from '../Dialog/ViewBookingDetails.vue';
import GoBackBtn from '@/components/buttons/GoBackBtn.vue';
import { $t } from '@primevue/themes';
import User from '@/mixins/user/User';
import { BASE_URL } from '@/config/env';
import { ASSETS_PATH } from '@/settings/backend-routes';

export default {
  name: 'TicketDetail',
  mixins: [User],
  components: {
    TicketDetailSkeleton,
    Tag,
    Textarea,
    FileUpload,
    Avatar,
    Badge,
    Divider,
    Chip,
    ScrollPanel,
    ViewBookingDetails
  },
  data() {
    return {
      loading: false,
      submitted: false,
      newTicketStatus: null,
      ticket: { comments: [], attachments: [] },
      ticketService: new TicketService(this),
      newCommentForm: {
        comment: '',
        files: []
      },
      dialogOpenBookingRef: null,
      pagination: {
        currentPage: 1,
        pageSize: 3
      },
      ticketStatus: [
        { label: this.$t('TICKETS.OPEN'), value: 'OPEN' },
        { label: this.$t('TICKETS.IN_PROGRESS'), value: 'IN_PROGRESS' },
        { label: this.$t('TICKETS.RESOLVED'), value: 'RESOLVED' },
        { label: this.$t('TICKETS.CLOSED'), value: 'CLOSED' },
        { label: this.$t('TICKETS.WAITING_FOR_CUSTOMER'), value: 'WAITING_FOR_CUSTOMER'},
        { label: this.$t('TICKETS.ESCALATED'), value: 'ESCALATED'},
        { label: this.$t('TICKETS.CANCELED'), value: 'CANCEL'}
      ]
    };
  },
  computed: {
    paginatedComments() {
      return paginateData(this.ticket.comments || [], this.pagination.pageSize, this.pagination.currentPage);
    }
  },
  methods: {
    fetchTicket() {
      const id = this.$route.params.id;
      this.ticketService.getTicketById(id, {
        beforeSend: () => { this.loading = true; },
        onSuccess: (data) => { this.ticket = data || { comments: [], attachments: [] };},
        onError: (data) => { this.ticket = data || { comments: [], attachments: [] };},
        onComplete: () => { this.loading = false; }
      }); 
    
    },
    onFileSelect(event) {
      this.newCommentForm.files = event.files || [];
    },
    fileKey(file) {
      return `${file.name}-${file.size}-${file.lastModified ?? ''}`;
    },
    removeFile(fileToRemove) {
      this.newCommentForm.files = this.newCommentForm.files.filter(
        f =>
          !(f.name === fileToRemove.name &&
            f.size === fileToRemove.size &&
            (f.lastModified ?? '') === (fileToRemove.lastModified ?? ''))
      );
    },
    formatDate(date) {
      return formatDateUtil(date);
    },
    openLink(url) {
      if (url) window.open(url, '_blank', 'noopener');
    },
    saveData() {
      this.submitted = true;
      if (!this.newCommentForm.comment || !this.newCommentForm.comment.trim() || this.ticket.status === 'CLOSED') return;

      const id = this.$route.params.id;
      const formData = new FormData();
      this.newCommentForm
      formData.append('comment', this.newCommentForm.comment);
      formData.append();
      if (this.newCommentForm.files && this.newCommentForm.files.length > 0) {
        this.newCommentForm.files.forEach(file => {
          formData.append("files", file);
        });
      }
      
      this.ticketService.addTicketComment(id, formData, {
        beforeSend: () => {},
        onSuccess: (newComment) => {
          if (!this.ticket.comments) this.ticket.comments = [];
          this.ticket.comments.unshift(newComment);
          this.reset();
          notificationService.success(this.$t('TICKETS.COMMENT_ADD_SUCCESS'));
        },
        onError: () => {},
        onComplete: () => {}
      });
    },
    reset() {
      this.submitted = false;
      this.newCommentForm = { comment: '', files: [] };
    },
    openConsultBookingDialog(booking) {
      this.$refs.dialogOpenBookingRef.consultBooking(booking);
    },
    onStatusChange(value) {
      if(this.ticket.status === 'CLOSED') return;
      notificationService.confirm(this.$t('TICKETS.CONFIRM_CHANGE_STATUS'), {
        done: () => {
          this.ticketService.updateTicketStatus(this.ticket.id, value.value, {
            beforeSend: () => {},
            onSuccess: (updated) => {
              this.ticket.status = updated.status;
              this.ticket.statusLabel = updated.statusLabel;
              this.ticket = {...this.ticket, ...updated};
              notificationService.success(this.$t('TICKETS.STATUS_UPDATE_SUCCESS'));
            },
            onError: (error) => {},
            onComplete: () => {}
          })
        }, 
        cancel: () => {
          notificationService.inform(this.$t('GLOBAL.CANCEL'));
        }
      });
    },
    downloadAssets(key){
      window.open(`${BASE_URL}${ASSETS_PATH}/download?key=${key}`,"_blank");
    }
  },
  created() {
    this.fetchTicket();
  }
};
</script>

<style scoped>
.card {
  border-radius: 14px;
}
.ticket-detail {
  max-width: 100%;
  padding: 2rem;
  font-family: system-ui, -apple-system, Segoe UI, Roboto, Helvetica, Arial, sans-serif;
}

.modern-card {
  border: 1px solid #e9eef5;
  box-shadow: 0 8px 24px rgba(28, 39, 60, 0.06);
  background: linear-gradient(180deg, #ffffff 0%, #fbfcff 100%);
}

.section-card {
  background: #ffffff;
  border: 1px solid #eef2f7;
  border-radius: 12px;
}

.desc-box {
  background: #f8fafc;
  border: 1px solid #edf2f7;
  border-radius: 10px;
  padding: 0.875rem 1rem;
  color: #334155;
}

.comment-item {
  background: #f9fbff;
  border: 1px solid #e8eef7;
}

.attachment-chip :deep(.p-chip) {
  background: #f1f5f9;
  color: #334155;
  border: 1px solid #e2e8f0;
}

.cursor-pointer { cursor: pointer; }

.my-comment {
  background: #d4f8d4 !important;
  float: right !important;
  border: 1px solid #e8eef7;
}
</style>