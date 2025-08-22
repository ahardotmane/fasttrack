<template>
  <div class="currency-container">
    <div class="currency-row">
      <div v-for="n in 4" :key="n" class="currency-card quarter-width">
        <CustomCard class="stat-card">
          <template #content>
            <div class="d-flex justify-content-between align-items-start">
              <div class="stat-content">
                <div>
                  <Skeleton class="card-title text-muted mb-2" width="10rem" />
                  <Skeleton width="5rem" class="stat-value mb-1" />
                  <Skeleton height=".5rem" class="stat-detail mb-0" />
                </div>
              </div>
              <div class="stat-icon">
                <Skeleton size="3rem" class="mr-2" />
              </div>
            </div>
          </template>
        </CustomCard>
      </div>
    </div>
  </div>
</template>

<script>
import { default as CustomCard } from 'primevue/card'
import Skeleton from 'primevue/skeleton'

export default {
  name: "CurrencySkeleton",
  components: {
    CustomCard,
    Skeleton
  }
}
</script>

<style scoped>

.currency-row {
  width: 100%;
  display: flex;
  flex-direction: row;
  gap: 2rem;
}
.currency-card.quarter-width {
  width: 0;
  flex: 1 1 0;
  min-width: 0;
  display: flex;
}
@media (max-width: 1200px) {
  .currency-row {
    flex-direction: row;
    gap: 1.5rem;
  }
  .currency-card.quarter-width {
    flex: 1 1 0;
  }
}
@media (max-width: 768px) {
  .currency-row {
    flex-direction: column;
    gap: 1rem;
  }
  .currency-card.quarter-width {
    width: 100%;
    flex: unset;
  }
}
.stat-card {
  border: none;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
  background: white;
  width: 100%;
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
  color: #212121;
}
.stat-detail {
  font-size: 0.875rem;
  line-height: 1.4;
}
.mr-2 {
  margin-right: 0.5rem;
}
.stat-content {
  flex: 1;
}
@media (max-width: 1200px) {
  .currency-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 1.5rem;
  }
}
@media (max-width: 768px) {
  .currency-grid {
    grid-template-columns: 1fr;
    gap: 1rem;
  }
  .currency-container {
    padding: 1rem 0;
  }
  .stat-value {
    font-size: 1.5rem;
  }
  .stat-icon {
    width: 40px;
    height: 40px;
  }
}
</style>
