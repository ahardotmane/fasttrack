<template >
    <v-card class="h-90vh d-flex flex-center flex-column">
        <img src="@/assets/img/404.png" class="img-error"/>
        <h3 v-if="text" class="text-center">{{text}}</h3>
        <PrimaryIconBtn v-if="backRoute" class="mt-4" icon="mdi-keyboard-return" :to="{'name':backRoute}">{{$t('GLOBAL.BACK')}}</PrimaryIconBtn>
    </v-card>
</template>
<script>
export default {
    props:["text","backRoute"]
}
</script>
<style >
    
</style>