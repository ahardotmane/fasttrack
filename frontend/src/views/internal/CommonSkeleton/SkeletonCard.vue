<template>
    <div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center mb-2">
        <Skeleton width="10rem" class="mb-2"></Skeleton>
        <Skeleton width="10rem" class="mb-2"></Skeleton>
    </div>
    <div class="row g-4">
            <div class="col-12 col-md-6 col-lg-4" v-for="i in nbRow">
            <CustomCard class="h-100">
                <template #title>
                    <div class="fw-bold mb-2"><Skeleton class="card-title mb-2" width="10rem"></Skeleton></div>
                </template>
                <template #content>
                    <div class="d-flex flex-column h-100">
                        <Skeleton width="100%" height="150px" class="mb-3"></Skeleton>
                        <Skeleton height="2rem" class="mb-2"></Skeleton>
                        <div class="d-flex justify-content-between align-items-center mt-auto fw-semibold">
                            <Skeleton width="5rem" class="mb-2"></Skeleton>
                            <Skeleton width="5rem" class="mb-2"></Skeleton>
                            <Skeleton width="5rem" class="mb-2"></Skeleton>
                        </div>
                    </div>
                </template>
            </CustomCard>
            </div>
    </div>
</template>

<script>
    import { default as CustomCard } from 'primevue/card';
    export default {
        name: 'SkeletonCard',
        components: { CustomCard },
        props: { 
            nbRow:{
                type: Number,
                default: 2
            }
        }
    }
</script>

<style scoped>
    .table-wrapper {
        overflow-x: auto;
    }
    .card {
    border-radius: 0.5rem;
    }
    .cards {
        max-width: 100%;
        padding: 2rem;
        font-family: sans-serif;
    }
</style> 