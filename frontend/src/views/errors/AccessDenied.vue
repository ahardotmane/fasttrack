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
            <AccessDeniedSvg />
        </div>
        <div class="not-found-text">
        <h5 v-show="showed" class="text-center access-denied-text">
            {{ $t('ERROR.ACCESS_DENIED_TEXT') }}
        </h5>
        </div>
        <router-link to="/">
            <PrimaryBtn>
                <v-icon>mdi-keyboard-backspace</v-icon>
                 {{ $t('GLOBAL.BACK') }}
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