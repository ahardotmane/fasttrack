<template >
    <div class="d-flex no-data flex-center  flex-column gap-10">
        <v-icon style="font-size: 130px;">mdi-alert-octagon-outline</v-icon>
        <h3>{{title}}</h3>
        <p class="pre-line text-center no-data-description">{{ description }}</p>
    </div>
</template>
<script>
export default {
    props:["title","description"]
}
</script>
<style lang="css" scoped>
    .no-data {
        height: 50vh;
        width: 100%;
    }
    .no-data-description{
        max-width: 50%;
        min-width: 400px;
    }
</style>