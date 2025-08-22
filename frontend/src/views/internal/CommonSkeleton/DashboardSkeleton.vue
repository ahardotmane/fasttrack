<template>
    <div class="row g-3 mb-4">
        <div class="col-xl-3 col-lg-6 col-md-6 col-sm-12">
            <CustomCard class="stat-card">
                <template #content>
                    <div class="d-flex justify-content-between align-items-start">
                        <div class="stat-content">
                            <div>
                                <Skeleton class="card-title text-muted mb-2" width="10rem"></Skeleton>
                                <Skeleton width="5rem" class="stat-value mb-1"></Skeleton>
                                <Skeleton height=".5rem" class="stat-detail mb-0"></Skeleton>
                            </div>
                        </div>
                        <div class="stat-icon">
                            <Skeleton size="3rem" class="mr-2"></Skeleton>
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
                            <div>
                                <Skeleton class="card-title text-muted mb-2" width="10rem"></Skeleton>
                                <Skeleton width="5rem" class="stat-value mb-1"></Skeleton>
                                <Skeleton height=".5rem" class="stat-detail mb-0"></Skeleton>
                            </div>
                        </div>
                        <div class="stat-icon">
                            <Skeleton size="3rem" class="mr-2"></Skeleton>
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
                            <div>
                                <Skeleton class="card-title text-muted mb-2" width="10rem"></Skeleton>
                                <Skeleton width="5rem" class="stat-value mb-1"></Skeleton>
                                <Skeleton height=".5rem" class="stat-detail mb-0"></Skeleton>
                            </div>
                        </div>
                        <div class="stat-icon">
                            <Skeleton size="3rem" class="mr-2"></Skeleton>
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
                            <div>
                                <Skeleton class="card-title text-muted mb-2" width="10rem"></Skeleton>
                                <Skeleton width="5rem" class="stat-value mb-1"></Skeleton>
                                <Skeleton height=".5rem" class="stat-detail mb-0"></Skeleton>
                            </div>
                        </div>
                        <div class="stat-icon">
                            <Skeleton size="3rem" class="mr-2"></Skeleton>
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
                        <Skeleton size="2rem" class="me-2"></Skeleton>
                        <Skeleton class="card-title mb-2" width="10rem"></Skeleton>
                    </div>
                </template>
                <template #content>
                    <div class="d-flex justify-content-center align-items-center">
                        <Skeleton shape="circle" size="7rem"></Skeleton>
                    </div>
                </template>
            </CustomCard>
        </div>
        <div class="col-xl-6 col-lg-6 col-md-12">
            <CustomCard>
                <template #header>
                    <div class="d-flex align-items-center">
                        <Skeleton size="2rem" class="me-2"></Skeleton>
                        <Skeleton class="card-title mb-2" width="10rem"></Skeleton>
                    </div>
                </template>
                <template #content>
                    <div class="d-flex justify-content-center align-items-center">
                        <Skeleton shape="circle" size="7rem"></Skeleton>
                    </div>
                </template>
            </CustomCard>
        </div>
    </div>
</template>

<script>
import { default as CustomCard } from 'primevue/card'
export default {
    name: 'DashboardSkeleton',
    components: {
        CustomCard
    },
}
</script>

<style>
    
.stat-card {
  border: none;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s ease, box-shadow 0.2s ease;
  background: white;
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

@media (max-width: 768px) {
  .stat-icon {
    width: 40px;
    height: 40px;
  }
}

</style>