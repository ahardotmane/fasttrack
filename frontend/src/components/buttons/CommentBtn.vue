<template >
    <v-btn class="commentButton fz-16 mb-2" :class="{'has-comment':hasComment,'has-no-comment':!hasComment}">
        <span>{{text}}</span>
    </v-btn>
</template>
<script>
export default {
    props:{
        hasComment:{
            type:Boolean,
            default(){
                return false;
            }
        },
        text:{
            type:String,
            default(){
                return "Comments";
            }
        }
    }
}
</script>
<style lang="css" scoped>
    .has-comment{
        background-color:#75b09c!important;
    }
    .has-no-comment{
        background-color:white!important;
    }
</style>