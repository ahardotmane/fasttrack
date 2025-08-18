<template>
  <v-btn
    :size="size"
    class="ct-btn btn-edit-payment"
    @click="$emit('click')"
    role="button"
    aria-label="Edit payment"
  >
    <span class="mdi mdi-cash-edit"></span>
  </v-btn>
</template>

<script lang="ts">
export default {
  name: 'EditPaymentBtn',
  props: {
    size: {
      type: String,
      default: 'small'
    }
  },
  emits: ['click']
};
</script>

<style scoped>

</style>