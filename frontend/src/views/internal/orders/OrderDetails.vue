<template>
    <div v-if="loading" >
        <OrderDetailsSkeleton v-if="loading" :nbColumn="5"></OrderDetailsSkeleton>
    </div>
  <div v-else>
    <div v-if="!order">
      <NotFound />
    </div>
    <div v-else>
      <div class="card mb-4">
        <div class="card-header bg-primary text-white">
          <span class="mdi mdi-alert-circle-outline details-icon me-2"></span>
          {{ $t('ORDERS.ORDER_INFO') }}
        </div>
        <div class="card-body row">
          <div class="card-body p-4">
            <div class="row g-3">
              <div class="col-md-6">
                <div class="d-flex align-items-center mb-2">
                  <i class="mdi mdi-barcode-scan text-primary me-2 icon-md"></i>
                  <strong class="text-muted">{{ $t('GLOBAL.ID') }}:</strong>
                  <span class="ms-2">{{ order.id }}</span>
                </div>
                <div class="d-flex align-items-center mb-2">
                  <i class="mdi mdi-airplane-takeoff text-primary me-2 icon-md"></i>
                  <strong class="text-muted">{{ $t('ORDERS.AIRPORT') }}:</strong>
                  <span class="ms-2">{{ order.airport }}</span>
                </div>
                <div class="d-flex align-items-center mb-2">
                  <i class="mdi mdi-account-tie text-primary me-2 icon-md"></i>
                  <strong class="text-muted">{{ $t('BOOKING.CREATOR') }}:</strong>
                  <span class="ms-2">{{ order.creator?.lastName }} {{ order.creator?.firstName }}</span>
                </div>
              </div>
              <div class="col-md-6">
                <div class="d-flex align-items-center mb-2">
                  <i class="mdi mdi-currency-usd text-primary me-2 icon-md"></i>
                  <strong class="text-muted">{{ $t('ORDERS.PRICE') }}:</strong>
                  <span class="ms-2">{{ order.plan?.price ? `$${order.plan.price.toFixed(2)}` : '-' }}</span>
                </div>
                <div class="d-flex align-items-center mb-2">
                  <i class="mdi mdi-email-outline text-primary me-2 icon-md"></i>
                  <strong class="text-muted">{{ $t('ORDERS.EMAIL') }}:</strong>
                  <span class="ms-2">{{ order.creator?.email }}</span>
                </div>
                <div  v-if="!submitted" class="d-flex align-items-center">
                  <i class="mdi mdi-flag-checkered text-primary me-2 icon-md"></i>
                  <strong class="text-muted">{{ $t('ORDERS.STATUT') }}:</strong>
                  <span  :class="typeTagClass(order.status)" class="tag me-1">{{ statusLabel(order.status) }}</span>
                  
                  
               <EditIcon
                :size="30"
                :isActive="true"
                @click="StatusEdit"
                class="shadow-none"
               />

              </div>
              <div v-else class="d-flex align-items-center col-md-3 mt-2">
                <i class="mdi mdi-flag-checkered text-primary me-2 icon-md"></i>
                <strong class="text-muted">{{ $t('ORDERS.STATUT') }}:</strong>
                <Select v-model="newStatus" class="w-100" size="small"  :options="availableStatus" optionLabel="name" optionValue="value" fluid></Select>
                <div class="d-flex flex-aligned  ms-2 ">
                  <CancelIconBtn icon="mdi mdi-close" @click="submitted = false;"  class="CancelIconBtn shadow-none"/>
                  <SaveIconBtn icon="mdi mdi-check" @click="submitStatus" class="SaveIconBtn shadow-none"/>
                </div>
              </div>

              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="card mb-4">
        <div class="card-header bg-success text-white">
          <span class="mdi mdi-account-star-outline"></span>
          {{ $t('ORDERS.PRIMARY_PASSENGER') }}
        </div>
        <div class="card-body row">
          <template v-if="order.primaryPassenger">
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('USER.FIRSTNAME') }}:</strong>
              <span class="ms-2"> {{ order.primaryPassenger.firstname }} </span>
            </div>
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('USER.LASTNAME') }}:</strong>
              <span class="ms-2"> {{ order.primaryPassenger.lastname }} </span>
            </div>
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('BOOKING.BIRTHDAY') }}:</strong>
               {{ formatDate(order.primaryPassenger?.birthDay) }} 
            </div>
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('BOOKING.ADULTY_TYPE') }}:</strong>
              <span class="ms-2"> {{ $t('BOOKING.' + order.primaryPassenger.type) }} </span>
            </div>
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('BOOKING.FLIGHT_TYPE') }}:</strong>
              <span class="ms-2"> {{ $t('BOOKING.' + order.primaryPassenger.flightType) }} </span>
            </div>
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('BOOKING.HAS_DISABILITY') }}:</strong>
              <span class="ms-2"> {{ order.primaryPassenger.hasDisability ? $t('GLOBAL.YES') : $t('GLOBAL.NO') }} </span>
            </div>
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('USER.EMAIL') }}:</strong>
              <span class="ms-2"> {{ order.primaryPassenger.email }} </span>
            </div>
            <div class="col-md-6">
              <strong class="text-muted">{{ $t('USER.PHONE') }}:</strong>
              <span class="ms-2"> {{ order.primaryPassenger.phone.code + order.primaryPassenger.phone.phone }} </span>
            </div>
          </template>
          <template v-else>
            <div class="alert alert-warning mb-0 w-100">{{ $t('ORDERS.NO_PRIMARY_PASSENGER') }}</div>
          </template>
        </div>
      </div>

      <div class="card mb-4">
        <div class="card-header bg-secondary text-white">
          <span class="mdi mdi-account-group-outline"></span>
          {{ $t('ORDERS.PASSENGERS') }}
        </div>
        <div class="card-body">
          <div class="table-responsive">
            <table class="table table-sm table-hover align-middle">
              <thead class="table-light">
                <tr>
                  <th>{{ $t('USER.FIRSTNAME') }}</th>
                  <th>{{ $t('USER.LASTNAME') }}</th>
                  <th>{{ $t('BOOKING.BIRTHDAY') }}</th>
                  <th>{{ $t('BOOKING.FLIGHT_TYPE') }}</th>
                  <th>{{ $t('BOOKING.ADULTY_TYPE') }}</th>
                  <th>{{ $t('BOOKING.HAS_DISABILITY') }}</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(passenger, idx) in order.passengers" :key="idx">
                  <td>{{ passenger.firstname }}</td>
                  <td>{{ passenger.lastname }}</td>
                  <td>{{ formatDate(passenger.birthDay) }}</td>
                  <td>{{ $t('BOOKING.' + passenger.flightType) }}</td>
                  <td>{{ $t('BOOKING.' + passenger.type) }}</td>
                  <td>{{ passenger.hasDisability ? $t('GLOBAL.YES') : $t('GLOBAL.NO') }}</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <div class="row">
        <div class="col-md-8">
          <div class="card mb-4">
            <div class="card-header bg-warning text-white">
              <span class="mdi mdi-ticket-outline"></span>
              {{ $t('ORDERS.TICKETS') }}
            </div>
            <div class="card-body p-4">
              <div v-if="order.tickets?.length">
                <div
                  v-for="ticket in order.tickets"
                  :key="ticket.id"
                  class="ticket-item mb-3 p-3 rounded-3 bg-light d-flex"
                >
                  <div class="ticket-left-bar" :class="priorityTagClass(ticket.urgent)"></div>
                  <div class="ticket-content ms-3 flex-grow-1">
                    <h6 class="mb-3 fw-bold text-primary">{{ ticket.title }}</h6>
                    <div class="row g-2 small">
                      <div class="d-flex align-items-center flex-nowrap gap-2 mb-2">
                        <strong class="me-2">{{ $t('ORDERS.TICKET_STATUS') }}:</strong>
                        <span :class="['tag', statusTagClass(ticket.status)]">
                          {{ ticket.statusLabel }}
                          
                        </span>
                        <span
                          v-if="ticket.urgent"
                          :class="['tag', priorityTagClass(ticket.urgent), 'ms-40']"
                        >
                          {{ $t('TICKETS.URGENT') }}
                        </span>
                      </div>
                      <div class="mb-2">
                        <strong>{{ $t('BOOKING.CREATED') }}:</strong>
                        {{ formatDate(ticket.createdAt) }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
              <p v-else class="text-muted">{{ $t('ORDERS.NO_TICKETS') }}</p>
            </div>
          </div>
        </div>

        <div class="col-md-4">
          <div class="card mb-4">
            <div class="card-header bg-primary text-white">
              <span class="mdi mdi-comment-text-outline"></span>
              {{ $t('ORDERS.FEEDBACK') }}
            </div>

            <div class="card-body">
              <div v-if="!hasFeedback" class="text-center">
                <p class="text-muted mb-0">
                  {{ $t('REVIEWS.NO_FEEDBACK_AVAILABLE') }}
                </p>
              </div>

              <div v-else>
                <div v-if="!isEditing">
                  <div class="d-flex justify-content-between align-items-center mb-3">
                    <div>
                      <strong class="text-muted">{{ $t('ORDERS.RATING') }}:</strong>
                      <Rating :modelValue="order.rate.rate" readonly :cancel="false" />
                    </div>
                    <button @click="startEdit" class="btn btn-outline-primary border-0" aria-label="Edit feedback">
                      <span class="mdi mdi-pencil-outline fs-5"></span>
                    </button>
                  </div>
                  <div class="mb-3">
                    <div class="p-3 border rounded-3 bg-white">
                      {{ order.rate.description || $t('REVIEWS.COMMENT_PLACEHOLDER') }}
                    </div>
                  </div>
                </div>

                <div v-else>
                  <div class="mb-3">
                    <label for="feedbackRating" class="text-muted">{{ $t('ORDERS.RATING') }}:</label>
                    <Rating id="feedbackRating" v-model="Rateform.rate" :cancel="false" />
                  </div>
                  <div class="mb-3">
                    <label for="feedbackDescription" class="text-muted">{{ $t('ORDERS.DESCRIPTION') }}:</label>
                    <Textarea
                      id="feedbackDescription"
                      v-model="Rateform.description"
                      rows="4"
                      class="form-control"
                      :maxlength="500"
                    />
                    <small class="text-muted char-counter">
                      {{ Rateform.description.length }} / 500
                    </small>
                  </div>
                  <div class="d-flex justify-content-end gap-2 mt-4">
                    <CancelIconBtn icon="mdi mdi-close" @click="cancelEdit">
                      {{ $t('GLOBAL.BACK') }}
                    </CancelIconBtn>
                    <SaveIconBtn
                      icon="mdi mdi-check"
                      @click="saveFeedback"
                      :disabled="!hasFeedbackChanged"
                    >
                      {{ $t('GLOBAL.SAVE') }}
                    </SaveIconBtn>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import MyOrdersService from "@/services/business/MyOrdersService";
import ReviewService from "@/services/business/ReviewService";
import NotFound from "@/components/common/NotFound.vue";
import notificationService from '@/services/common/NotificationService';
import EditIcon from "@/components/icons/common/EditIcon.vue";
import Select from 'primevue/select';
import OrderDetailsSkeleton from "../CommonSkeleton/OrderDetailsSkeleton.vue";

export default {
  name: "OrderDetails",
  components: { NotFound, EditIcon, Select, OrderDetailsSkeleton },
  data() {
    return {
      order: null,
      updateError: null,
      myordersservice: new MyOrdersService(this),
      reviewService: new ReviewService(this),
      isEditing: false,
      submitted:false,
      loading: false,
      newStatus: null,
      Rateform: {
        description: '',
        rate: null,
        bookingId: ''
      },
      availableStatus: [
        { name: this.$t('BOOKING.CREATED'), value: 'CREATED' },
        { name: this.$t('BOOKING.HANDLED'), value: 'HANDLED' },
        { name: this.$t('BOOKING.CANCELED'), value: 'CANCELED' },
        { name: this.$t('BOOKING.PENDING_PAYMENT'), value: 'PENDING_PAYMENT' }
      ]
      
    };
  },
  computed: {
    hasFeedback() {
      return this.order?.rate && this.order.rate.id;
    },


    hasFeedbackChanged() {
      if (!this.hasFeedback) return false;

      const currentDescription = this.order.rate.description || '';
      const currentRate = this.order.rate.rate;
      const editedDescription = this.Rateform.description || '';
      const editedRate = this.Rateform.rate;

      return (
        editedRate !== currentRate ||
        editedDescription !== currentDescription
      ) && (editedRate !== null || editedDescription !== '');
    }
  },
  methods: {
    getOrderDetail(id) {
      this.myordersservice.getOrderById(id, {
        beforeSend: () => { this.loading = true;},
        onSuccess: (data) => {
          console.log('Order loaded:', data);
          this.order = data;
          if (this.hasFeedback) {
            this.Rateform = {
              description: this.order.rate.description || '',
              rate: this.order.rate.rate,
              bookingId: id
            };
          }
        },
        onError: (error) => {
          console.error('Failed to load order:', error);
          notificationService.err,or(error.message);
        },
        onComplete: ()  => { this.loading = false }
      });
    },
   canCancel(status) {
      return status === 'CREATED' || status === 'PENDING_PAYMENT';
    },
   cancelOrder() {
    const order = this.order;
    if (!order || !this.canCancel(order.status)) {
      return;
    }
        const text = this.$t('ORDERS.CONFIRM_CANCEL');
    
    notificationService.confirm(text, {
      done: () => {
        this.myordersservice.changeStatus(order.id, "CANCELED", {
          onSuccess: (data) => {
            this.order.status = data.status;
            notificationService.success(this.$t('ORDERS.CANCELED_SUCCESS'));
          },
          onError: (error) => {
            notificationService.error(error.message);
          }
        });
      },
      cancel: () => {
        notificationService.inform(this.$t('GLOBAL.CANCEL'));
      }
    });
  },

    startEdit() {
      if (!this.hasFeedback) return;
      this.isEditing = true;
      this.Rateform = {
        rate: this.order.rate.rate,
        description: this.order.rate.description || '',
        bookingId: this.order.id
      };
    },

    saveFeedback() {
      if (!this.hasFeedback) return;

      const isValid = this.Rateform.description || this.Rateform.rate !== null;
      if (!isValid) return;

      this.reviewService.updateReview(this.order.rate.id, this.Rateform, {
        onSuccess: (data) => {
          this.order.rate = { ...this.order.rate, ...data };
          this.isEditing = false;
          notificationService.success(this.$t('REVIEWS.MODIFIED_SUCCES'));
        },
        onError: (error) => {
          notificationService.error(error.message);
        }
      });
    },


    cancelEdit() {
      this.isEditing = false;
    },


    StatusEdit() {
      this.submitted = true;
      this.newStatus = this.order.status;
    },
    

    submitStatus() {
      const isValid = this.newStatus;
       if(!isValid) return;
      this.myordersservice.changeStatus(this.order.id, this.newStatus, {
        onSuccess: (data) => {
          this.order.status = data.status;
          this.submitted = false;
          this.newStatus = this.order.status;
          notificationService.success(this.$t('ORDERS.STATUS_UPDATED'));
        },
        onError: (error) => {
          this.newStatus = this.order.status;
          this.submitted = false;
          notificationService.error(error.message);
        }
      });
    },

    statusLabel(type) {
      return this.$t(`ORDERS.${type}`);
    },

    typeTagClass(type) {
      return `tag ${type?.toLowerCase()}`;
    },

    priorityTagClass(urgent) {
      return urgent ? "tag-high" : "tag-low";
    },

    statusTagClass(status) {
      return `tag-${status?.toLowerCase()}`;
    }
  },
  created() {
    const id = this.$route.params.id;
    this.getOrderDetail(id);
  }
};
</script>

<style lang="css" scoped>
.tag {
  padding: 0.25rem 0.75rem;
  border-radius: 999px;
  font-weight: 500;
  font-size: 0.85rem;
  display: inline-block;
  margin-right: 0.5rem;
}

.tag.created {
  background-color: #e0f2ff;
  color: #0070f3;
}

.tag.handled {
  background-color: #e6ffed;
  color: #007a3d;
}

.tag.canceled {
  background-color: #ffeaea;
  color: #d32f2f;
}

.tag.pending_payment {
  background-color: #fff8e1;
  color: #ff9800;
}

.ticket-item {
  display: flex;
  background-color: #f8f9fa;
}

.ticket-left-bar {
  width: 5px;
}



.tag-high {
  background-color: #ffeaea;
  color: #d32f2f;
}

.tag-low {
  background-color: #e6ffed;
  color: #007a3d;
}

.tag-open {
  background-color: #e0f2ff;
  color: #0070f3;
}

.tag-in_progress {
  background-color: #fff8e1;
  color: #ff9800;
}

.tag-closed {
  background-color: #e6ffed;
  color: #007a3d;
}

.char-counter {
  display: block;
  text-align: right;
  margin-top: 0.25rem;
  font-size: 0.8em;
}

.ms-40 {
  margin-left: 40px;
}

.CancelIconBtn {
  background: none !important;
  border: none !important;
  color: red !important; 
}

.SaveIconBtn {
  background: none !important;
  border: none !important;
  color: green !important; 
}
</style>