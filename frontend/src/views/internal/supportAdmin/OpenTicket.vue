<template>
  <div class="card ticket-detail modern-card">
    <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center mb-4 gap-3">
      <div class="w-100">
        <div class="mb-3">
          <label for="title" class="form-label">{{ $t('TICKETS.TITRE') }}</label>
          <InputText
            id="title"
            v-model="ticket.title"
            required
            autofocus
            :invalid="submitted && !ticket.title"
            class="form-control"
          />
          <small v-if="submitted && !ticket.title" class="text-danger">
            {{ $t('REQUIRED.TITLE') }}
          </small>
        </div>

        <div class="d-flex flex-wrap gap-2 mb-3">
            <label for="status" class="form-label">{{ $t('TICKETS.TYPE') }}</label>
            <Select
                inputId="status"
                v-model="ticket.type"
                :options="ticketTypes"
                optionLabel="label"
                class="form-select"
                size="small"
                @change="onTypeChange"
            ></Select>
        </div>

        <div v-if="showSelectBooking" class="mb-3">
            <label for="booking" class="form-label">{{ $t('BOOKING.TITLE') }}</label>
            <ScrollPanel style="width: 100%; height: 250px">
                <DataTable inputId="booking" v-model:selection="ticket.bookingId" size="small" :value="bookings" dataKey="id" tableStyle="min-width: 50rem">
                    <Column selectionMode="single" headerStyle="width: 3rem"></Column>
                    <Column field="airport" :header="$t('BOOKING.AIRPORT')"></Column>
                    <Column field="plan.price" :header="$t('BOOKING.PLAN')"></Column>
                    <Column :header="$t('BOOKING.STATUS')" bodyStyle="text-align:left">
                      <template #body="slotProps">
                       {{ $t('BOOKING.'+slotProps.data.status) }}
                      </template>
                    </Column>
                    <Column :header="$t('BOOKING.TYPE')" bodyStyle="text-align:left">
                      <template #body="slotProps">
                       {{ $t('BOOKING.'+slotProps.data.serviceType) }}
                      </template>
                    </Column>
                    <Column :header="$t('GLOBAL.ACTION')" bodyStyle="text-align:center">
                      <template #body="slotProps">
                        <ConsultDetailBtn :size="20" @click="openConsultBookingDialog(slotProps.data)" />
                      </template>
                    </Column>
                </DataTable>   
            </ScrollPanel>
        </div>

        <div class="mb-3">
          <label for="description" class="form-label">{{ $t('TICKETS.DESCRIPTION') }}</label>
          <Textarea
            id="description"
            v-model="ticket.description"
            rows="4"
            class="form-control"
            :invalid="submitted && !ticket.description"
            :placeholder="$t('TICKETS.COMMENT_PLACEHOLDER')"
          />
          <small v-if="submitted && !ticket.description" class="text-danger">
            {{ $t('REQUIRED.DESCRIPTION') }}
          </small>
        </div>

        <div class="mb-3">
            <label class="form-label">{{ $t('TICKETS.ATTACHMENT') }}</label>
            <FileUpload
              mode="advanced"
              customUpload
              severity="secondary"
              v-model:files="ticket.files"
              @select="onFileSelect"
              :showChooseButton="true"
              :showUploadButton="false"
              :showCancelButton="false"
              :chooseLabel="$t('GLOBAL.CHOOSE')"
              multiple
            >
              <template #header="{ chooseCallback, files }">
                <div class="d-flex gap-2">
                  <Button label="Choose" icon="pi pi-upload" severity="secondary" @click="chooseCallback()" />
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
        </div>

        <div class="mt-4 d-flex justify-content-end mb-3">
          <div>
            <label for="urgent" class="form-label me-4">{{$t('TICKETS.URGENT')}}</label>
            <ToggleSwitch v-model="ticket.urgent" id="urgent" :invalid="submitted && ticket.urgent === null" class="form-group me-4"/>
          </div>
          <SaveIconBtn icon="mdi mdi-check"  @click="saveData">{{ $t('GLOBAL.SAVE') }}</SaveIconBtn>
        </div>
      </div>
    </div>
    <ViewBookingDetails ref="dialogOpenBookingRef" />
  </div>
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
import ViewBookingDetails from '../Dialog/ViewBookingDetails.vue';
import { $t } from '@primevue/themes';
import User from '@/mixins/user/User';
import ParametreService from '@/services/business/ParametreService';
import BookingService from '@/services/business/BookingService';
    
export default {
    name: 'OpenTicket',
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
          submitted: false,
          ticketService: new TicketService(this),
          paramsService: new ParametreService(this),
          bookingService: new BookingService(this),
          bookings: [],
          showSelectBooking: false,
          ticket: {
            description: '',
            title: '',
            type: '',
            urgent: false,
            bookingId: '',
            files: []
          },
          dialogOpenBookingRef: null,
          ticketTypes: [],
        };
    },
    methods: {
        fetchTicketType(){
          this.paramsService.getTicketTypes({
            beforeSend: () => {},
            onSuccess: (response) => { this.ticketTypes = response},
            onError: () => {},
            onComplete: () => {}
          });
        },
        openConsultBookingDialog(booking) {
          this.$refs.dialogOpenBookingRef.consultBooking(booking);
        },
        getCurrentUserBooking(){
          this.bookingService.getMyBooking({
            beforeSend:() => {},
            onSuccess: (response) => {this.bookings = response},
            onError: () => {},
            onComplete: () => {}
          });
        },
        onTypeChange() {
            if(this.ticket.type.bookingRequired) {
              this.getCurrentUserBooking();
            } else {
              this.ticket.bookingId = '';
            }
            this.showSelectBooking = this.ticket.type.bookingRequired;
        },
        reset() {
            this.submitted = false;
            this.ticket = {
                description: '',
                title: '',
                type: '',
                urgent: false,
                bookingId: '',
                files: []
            };
        },
        onFileSelect(event) {
            this.ticket.files = event.files || [];
        },
        fileKey(file) {
            return `${file.name}-${file.size}-${file.lastModified ?? ''}`;
        },
        removeFile(fileToRemove) {
            this.ticket.files = this.ticket.files.filter(
                f =>
                !(f.name === fileToRemove.name &&
                    f.size === fileToRemove.size &&
                    (f.lastModified ?? '') === (fileToRemove.lastModified ?? ''))
            );
        },
        saveData() {
            this.submitted = true;
            const isValid = this.ticket.description && this.ticket.title && this.ticket.type;
            const bookingEmpty = !this.ticket.bookingId && this.ticket.type.bookingRequired;
            if(!isValid || bookingEmpty) return;
            const formData = new FormData();
            formData.append('type', this.ticket.type.name);
            formData.append('title', this.ticket.title);
            formData.append('description', this.ticket.description);
            formData.append('urgent', this.ticket.urgent);
            formData.append('bookingid', this.ticket?.bookingId?.id);
            if (this.ticket.files && this.ticket.files.length > 0) {
              this.ticket.files.forEach(file => {
                formData.append("files", file);
              });
            }
            this.ticketService.openTicket( formData,
                {
                    beforeSend: () => {},
                    onSuccess: (response) => {notificationService.success($t('TICKETS.TICKET_CREATED'));},
                    onError: (error) => {},
                    onComplete: () => {}
                }
            );
        }
    },
    created() {
      this.fetchTicketType();
    }
}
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