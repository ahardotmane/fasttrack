<template>
    <div class="bg-light rounded-4 p-4">
      <div class="row g-4">
        <div class="col-12 col-lg-8">
          <Skeleton width="100%" height="2rem" class="form-control mb-3"></Skeleton>
          <div class="mb-3">
            <Skeleton width="100%" height="200px" borderRadius="16px" class="w-full"></Skeleton>
          </div>
          <Skeleton width="100%" height="180px" borderRadius="16px" class="mb-3"></Skeleton>
        </div>
        <div class="col-12 col-lg-4">
            <CustomCard style="margin-bottom: 1rem;">
                <template #title>
                    <Skeleton width="10rem" class="mb-2"></Skeleton>
                </template>
                <template #content>
                    <Skeleton height="2rem" class="mb-2"></Skeleton>
                    <div>
                      <span v-for="i in 2" class="d-inline-block mb-2 me-1">
                        <Skeleton width="6rem" height="2rem"></Skeleton>
                      </span>                 
                    </div>
                </template>
            </CustomCard>
            <CustomCard>
                <template #title>
                  <Skeleton width="10rem" class="mb-2"></Skeleton>
                </template>
                <template #content>
                  <Skeleton height="2rem" class="mb-2"></Skeleton>
                  <Skeleton width="100%" height="6rem" class="mb-2"></Skeleton>
                </template>
            </CustomCard>
        </div>
      </div>
      <div class="d-flex flex-column flex-md-row justify-content-end gap-2 mt-3">
        <Skeleton width="4rem" height="2rem"></Skeleton>
        <Skeleton width="4rem" height="2rem"></Skeleton>
      </div>
    </div>
</template>


<script>
    import { default as CustomCard } from 'primevue/card';
    export default {
        name: 'BlogDetailsSkeleton',
        components: { CustomCard },
    }
</script>