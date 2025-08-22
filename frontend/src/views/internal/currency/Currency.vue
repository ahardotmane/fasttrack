<template>
  <CurrencySkeleton v-if="!currencies" />
  <div v-else class="grid grid-cols-1 md:grid-cols-3 gap-4">
    <div v-for="(value, code) in currencies" :key="code">
      <CustomCard class="stat-card">
        <template #content>
          <div class="d-flex justify-content-between align-items-start">
            <div class="stat-content">
              <h6 class="card-title text-muted mb-2">
                {{ $t('CURRENCY.EXCHANGE_VALUE') }}
              </h6>
              <small class="currency-name text-muted">
                1 {{ code }}
              </small>
              <h3 class="stat-value mb-1">
                
              <span class="amount">{{ (1 / value).toFixed(3) }}</span>
              <span class="currency">DH</span>

              </h3>
            </div>
            <div class="stat-icon">
              <span style="font-size: 26px;">
                {{ getCurrencySymbol(code) }}
              </span>
            </div>
          </div>
        </template>
      </CustomCard>
    </div>
  </div>
</template>


<script>
import { default as CustomCard } from 'primevue/card'
import CurrencySkeleton from '../CommonSkeleton/CurrencySkeleton.vue'

export default {
  name: "Currency",

  components: {
    CustomCard, CurrencySkeleton
  }


};
</script>

<style scoped>
.currency-col {
  margin-bottom: 1rem;
}
.stat-card {
  border: none;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
  background: white;
  animation: fadeInUp 0.6s ease-out;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px solid #0050b8;
  margin-left: 1rem;
  transition: background 0.2s, color 0.2s;
}

.stat-icon span {
  font-size: 1.75rem;
  color: black;
  transition: color 0.2s;
}

.stat-icon:hover {
  background: #0050b8;
  color: white;
}

.stat-icon:hover span {
  color: white;
}

.stat-value {
  font-size: 1.75rem;
  font-weight: 700;
  color: #212121;
}

.card-title {
  font-size: 0.875rem;
  font-weight: 500;
  color: #6c757d;
  margin-bottom: 0.5rem;
}

.stat-content {
  flex: 1;
}


.currency {
  margin-left: 4px;
  font-size: 1.3rem;
  color: gray;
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

@media (max-width: 768px) {
  .currency-row {
    display: flex;
    flex-wrap: wrap;
    margin-left: 0;
    margin-right: 0;
  }
  .currency-col {
    flex: 1 1 100%;
    max-width: 100%;
    padding-left: 0;
    padding-right: 0;
    margin-bottom: 1rem;
  }
}
</style>
