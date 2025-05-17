<script setup lang="ts">
import {RouterLink} from 'vue-router';
import { ref, onMounted } from 'vue'

const showed = ref(false);

onMounted(() => {
  showed.value=true;
})
</script>


<template >
    <div class="d-flex flex-center flex-column gap-15 h-80vh">
        <div class="svg-server-down-container">
            <img src="@/assets/img/server-down.png" class="svg-server-down"/>
        </div>
        <h5 v-show="showed" class="text-center server-down-text">
            Something went wrong with application, can you please contact IT service.
        </h5>
    </div>
</template>
<script lang="ts">
export default {
    
}
</script>
<style lang="css" scoped>
    .svg-server-down-container{
        max-width:50%;
        display: flex;
    }
    .svg-server-down{
        max-width:100%;
        max-height:100%;
    }
    .server-down-text {
        font-size: 2em;
        opacity: 0;
        animation: fadeIn 3s forwards;
    }

    @keyframes fadeIn {
        0% {
            opacity: 0;
        }
        100% {
            opacity: 1;
        }
    }
    </style>