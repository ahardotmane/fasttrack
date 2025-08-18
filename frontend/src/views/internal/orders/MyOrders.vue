<template>
  <div v-if="Loading" class="card order">
        <SkeletonTable v-if="Loading" :nbColumn="5"></SkeletonTable>
      </div>
   <div v-else class="card order">
    <div class="table-wrapper">
      <div class="col-md-6" style="margin-bottom: 1rem">
        <Tag :value="$t('ORDERS.AVAILABLE') + ' ' + orders.length" severity="secondary" class="custom-tag created"></Tag>
      </div>
      <table class="table table-hover table-striped table-bordered">
        <thead v-if="paginatedOrders.length">
          <tr>
            <th>{{ $t("ORDERS.ORDER") }}</th>
            <th>{{ $t("ORDERS.AIRPORT") }}</th>
            <th>{{ $t("ORDERS.DATE") }}</th>
            <th>{{ $t("ORDERS.PRICE") }}</th>
            <th>{{ $t('BOOKING.CREATOR')}}</th>
            <th>{{ $t("ORDERS.STATUT") }}</th>
            <th>{{ $t("ORDERS.ACTIONS") }}</th>
          </tr>
        </thead>
        <thead v-else></thead>
        <tbody v-if="paginatedOrders.length">
          <tr v-for="(order, index) in paginatedOrders" :key="index">
            <td>{{ order.id }}</td>
            <td>{{ order.airport }}</td>
            <td>{{ formatDate(order.primaryPassenger.date) }}</td>
            <td>
              {{ order.plan && order.plan.price ? order.plan.price.toFixed(2) : '-' }}
            </td>
            <td>{{ order.creator.lastName + ' ' +  order.creator.firstName}}</td>
            <td>
              <Tag
                :value="statusLabel(order.status)"
                :class="statusClass(order.status)"
              />
            </td>
            <td>
              <div class="action-btns">

                <ConsultBookingDetailBtn :size="30" :order="order" @click="getDetail(order.id)"></ConsultBookingDetailBtn>

                <ActiveBtn
                  v-if="canCancel(order.status)"
                  class="mdi-close"
                  :isActive="true"
                  @update:activate="cancelOrder(index)"
                />
                <EditPaymentBtn
                  v-if="order.status === 'PENDING_PAYMENT'"
                  :size="30"
                  @click="pendingPaymentAlert(order)"
                />
              </div>
            </td>
          </tr>
        </tbody>
        <tbody v-else>
          <tr>
            <td colspan="7">
              <el-empty :description="$t('GLOBAL.EMPTY')" />
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <PaginationComponent :total="orders.length" v-model="pagination" />
  </div>
</template>

<script>
import MyOrdersService from "@/services/business/MyOrdersService";
import { paginateData } from "@/utils/globalFunctions.ts";
import notificationService from '@/services/common/NotificationService';
import {$t } from "@/plugins/i18n"
import SkeletonTable from "../CommonSkeleton/SkeletonTable.vue";


export default {
  name: "MyOrdersTable",
  components: {
    SkeletonTable
  },
  data() {
    return {
      myOrdersService: new MyOrdersService(this),
      Loading: false,
      orders: [],
      pagination: {
        currentPage: 1,
        pageSize: 5
      }
    };
  },

  computed: {
    paginatedOrders() {
      return paginateData(this.orders, this.pagination.pageSize, this.pagination.currentPage);
    }
  },
  methods: {
    fetchOrders() {
      this.myOrdersService.getPublicOrder({
        beforeSend: () => { this.Loading = true},
        onSuccess: (data) => {
          this.orders = data;
        },
        onError: (error) => {
          console.error('Error fetching public orders:', error);
        },
        onComplete: () => {this.Loading = false}
      });
    },
    getDetail(orderId) {
      this.$router.push({ name: 'OrderDetails', params: { id: orderId } });
    },
    statusLabel(status) {
      return this.$t(`ORDERS.${status}`)

    },
    statusClass(status) {
     return `custom-tag ${status?.toLowerCase()}`;

    },
    
    canCancel(status) {
      return status === 'CREATED' || status === 'PENDING_PAYMENT';
    },
    cancelOrder(index) {
      const order = this.paginatedOrders[index];
      if (!this.canCancel(order.status)) return;
      const text = this.$t('ORDERS.CONFIRM_CANCEL');
      notificationService.confirm(text, {
        done: () => {
          this.myOrdersService.changeStatus(order.id, "CANCELED", {
            onSuccess: (data) => { 

              this.paginatedOrders[index].status = data.status;
             
            },
            onError: (error) => { 
              notificationService.error(error.message) ;

            }
          });
        },
        cancel: () => {
          notificationService.inform(this.$t('GLOBAL.CANCEL'));
        }
      });
    },
    pendingPaymentAlert(order) {
      alert(this.$t('PENDING_PAYMENT_ALERT'));
    }
  },
  created() {
    this.fetchOrders();
  }
};
</script>

<style scoped>
.order {
  max-width: 100%;
  padding: 1rem;
  font-family: sans-serif;
}
.custom-tag {
  padding: 0.25rem 0.75rem;
  border-radius: 999px;
  font-weight: 500;
  font-size: 0.85rem;
  font-weight: bold;
  display: inline-block;
  margin-right: 0.5rem;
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
.custom-tag.pending_payment {
  background-color: #fff8e1;
  color: #ff9800;
}
.action-btns {
  display: flex;
  justify-content: flex-start;
  align-items: center;
  gap: 0.5rem;
}
</style>