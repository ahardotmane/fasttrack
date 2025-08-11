<template>
  <div class="card ticket-detail modern-card p-4">
    <!-- Header -->
    <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center mb-4 gap-3">
      <div>
        <Skeleton width="16rem" height="2rem" class="mb-2" />
        <div class="d-flex flex-wrap gap-2">
          <Skeleton width="6rem" height="1.75rem" class="rounded-pill" />
          <Skeleton width="8rem" height="1.75rem" class="rounded-pill" />
          <Skeleton width="5rem" height="1.75rem" class="rounded-pill" />
        </div>
      </div>
      <div class="text-muted small d-flex flex-column align-items-md-end">
        <Skeleton width="10rem" height="1rem" class="mb-2" />
        <Skeleton width="8rem" height="1rem" />
      </div>
    </div>

    <!-- Meta + Booking -->
    <div class="row g-4 mb-4">
      <div class="col-lg-8">
        <div class="section-card p-3">
          <div class="row">
            <div class="col-sm-6 mb-3">
              <Skeleton width="7rem" height="0.9rem" class="mb-2" />
              <Skeleton width="14rem" height="1.1rem" />
            </div>
            <div class="col-sm-6 mb-3">
              <Skeleton width="9rem" height="0.9rem" class="mb-2" />
              <Skeleton width="14rem" height="1.1rem" />
            </div>
          </div>

          <div class="my-3">
            <Skeleton width="100%" height="1px" />
          </div>

          <Skeleton width="8rem" height="0.9rem" class="mb-2" />
          <div class="desc-box p-0 overflow-hidden">
            <Skeleton width="100%" height="3.25rem" />
          </div>
        </div>
      </div>

      <div class="col-lg-4">
        <div class="section-card p-3 h-100">
          <div class="d-flex justify-content-between align-items-center mb-2">
            <Skeleton width="7rem" height="0.9rem" />
            <Skeleton width="1.5rem" height="1.5rem" borderRadius="50%" />
          </div>
          <div class="small">
            <Skeleton width="70%" height="0.9rem" class="mb-2" />
            <Skeleton width="60%" height="0.9rem" class="mb-2" />
            <Skeleton width="65%" height="0.9rem" class="mb-2" />
            <Skeleton width="50%" height="0.9rem" class="mb-2" />
            <Skeleton width="55%" height="0.9rem" class="mb-2" />
            <Skeleton width="40%" height="0.9rem" />
          </div>
        </div>
      </div>
    </div>

    <!-- Attachments -->
    <div class="section-card p-3 mb-4">
      <Skeleton width="8rem" height="1rem" class="mb-3" />
      <div class="d-flex flex-wrap gap-2">
        <Skeleton v-for="i in 4" :key="'att-'+i" width="8rem" height="1.75rem" class="rounded-pill" />
      </div>
    </div>

    <!-- Comments + Post -->
    <div class="row g-4">
      <!-- Comments list -->
      <div class="col-lg-8">
        <div class="section-card p-3">
          <div class="d-flex align-items-center gap-2 mb-3">
            <Skeleton width="7rem" height="1rem" />
            <Skeleton width="2rem" height="1.5rem" class="rounded-pill" />
          </div>

          <div v-for="i in 3" :key="'cmt-'+i" class="comment-item rounded-3 p-3 mb-3">
            <div class="d-flex">
              <Skeleton shape="circle" size="3rem" class="me-3 flex-shrink-0" />
              <div class="w-100">
                <Skeleton width="12rem" height="1rem" class="mb-2" />
                <Skeleton width="8rem" height="0.85rem" class="mb-2" />
                <Skeleton width="100%" height="0.9rem" class="mb-2" />
                <Skeleton width="85%" height="0.9rem" class="mb-2" />
                <div class="d-flex flex-wrap gap-2 mt-2">
                  <Skeleton v-for="j in 2" :key="'cmt-chip-'+i+'-'+j" width="7rem" height="1.5rem" class="rounded-pill" />
                </div>
              </div>
            </div>
          </div>

          <div class="d-flex justify-content-center">
            <Skeleton width="12rem" height="2.25rem" class="rounded-pill" />
          </div>
        </div>
      </div>

      <!-- Post area -->
      <div class="col-lg-4">
        <div class="section-card p-3 d-flex flex-column gap-2">
          <Skeleton width="9rem" height="1rem" class="mb-2" />
          <Skeleton width="100%" height="6rem" class="mb-2" />
          <Skeleton width="100%" height="2.25rem" class="rounded-pill mb-2" />
          <div class="d-flex flex-wrap gap-2">
            <Skeleton v-for="k in 2" :key="'pick-'+k" width="7rem" height="1.5rem" class="rounded-pill" />
          </div>
          <div class="d-flex justify-content-end mt-2">
            <Skeleton width="7rem" height="2.25rem" class="rounded-pill" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import Skeleton from 'primevue/skeleton';

export default {
  name: 'TicketDetailSkeleton',
  components: { Skeleton }
};
</script>

<style scoped>
.card { border-radius: 14px; }
.ticket-detail {
  max-width: 100%;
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
}
.comment-item {
  background: #f9fbff;
  border: 1px solid #e8eef7;
}
</style>