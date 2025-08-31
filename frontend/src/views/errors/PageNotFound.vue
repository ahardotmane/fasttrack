<script setup lang="ts">
import {RouterLink} from 'vue-router';
</script>


<template >
    <div class="d-flex flex-center flex-column gap-15 h-80vh">
        <div class="svg-not-found-container">
            <NotFoundSvg />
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
    .svg-not-found-container{
        display: flex;
    }
    .svg-not-found{
        max-width:100%;
        max-height:100%;
    }
    .not-found-text {
        font-size: 3em;
        font-weight: bold;
        animation: notFoundAnimation 2s infinite;
    }

    @keyframes notFoundAnimation {
        0% {
            color: red;
        }
        33.33% {
            color: yellow;
        }
        66.66% {
            color: blue;
        }
        100% {
            color: red;
        }
    }
</style>