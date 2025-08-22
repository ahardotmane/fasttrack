<template>
    <Dialog v-model:visible="visible" modal class="w-full max-w-xl">
    <div class="d-flex flex-column gap-3">
        <span class="text-center fz-16 f-bold">{{$t('BOOKING.LATE_ALERT')}}</span>
        <ContactCard hide-text/>
    </div>
  </Dialog>
</template>
<script>
import ContactCard from '@/components/home/questions/ContactCard.vue'

export default {
    components:{ContactCard},
    data() {
        return {
            visible: false
        }
    },
    methods: {
        open(){
            this.visible = true;
        }
    },
}
</script>
<style lang="">
    
</style>