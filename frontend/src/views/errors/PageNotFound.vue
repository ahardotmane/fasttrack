<script setup lang="ts">
import {RouterLink} from 'vue-router';
</script>

<template>
    <div class="d-flex flex-center flex-column gap-15 h-80vh">
        <div class="svg-not-found-container">
            <NotFoundSvg />
        </div>
        
        <!-- 404 Text -->
        <div class="not-found-text">
            404 - {{ $t('ERROR.NOT_FOUND') }}
        </div>t

        <router-link to="/">
            <PrimaryBtn>
                <v-icon>mdi-keyboard-backspace</v-icon>
                 {{ $t('GLOBAL.BACK') }}
            </PrimaryBtn>
        </router-link>
    </div>
</template>

<script lang="ts">
export default {}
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
        color: #333;
    }

    @keyframes notFoundAnimation {
        0% { opacity: 1; }
        50% { opacity: 0.5; }
        100% { opacity: 1; }
    }
</style>
