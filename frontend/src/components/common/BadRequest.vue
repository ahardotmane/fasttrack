<template >
    <v-card class="h-90vh d-flex flex-center flex-column">
        <img src="@/assets/img/error-400.jpg" class="img-error"/>
        <h3 v-if="text" class="text-center">{{text}}</h3>
    </v-card>
</template>
<script>
export default {
    props:["text"]
}
</script>
<style >
    
</style>