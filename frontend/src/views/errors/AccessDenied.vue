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
        <div class="svg-access-denied-container">
            <img src="@/assets/img/access-denied.jpg" class="svg-access-denied"/>
        </div>
        <h5 v-show="showed" class="text-center access-denied-text">
            Oops! You don't have access to this page. Please contact support if this wasn't supposed to happen.
        </h5>
        <router-link to="/dashboard">
            <PrimaryBtn>
                <v-icon>mdi-keyboard-backspace</v-icon>
                 Go Back
            </PrimaryBtn>
        </router-link>
    </div>
</template>
<script lang="ts">
export default {
    
}
</script>
<style lang="css" scoped>
    .svg-access-denied-container{
        max-width:50%;
        display: flex;
    }
    .svg-access-denied{
        max-width:100%;
        max-height:100%;
    }
    .access-denied-text {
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