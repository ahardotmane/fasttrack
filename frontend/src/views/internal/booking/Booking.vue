<template>
      <div v-if="loading" class="card bookings">
        <SkeletonTable v-if="loading" :nbColumn="5"></SkeletonTable>
      </div>
      <div v-else class="card bookings">
        <div class="table">
            <div class="row">
              <div class="col-md-6">
                <Tag :value="$t('BOOKING.AVAILABLE')+ ' ' + bookings.length" severity="secondary" class="custom-tag created"></Tag>
              </div>
            </div>
            <div class="row mt-2">
              <div class="col-md-4 mt-2">
                  <FloatLabel variant="on">
                    <IconField>
                      <InputText v-model="filters.search" class="w-100" fluid size="small" />
                      <InputIcon class="me-2">
                          <i class="mdi mdi-airplane-search"></i>
                      </InputIcon>
                    </IconField>
                    <label for="dd-research">{{$t('BOOKING.SEARCH_PLACEHOLDER')}}</label>
                  </FloatLabel>
              </div>
              <div class="col-md-3 mt-2">
                  <FloatLabel class="w-full" variant="on">
                    <Select v-model="filters.serviceType" class="w-100" size="small" inputId="dd-service" showClear :options="serviceType" optionLabel="name"></Select>
                    <label for="dd-service">{{$t('BOOKING.SERVICE_TYPE')}}</label>
                  </FloatLabel>
              </div>
              <div class="col-md-3 mt-2">
                  <FloatLabel class="w-full" variant="on">
                    <Select v-model="filters.status" class="w-100" size="small" inputId="dd-status"  showClear :options="bookingStatus" optionLabel="name"></Select>
                    <label for="dd-status">{{ $t('GLOBAL.STATUS') }}</label>
                  </FloatLabel>
              </div>
              <div class="col-md-2 mt-2">
                  <FloatLabel class="w-full" variant="on">
                    <Select v-model="filters.active" class="w-100" size="small" inputId="dd-active" :options="active" optionLabel="name"></Select>
                    <label for="dd-active">{{ $t('GLOBAL.ACTIVE') }}</label>
                  </FloatLabel>
              </div>
            </div>
        </div>
        <div class="table-wrapper">
          <table class="table table-hover table-striped table-bordered">
              <thead>
                  <tr>
                      <th>{{ $t('USER.FULLNAME') }}</th>
                      <th>{{ $t('USER.PHONE') }}</th>
                      <th>{{ $t('BOOKING.AIRPORT') }}</th>
                      <th>{{ $t('BOOKING.PRIMARY_PASSENGER')}}</th>
                      <th>{{ $t('BOOKING.PRICE')}}</th>
                      <th>{{ $t('BOOKING.CREATOR')}}</th>
                      <th>{{ $t('BOOKING.SERVICE_TYPE') }}</th>
                      <th>{{ $t('GLOBAL.STATUS') }}</th>
                      <th>{{ $t('GLOBAL.ACTION') }}</th>
                  </tr>
              </thead>
              <tbody v-if="filteredBookings.length">
                  <tr v-for="(booking, index) in paginatedBookings" :key="index">
                      <td>{{ booking.lastname + ' ' + booking.firstname }}</td>
                      <td>{{ booking.phone }}</td>
                      <td>{{ booking.airport }}</td>
                      <td>{{ booking.primaryPassenger.lastname + ' ' +  booking.primaryPassenger.firstname}}</td>
                      <td>{{ booking.plan.price }}</td>
                      <td>{{ booking.creator.lastname + ' ' +  booking.creator.firstname}}</td>
                      <td>
                          <PrimaryIconBtn :icon="booking.serviceType === 'DEPARTURE' ? 'mdi-airplane-takeoff' : ( booking.serviceType === 'ARRIVAL' ? 'mdi-airplane-landing' : 'mdi-transit-connection-horizontal') ">
                            {{ $t('BOOKING.' + booking.serviceType ) }}
                          </PrimaryIconBtn> 
                      </td>
                      <td>
                          <Tag :value="statusLabel(booking.status)" :class="statusClass(booking.status)"></Tag>
                      </td>
                      <td>
                          <div class="icons-wrapper">
                              <ActiveBtn
                                  :class="booking.active ? 'mdi-check-circle' : 'mdi-close'"
                                  :isActive="booking.active"
                                  @update:activate="desactivateActivate(index)"
                              />
                              <EditBookingBtn :size="30" @click="openEditBookingDialog(booking)" />
                              <ConsultBookingDetailBtn :size="30" @click="openConsultBookingDialog(booking)"></ConsultBookingDetailBtn>
                          </div>
                      </td>
                  </tr>
              </tbody>
              <tbody v-else>
                  <tr>
                      <td colspan="11">
                        <el-empty :description="$t('GLOBAL.NO_RECORD_FOUND')" />
                      </td>
                  </tr>
              </tbody>
          </table>
          <PaginationComponent :total="filteredBookings.length" v-model="pagination" />
        </div>
        <EditBookingDialog
            ref="dialogRefUpdate"
            :type="serviceType"
            :status="bookingStatus"
            @update="handleUpdateBooking"
        />
      </div>
      <ViewBookingDetails
        ref="dialogRef">
      </ViewBookingDetails>
</template>

<script>
import { paginateData } from "@/utils/globalFunctions.ts";
import notificationService from '@/services/common/NotificationService'
import EditBookingDialog from "../Dialog/EditBookingDialog.vue";
import BookingService from "@/services/business/BookingService";
import {$t } from "@/plugins/i18n"
import ViewBookingDetails from "../Dialog/ViewBookingDetails.vue";
import SkeletonTable from "../CommonSkeleton/SkeletonTable.vue";

export default {
  name: 'BookingTable',
  components: { EditBookingDialog, ViewBookingDetails, SkeletonTable},
  emits: ['update:activate', 'update:modify'],
  data() {
    return {
      dialogRef: null,
      dialogRefUpdate: null,
      loading: false,
      bookingStatus: [ 
       // {name : $t('GLOBAL.ALL'), value : ''},
        {name : $t('BOOKING.CREATED'), value : 'CREATED'},
        {name : $t('BOOKING.HANDLED'), value : 'HANDLED'}, 
        {name : $t('BOOKING.CANCELED'), value : 'CANCELED'},
        {name : $t('BOOKING.PENDING_PAYMENT'), value : 'PENDING_PAYMENT'}
      ],
      serviceType: [ 
        //{value : '', name : $t('GLOBAL.ALL')},
        {value : 'ARRIVAL', name : $t('BOOKING.ARRIVAL')},
        {value : 'DEPARTURE', name : $t('BOOKING.DEPARTURE')},
        {value : 'CONNECTION', name : $t('BOOKING.CONNECTION')}
      ],
      active: [
        { value : '', name : $t('GLOBAL.ALL')},
        { value : true, name : $t('GLOBAL.ACTIVE')},
        { value : false, name : $t('GLOBAL.DESACTIVE')}
      ],
      pagination: {
        currentPage: 1,
        pageSize: 5
      },
      filters: {
        search: '',
        status: null,//{ value : '', name : $t('GLOBAL.ALL')},
        active: { value : '', name : $t('GLOBAL.ALL')},
        serviceType: null,//{ value : '', name : $t('GLOBAL.ALL')}
      },
      bookingService: new BookingService(this),
      bookings: [],
    };
  },
  computed: {
    filteredBookings() {
      return this.bookings.filter(booking => {
        const match = (val, filter) => !filter || val?.toLowerCase().includes(filter.toLowerCase());
        const matchStatus = this.filters.status === null ? true : booking.status === this.filters.status?.value;
        const matchActive = this.filters.active?.value === '' ? true : booking.active === this.filters.active?.value;
        const matchServiceType = this.filters.serviceType === null ? true : booking.serviceType === this.filters.serviceType?.value;
        return (
          (
            match(booking.email, this.filters.search) || match(booking.firstname, this.filters.search) || match(booking.lastname, this.filters.search) || match(booking.airport, this.filters.search) || match(booking.phone, this.filters.search)
          )  
          && matchStatus && matchActive && matchServiceType
        );
      });
    },
    paginatedBookings() {
      return paginateData(this.filteredBookings, this.pagination.pageSize, this.pagination.currentPage);
    }
  },
  methods: {
    fetBookings(){
      this.bookingService.getBookings({
          beforeSend: () => { this.loading = true},
          onSuccess: (response) => { this.bookings = response },
          onError: (error) => {},
          onComplete: () => {this.loading = false}
      });
    },
    desactivateActivate(index) {
      const booking = this.paginatedBookings[index];
      const msg = booking.active
        ? this.$t('BOOKING.CONFIRM_DESACTIVATE_BOOKING')
        : this.$t('BOOKING.CONFIRM_ACTIVATE_BOOKING');

      notificationService.confirm(msg, {
        done: () => {
          this.bookingService.toggleActive(booking.id, !booking.active,{
              onSuccess: (data) => { this.paginatedBookings[index].active = data.active;},
              onError: (error) => { notificationService.error(error.message) }
            }
          );
        },
        cancel: () => {
          notificationService.inform(this.$t('GLOBAL.CANCEL'));
        }
      });
    },
    openEditBookingDialog(booking) {
      this.$refs.dialogRefUpdate.updateOne(booking);
    },
    openConsultBookingDialog(booking){
      this.$refs.dialogRef.consultBooking(booking);  
    },
    handleUpdateBooking({ data, id }) {
      const index = this.bookings.findIndex(booking => booking.id === id);
      this.bookings[index].lastname = data.lastname;
      this.bookings[index].firstname = data.firstname;
      this.bookings[index].email = data.email;
      this.bookings[index].serviceType = data.serviceType;
      this.bookings[index].status = data.status;
      this.bookings[index].active = data.active;
      this.bookingService.editAdminBooking(id, this.bookings[index], {
        onSuccess: (response) => {
          notificationService.success(this.$t('BOOKING.MODIFICATION_SUCCEED'));
          this.bookings[index] = {...this.bookings[index], ...response};
        },
        onError: (error) => { notificationService.error(error.message); }
      });
      this.$refs.dialogRefUpdate.hide();
    },
    statusLabel(status) {
      switch (status) {
        case 'CREATED': return this.$t('BOOKING.CREATED');
        case 'HANDLED': return this.$t('BOOKING.HANDLED');
        case 'CANCELED': return this.$t('BOOKING.CANCELED');
        case 'PENDING_PAYMENT': return this.$t('BOOKING.PENDING_PAYMENT');
        default: return status;
      }
    },
    statusSeverity(status) {
        switch (status) {
            case 'CREATED': return 'info';
            case 'HANDLED': return 'success';
            case 'CANCELED': return 'danger';
            default: return 'warning';
        }
    },
    statusClass(status) {
        return {
            CREATED: 'custom-tag created',
            HANDLED: 'custom-tag handled',
            CANCELED: 'custom-tag canceled',
            PENDING_PAYMENT: 'custom-tag pending-payment'
        }[status];
    }
  },
  created(){
    this.fetBookings();
  }
}
</script>

<style scoped>

.bookings {
  max-width: 100%;
  padding: 1rem;
  font-family: sans-serif;
}

.actions {
  margin-bottom: 1rem;
  display: flex;
  justify-content: flex-end;
}

.icons-wrapper {
  display: flex;
  align-items: flex-start;
}

.custom-tag {
  padding: 0.25rem 0.75rem;
  border-radius: 999px;
  font-weight: 500;
  font-size: 0.85rem;
  font-weight: bold;
  display: inline-block;
}

.custom-tag.created {
  background-color: #e0f2ff;
  color: #0070f3;
}

.custom-tag.handled {
  background-color: #e6ffed;
  color: #007a3d;
}

.custom-tag.canceled {
  background-color: #ffeaea;
  color: #d32f2f;
}

.custom-tag.pending-payment {
  background-color: #fff3cd;
  color: #856404;
}

</style>
