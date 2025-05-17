<template>
<div :class="{'ct-pagination-container':!hideWrapper}">
    <el-pagination background 
        @size-change="onSizeChange" 
        @current-change="onCurrentChange" 
        :current-page="model.currentPage" 
        :page-sizes="[5,10, 20, 30, 50, 100]" 
        :page-size="model.pageSize" 
        layout="prev, pager, next, sizes" 
        :total="total">
    </el-pagination>
</div>
</template>

  
<script setup>
import { defineModel } from 'vue';

const model = defineModel();


defineProps({
    total: {
        type: Number,
        required: true
    },
    hideWrapper: {
        type: Boolean,
        default: false
    }
});


const onSizeChange = (pageSize) => {
    model.value.pageSize = pageSize;
};
const onCurrentChange = (currentPage) => {
    model.value.currentPage = currentPage;
};
</script>

<style >
.ct-pagination-container {
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-top: 10px;
}
.ct-pagination-container li.is-active.number {
    background-color:  var(--ct-primary-color)!important; 
}
.ct-pagination-container .el-pager li:hover {
    color: var(--ct-primary-color)!important;
}
.ct-pagination-container .el-pagination button:hover {
    color: var(--ct-primary-color)!important;
}
.ct-pagination-container li.is-active.number:hover {
    color: #fff!important;
}
</style>
