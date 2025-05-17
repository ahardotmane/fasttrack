<script setup>
    const props = defineProps({link:Object});
</script>
<template>
    <router-link :to="link.path" class="side-bar-link d-flex flex-aligned">
        <component v-if="link.svg" :is="link.svg" class="side-bar-icon" />
        <v-icon v-else class="side-bar-icon" :icon="(link.icon)"></v-icon>
        <el-tooltip :disabled="!link.tooltip" :content="link.tooltip" placement="right" effect="dark" :show-after="100">
            <div class="side-bar-title">{{ link.title }}</div>
        </el-tooltip>
    </router-link>
</template>
