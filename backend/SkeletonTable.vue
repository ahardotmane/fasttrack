<template>
    <div class="table mb-2">
        <div class="row">
            <div class="col-md-3">
                <Skeleton height="2rem" class="mb-2"></Skeleton>
            </div>
            <div class="col-md-3">
                <Skeleton height="2rem" class="mb-2"></Skeleton>
            </div>
            <div class="col-md-3">
                <Skeleton height="2rem" class="mb-2"></Skeleton>
            </div>
            <div class="col-md-3">
                <Skeleton height="2rem" class="mb-2"></Skeleton>
            </div>
        </div>
    </div>
    <div class="table-wrapper">
        <table class="table table-hover table-striped table-bordered">
            <thead>
                <tr>
                    <th v-for="index in nbColumn" :key="index">
                        <Skeleton></Skeleton>
                    </th>
                </tr>
            </thead>
            <tbody>
                <tr v-for="rowIndex in nbRows" :key="rowIndex">
                    <td v-for="colIndex in nbColumn" :key="colIndex">
                        <Skeleton></Skeleton>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
</template>

<script>
import Skeleton from 'primevue/skeleton'

export default {
    name: 'SkeletonTable',
    components: {
        Skeleton
    },
    props: {
        nbColumn: {
            type: Number,
            default: 5
        },
        nbRows: {
            type: Number,
            default: 3
        }
    }
}
</script>

<style scoped>
.table-wrapper {
    overflow-x: auto;
}

.table th {
    border: none;
    background-color: #f8f9fa;
}

.table td {
    border: none;
    padding: 1rem;
}
</style> 