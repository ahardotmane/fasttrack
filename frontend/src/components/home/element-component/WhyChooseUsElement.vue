<template>
    <div class="reason-element">
        <div class="reason-top">
            <div class="reason-icon-1 d-flex flex-center">
                <div class="reason-icon">
                    <v-icon>{{reason.icon}}</v-icon>
                </div>
            </div>
        </div>
        <div class="reason-description">{{ reason.description }}</div>
    </div>
    
</template>

<script setup>
    
    defineProps({reason: Object});
</script>

<style lang="css" scoped>
    .reason-top {
        position: relative;
        padding: 10px 0;
    }
    .reason-element {
        display: flex;
        align-items: center;
        flex-direction: column;
        border-radius: 14px;
        padding: 15px 20px;
        flex: 1;
        min-width: 300px;
    }
    .reason-icon-1 {
        background: #f9faff;
        width: 70px;
        height: 70px;
        border-radius: 20px;
        border: 1px solid #EEEEEE;
    }
    .reason-icon {
        width: 40px;
        height: 40px;
        background: var(--fs-primary-color);
        border-radius: 13px;
        display: flex;
        align-items: center;
        justify-content: center;
        color: #fff;
        font-size: 18px;
    }
    .reason-description {
        flex: 1;
        font-size: 14px;
        margin-top: 5px;
        color: #616161;
        text-align: center;
    }
    
</style>