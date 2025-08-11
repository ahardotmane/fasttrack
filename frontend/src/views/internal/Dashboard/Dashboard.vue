<template>
  <div class="dashboard-container">
    <div v-if="loading">
      <DashboardSkeleton></DashboardSkeleton>
    </div>
    <div v-else>
      <div class="row g-3 mb-4">
        <div class="col-xl-3 col-lg-6 col-md-6 col-sm-12 d-flex">
          <CustomCard class="stat-card w-100">
            <template #content>
              <div class="d-flex justify-content-between align-items-start">
                <div class="stat-content">
                  <h6 class="card-title text-muted mb-2">{{ $t('DASHBOARD.TOTAL_BOOKINGS') }}</h6>
                  <h3 class="stat-value mb-1">{{ totalBookings }}</h3>
                  <p class="stat-detail mb-0">
                    <span class="text-info fw-bold me-1">{{ pendingPaymentCount }}</span>
                    <span class="text-muted"> {{ $t('DASHBOARD.PENDING_PAYMENTS') }}</span>
                  </p>
                </div>
                <div class="stat-icon bookings-icon">
                  <i class="mdi mdi-calendar-blank-outline"></i>
                </div>
              </div>
            </template>
          </CustomCard>
        </div>

        <div class="col-xl-3 col-lg-6 col-md-6 col-sm-12">
          <CustomCard class="stat-card">
            <template #content>
              <div class="d-flex justify-content-between align-items-start">
                <div class="stat-content">
                  <h6 class="card-title text-muted mb-2">{{ $t('DASHBOARD.TOTAL_TICKETS') }}</h6>
                  <h3 class="stat-value mb-1">{{ totalTickets }}</h3>
                  <p class="stat-detail mb-0">
                    <span class="text-warning fw-bold me-1">{{ openTicketsCount }}</span>
                    <span class="text-muted">{{ $t('DASHBOARD.OPEN_TICKETS') }}</span>
                  </p>
                </div>
                <div class="stat-icon tickets-icon">
                  <i class="mdi mdi-ticket-outline"></i>
                </div>
              </div>
            </template>
          </CustomCard>
        </div>

        <div class="col-xl-3 col-lg-6 col-md-6 col-sm-12">
          <CustomCard class="stat-card">
            <template #content>
              <div class="d-flex justify-content-between align-items-start">
                <div class="stat-content">
                  <h6 class="card-title text-muted mb-2">{{ $t('DASHBOARD.TOTAL_USERS') }}</h6>
                  <h3 class="stat-value mb-1">{{ totalUsers }}</h3>
                  <p class="stat-detail mb-0">
                    <span class="text-success fw-bold me-1">{{ activeUsersCount }}</span>
                    <span class="text-muted">{{ $t('DASHBOARD.ACTIVE_USERT_COUNT') }}</span>
                  </p>
                </div>
                <div class="stat-icon users-icon">
                  <i class="mdi mdi-account-group"></i>
                </div>
              </div>
            </template>
          </CustomCard>
        </div>

        <div class="col-xl-3 col-lg-6 col-md-6 col-sm-12">
          <CustomCard class="stat-card">
            <template #content>
              <div class="d-flex justify-content-between align-items-start">
                <div class="stat-content">
                  <h6 class="card-title text-muted mb-2">{{ $t('DASHBOARD.MONTHLY_ACTIVITY') }}</h6>
                  <h3 class="stat-value mb-1">{{ totalMonthlyActivity }}</h3>
                  <p class="stat-detail mb-0  w-100">
                    <span class="text-primary fw-bold me-1">{{ currentMonthActivity }}</span>
                    <span class="text-muted">{{ $t('DASHBOARD.CURRENT_MONTH_ACTIVITY') }}</span>
                  </p>
                </div>
                <div class="stat-icon activity-icon">
                  <i class="mdi mdi-chart-line-stacked"></i>
                </div>
              </div>
            </template>
          </CustomCard>
        </div>
      </div>

      <div class="row g-3">
        <div class="col-xl-6 col-lg-6 col-md-12">
          <CustomCard>
            <template #header>
              <div class="d-flex align-items-center">
                <i class="pi pi-calendar me-2"></i>
                <h5 class="card-title mb-0">{{ $t('DASHBOARD.BOOKINGS_CHART_TITLE') }}</h5>
              </div>
            </template>
            <template #content>
              <div ref="bookingChart" class="chart-container"></div>
            </template>
          </CustomCard>
        </div>
        <div class="col-xl-6 col-lg-6 col-md-12">
          <CustomCard>
            <template #header>
              <div class="d-flex align-items-center">
                <i class="pi pi-ticket me-2"></i>
                <h5 class="card-title mb-0">{{ $t('DASHBOARD.TICKETS_CHART_TITLE') }}</h5>
              </div>
            </template>
            <template #content>
              <div ref="ticketChart" class="chart-container"></div>
            </template>
          </CustomCard>
        </div>
      <!--
        <div class="col-xl-6 col-lg-6 col-md-12">
          <CustomCard>
            <template #header>
              <div class="d-flex align-items-center">
                <i class="pi pi-users me-2"></i>
                <h5 class="card-title mb-0">{{ $t('DASHBOARD.USERS_CHART_TITLE') }}</h5>
              </div>
            </template>
            <template #content>
              <div ref="userChart" class="chart-container"></div>
            </template>
          </CustomCard>
        </div>
      -->
        <div class="col-xl-6 col-lg-6 col-md-12">
          <CustomCard>
            <template #header>
              <div class="d-flex align-items-center">
                <i class="pi pi-chart-bar me-2"></i>
                <h5 class="card-title mb-0">{{ $t('DASHBOARD.MONTHLY_ACTIVITY_CHART_TITLE') }}</h5>
              </div>
            </template>
            <template #content>
              <div ref="monthlyChart" class="chart-container"></div>
            </template>
          </CustomCard>
        </div>

        <div class="col-xl-6 col-lg-6 col-md-12">
          <CustomCard>
            <template #header>
              <div class="d-flex align-items-center">
                <i class="pi pi-chart-bar me-2"></i>
                <h5 class="card-title mb-0">{{ $t('DASHBOARD.PLANS_CHART_TITLE') }}</h5>
              </div>
            </template>
            <template #content>
              <div ref="plansChart" class="chart-container"></div>
            </template>
          </CustomCard>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { default as CustomCard } from 'primevue/card'
import DashboardService from '@/services/business/DashboardService'
import { getMonthLabel } from '@/utils/globalFunctions'
import DashboardSkeleton from '../CommonSkeleton/DashboardSkeleton.vue'
import { $t } from '@primevue/themes'

export default {
  name: 'DashboardStats',
  components: {
    CustomCard, DashboardSkeleton
  },
  data() {
    return {
      dashboardData: {
        statuses: {},
        year: {},
        users: {},
        tickets: {},
        plans: {}
      },
      loading: false,
      bookingChart: null,
      ticketChart: null,
      //userChart: null,
      monthlyChart: null,
      plansChart: null,
      orient: null,
      dashboardService: new DashboardService(this)
    }
  },
  computed: {
    totalBookings() {
      return Object.values(this.dashboardData.statuses).reduce((sum, status) => sum + status.value, 0);
    },
    totalTickets() {
      return Object.values(this.dashboardData.tickets).reduce((sum, ticket) => sum + ticket.value, 0);
    },
    totalUsers() {
      return Object.values(this.dashboardData.users).reduce((sum, count) => sum + count, 0);
    },
    totalMonthlyActivity() {
      return Object.values(this.dashboardData.year).reduce((sum, value) => sum + value, 0);
    },
    pendingPaymentCount() {
      return this.dashboardData.statuses.PENDING_PAYMENT?.value || 0;
    },
    openTicketsCount() {
      return this.dashboardData.tickets.OPEN?.value || 0;
    },
    activeUsersCount() {
      return this.dashboardData.users.Active || 0;
    },
    inactiveUsersCount() {
      return this.dashboardData.users.Inactive || 0;
    },
    currentMonthActivity() {
      const currentMonth = new Date().toLocaleString('en-US', { month: 'long' }).toUpperCase();
      return this.dashboardData.year[currentMonth] || 0;
    },
    bookingChartData() {
      return Object.entries(this.dashboardData.statuses).map(([key, status]) => ({
        name: status.label,
        value: status.value
      })).filter(item => item.value > 0);
    },
    ticketChartData() {
      return Object.entries(this.dashboardData.tickets).map(([key, ticket]) => ({
        name: ticket.label,
        value: ticket.value
      })).filter(item => item.value > 0);
    },/*
    userChartData() {
      return Object.entries(this.dashboardData.users).map(([key, value]) => ({
        name: key,
        value: value
      }));
    },*/
    plansChartData() {
      return Object.entries(this.dashboardData.plans).map(([key, value]) => ({
          name: key,
          value: value
      }));
    },
    monthlyChartData() {
      const monthOrder = ['JANUARY', 'FEBRUARY', 'MARCH', 'APRIL', 'MAY', 'JUNE', 
                         'JULY', 'AUGUST', 'SEPTEMBER', 'OCTOBER', 'NOVEMBER', 'DECEMBER'];
      return monthOrder.map(month => ({
        month: getMonthLabel(month),
        value: this.dashboardData.year[month] || 0
      }));
    }
  },
  methods: {
    fetchDashboardData() {
      this.dashboardService.getStatistics({
        beforeSend: () => {
          this.loading = true;
        },
        onSuccess: (data) => {
          this.dashboardData = data;
          this.$nextTick(() => {
            this.initCharts();
          });
          this.loading = false;
        },
        onError: (error) => {this.loading = false;},
        onComplete: () => {
          this.loading = false;
        }
      });
    },
    initBookingChart() {
      if (this.bookingChart) {
        this.bookingChart.dispose();
      }
      
      this.bookingChart = echarts.init(this.$refs.bookingChart);
      
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left',
          textStyle: {
            fontSize: 12
          }
        },
        series: [
          {
            name: 'Booking Statuses',
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: false,
            itemStyle: {
              borderRadius: 10,
              borderColor: '#fff',
              borderWidth: 2
            },
            label: {
              show: false,
              position: 'center'
            },
            emphasis: {
              label: {
                show: true,
                fontSize: '18',
                fontWeight: 'bold'
              }
            },
            labelLine: {
              show: false
            },
            data: this.bookingChartData
          }
        ],
        color: ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272']
      };
      
      this.bookingChart.setOption(option);
    },
    initTicketChart() {
      if (this.ticketChart) {
        this.ticketChart.dispose();
      }
      
      this.ticketChart = echarts.init(this.$refs.ticketChart);
      
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left',
          textStyle: {
            fontSize: 12
          }
        },
        series: [
          {
            name: 'Ticket Statuses',
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: false,
            itemStyle: {
              borderRadius: 10,
              borderColor: '#fff',
              borderWidth: 2
            },
            label: {
              show: false,
              position: 'center'
            },
            emphasis: {
              label: {
                show: true,
                fontSize: '18',
                fontWeight: 'bold'
              }
            },
            labelLine: {
              show: false
            },
            data: this.ticketChartData
          }
        ],
        color: ['#ff7875', '#ffc53d', '#73d13d', '#40a9ff', '#b37feb', '#ff85c0']
      };
      
      this.ticketChart.setOption(option);
    },/*
    initUserChart() {
      if (this.userChart) {
        this.userChart.dispose();
      }
      
      this.userChart = echarts.init(this.$refs.userChart);
      
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c}'
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: this.userChartData.map(item => item.name),
          axisTick: {
            alignWithLabel: true
          }
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: 'Users',
            type: 'bar',
            barWidth: '60%',
            data: this.userChartData.map(item => ({
              value: item.value,
              itemStyle: {
                color: item.name === 'Active' ? '#52c41a' : '#ff4d4f'
              }
            }))
          }
        ]
      };
      
      this.userChart.setOption(option);
    },*/
    initPlansChart() {
      if (this.plansChart) {
        this.plansChart.dispose();
      }

      this.plansChart = echarts.init(this.$refs.plansChart);

      const categories = this.plansChartData.map(d => d.name).filter(n => n != null);;

      const getColor = (name) => {
        if (name === 'Meet & Greet Service' || name === 'Service d’Accueil VIP') return '#ff7875';
        if (name === 'Airport Lounge Access' || name === 'Accès au Salon d’Aéroport') return '#73d13d';
        return '#ffc53d';
      };
      const valueByName = new Map(this.plansChartData.map(d => [d.name, d.value]));
      const series = categories.map((name) => ({
        name,
        type: 'bar',
        stack: 'one',
        barWidth: '50%',
        itemStyle: { color: getColor(name) },
        data: categories.map(cat => (cat === name ? (valueByName.get(name) || 0) : 0))
      }));

      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c}'
        },
        legend: {
          type: 'scroll',  
          orient: this.orient, 
          top: 0, 
          data: categories,
          itemWidth: 14,
          itemHeight: 10
        },
        grid: {
          top: 64,        
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: categories,
          axisLabel: { show: false },
        },
        yAxis: { type: 'value' },
        series
      };

      this.plansChart.setOption(option);
    },
    initMonthlyChart() {
      if (this.monthlyChart) {
        this.monthlyChart.dispose();
      }
      
      this.monthlyChart = echarts.init(this.$refs.monthlyChart);
      
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c}'
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: this.monthlyChartData.map(item => item.month)
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: 'Activity',
            type: 'line',
            stack: 'Total',
            data: this.monthlyChartData.map(item => item.value),
            smooth: true,
            lineStyle: {
              width: 3,
              color: '#1890ff'
            },
            areaStyle: {
              color: {
                type: 'linear',
                x: 0,
                y: 0,
                x2: 0,
                y2: 1,
                colorStops: [
                  { offset: 0, color: 'rgba(24, 144, 255, 0.3)' },
                  { offset: 1, color: 'rgba(24, 144, 255, 0.1)' }
                ]
              }
            }
          }
        ]
      };
      
      this.monthlyChart.setOption(option);
    },
    initCharts() {
      this.$nextTick(() => {
        this.initBookingChart();
        this.initTicketChart();
        //this.initUserChart();
        this.initMonthlyChart();
        this.initPlansChart();
      });
    },
    updateCharts() {
      if (this.bookingChart) this.initBookingChart();
      if (this.ticketChart) this.initTicketChart();
      //if (this.userChart) this.initUserChart();
      if (this.monthlyChart) this.initMonthlyChart();
      if (this.plansChart) this.initPlansChart();
    },
    isMobile(){
      this.orient = window.innerWidth <= 768 ? 'vertical' : 'horizontal';
    }
  },
  mounted() {
    this.isMobile();
    this.fetchDashboardData();
  },
  updated() {
    if (!this.loading && !this.error) {
      this.updateCharts();
    }
  },
  beforeUnmount() {
    this.isMobile();
    if (this.bookingChart) this.bookingChart.dispose();
    if (this.ticketChart) this.ticketChart.dispose();
    //if (this.userChart) this.userChart.dispose();
    if (this.monthlyChart) this.monthlyChart.dispose();
    if(this.plansChart) this.plansChart.dispose();
  }
}
</script>

<style scoped>
.dashboard-container {
  background-color: #f8f9fa;
  padding: 1.5rem;
  min-height: 100vh;
}

.stat-card {
  border: none;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
  background: white;
  height: 100%;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
}

.stat-content {
  flex: 1;
}

.card-title {
  font-size: 0.875rem;
  font-weight: 500;
  color: #6c757d;
  margin-bottom: 0.5rem;
}

.stat-value {
  font-size: 2rem;
  font-weight: 700;
  color: #212529;
  line-height: 1.2;
  margin-bottom: 0.25rem;
}

.stat-detail {
  font-size: 0.875rem;
  line-height: 1.4;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-left: 1rem;
}

.stat-icon i {
  font-size: 1.25rem;
  color: white;
}

.bookings-icon {
  background-color: #e3f2fd;
}

.bookings-icon i {
  color: #1976d2;
}

.tickets-icon {
  background-color: #fff3e0;
}

.tickets-icon i {
  color: #f57c00;
}

.users-icon {
  background-color: #e0f2f1;
}

.users-icon i {
  color: #00796b;
}

.activity-icon {
  background-color: #f3e5f5;
}

.activity-icon i {
  color: #7b1fa2;
}

.chart-container {
  height: 300px;
  width: 100%;
}

:deep(.p-card) {
  border: none;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  background: white;
}

:deep(.p-card .p-card-body) {
  padding: 1.5rem;
}

:deep(.p-card .p-card-header) {
  background-color: #f8f9fa;
  border-bottom: 1px solid #dee2e6;
  border-radius: 12px 12px 0 0;
  padding: 1rem 1.5rem;
}

@media (max-width: 768px) {
  .dashboard-container {
    padding: 1rem;
  }
  
  .stat-value {
    font-size: 1.75rem;
  }
  
  .stat-icon {
    width: 40px;
    height: 40px;
  }
  
  .stat-icon i {
    font-size: 1rem;
  }
  
  .chart-container {
    height: 250px;
  }
}

.stat-card {
  animation: fadeInUp 0.6s ease-out;
}

.stat-card:nth-child(1) { animation-delay: 0.1s; }
.stat-card:nth-child(2) { animation-delay: 0.2s; }
.stat-card:nth-child(3) { animation-delay: 0.3s; }
.stat-card:nth-child(4) { animation-delay: 0.4s; }

@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style> 