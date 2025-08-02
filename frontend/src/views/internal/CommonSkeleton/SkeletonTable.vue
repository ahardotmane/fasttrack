<template>
    <div class="mb-2">
        <Skeleton height="2rem" width="20rem" class="mb-2"></Skeleton>
    </div>
    <div class="table-wrapper">
        <table class="table table-hover table-striped table-bordered">
            <thead>
                <tr>
                    <th v-for="index in nbColumn" :key="index"><Skeleton></Skeleton></th>
                </tr>
            </thead>
            <tbody>
                <tr v-for="rowIndex in nbColumn" :key="rowIndex">
                    <td v-for="colIndex in nbColumn" :key="colIndex">
                        <Skeleton></Skeleton>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
</template>

<script>
    export default {
        name: 'SkeletonTable',
        props: { 
            nbColumn:{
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

    .table th {
        border: none;
        background-color: #f8f9fa;
    }

    .table td {
        border: none;
        padding: 1rem;
    }
</style> 