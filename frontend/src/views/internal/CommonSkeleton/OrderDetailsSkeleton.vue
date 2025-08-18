<template>

  <div class="card mb-4 shadow-sm border">
    <div class="card-header   py-2 px-3">
      <Skeleton width="15rem" height="1.5rem"></Skeleton>
    </div>
    <div class="card-body p-3">
      <div class="row g-3">
        <div class="col-md-6">
          <Skeleton width="7rem" height="1.2rem"></Skeleton>
          <Skeleton width="10rem" height="1.2rem"></Skeleton>
          <Skeleton width="12rem" height="1.2rem"></Skeleton>
        </div>
        <div class="col-md-6">
          <Skeleton width="9rem" height="1.2rem"></Skeleton>
          <Skeleton width="15rem" height="1.2rem"></Skeleton>
          <Skeleton width="12rem" height="1.2rem"></Skeleton>
        </div>
      </div>
    </div>
  </div>

  <div class="card mb-4 shadow-sm border">
    <div class="card-header  py-2 px-3">
      <Skeleton width="15rem" height="1.5rem"></Skeleton>
    </div>
    <div class="card-body p-3">
      <div class="row g-3">
        <div class="col-md-6">
          <Skeleton width="10rem" height="1.2rem"></Skeleton>
          <Skeleton width="12rem" height="1.2rem"></Skeleton>
          <Skeleton width="10rem" height="1.2rem"></Skeleton>
          <Skeleton width="15rem" height="1.2rem"></Skeleton>
        </div>
        <div class="col-md-6">
          <Skeleton width="10rem" height="1.2rem"></Skeleton>
          <Skeleton width="10rem" height="1.2rem"></Skeleton>
          <Skeleton width="12rem" height="1.2rem"></Skeleton>
          <Skeleton width="12rem" height="1.2rem"></Skeleton>
        </div>
      </div>
    </div>
  </div>

  <div class="card mb-4 shadow-sm border">
    <div class="card-header  py-2 px-3">
      <Skeleton width="15rem" height="1.5rem"></Skeleton>
    </div>
    <div class="card-body p-0">
      <div class="table-responsive">
        <table class="table table-hover table-striped">
          <thead>
            <tr>
              <th><Skeleton width="8rem" height="1.2rem"></Skeleton></th>
              <th><Skeleton width="8rem" height="1.2rem"></Skeleton></th>
              <th><Skeleton width="12rem" height="1.2rem"></Skeleton></th>
              <th><Skeleton width="12rem" height="1.2rem"></Skeleton></th>
              <th><Skeleton width="10rem" height="1.2rem"></Skeleton></th>
              <th><Skeleton width="10rem" height="1.2rem"></Skeleton></th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="i in 2" :key="i">
              <td><Skeleton width="6rem" height="1.2rem"></Skeleton></td>
              <td><Skeleton width="6rem" height="1.2rem"></Skeleton></td>
              <td><Skeleton width="10rem" height="1.2rem"></Skeleton></td>
              <td><Skeleton width="10rem" height="1.2rem"></Skeleton></td>
              <td><Skeleton width="6rem" height="1.2rem"></Skeleton></td>
              <td><Skeleton width="6rem" height="1.2rem"></Skeleton></td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>

  <div class="row g-4">
    <!-- Tickets -->
    <div class="col-lg-8">
      <div class="card mb-4 shadow-sm border">
        <div class="card-header  py-2 px-3">
          <Skeleton width="15rem" height="1.5rem"></Skeleton>
        </div>
        <div class="card-body p-3">
          <div class="d-flex flex-column gap-3">
            <div class="p-3 border rounded">
              <Skeleton width="12rem" height="1.2rem"></Skeleton>
              <div class="d-flex flex-wrap gap-2 mt-2">
                <Skeleton width="6rem" height="1.2rem"></Skeleton>
                <Skeleton width="6rem" height="1.2rem"></Skeleton>
              </div>
              <Skeleton width="12rem" height="1.2rem"></Skeleton>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="col-lg-4">
      <div class="card mb-4 shadow-sm border">
        <div class="card-header  py-2 px-3">
          <Skeleton width="15rem" height="1.5rem"></Skeleton>
        </div>
        <div class="card-body p-3">
          <div class="d-flex align-items-center mb-2">
            <Skeleton width="6rem" height="1.2rem"></Skeleton>
            <Skeleton width="10rem" height="1.2rem"></Skeleton>
          </div>
          <div class="mb-2">
            <Skeleton width="12rem" height="1.2rem"></Skeleton>
            <Skeleton width="12rem" height="1.2rem"></Skeleton>
          </div>
          <Skeleton width="100%" height="4rem"></Skeleton>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { default as CustomCard } from 'primevue/card';
import { default as Skeleton } from 'primevue/skeleton';

export default {
  name: 'OrderDetailsSkeleton',
  components: { CustomCard, Skeleton },
};
</script>

<style scoped>
.card {
  border-radius: 0.5rem;
}

.card-header {
  border-top-left-radius: 0.5rem;
  border-top-right-radius: 0.5rem;
}

.table {
  margin-bottom: 0;
}
</style>