<template>
  <PrimaryIconBtn
    :icon="'mdi-eye-off'"
    @click="confirmToggle"
    :aria-pressed="isHidden"
  >
    <!--<span>{{ isHidden ? $t('REVIEWS.UNHIDE') : $t('REVIEWS.HIDE') }}</span>-->
  </PrimaryIconBtn>
</template>

<script>

export default {
  name: 'ToggleHideBtn',
  props: {
    isHidden: {
      type: Boolean,
      default: false,
    },
    iconSize: {
      type: String,
      default: '1.2em',
    },
    iconColor: {
      type: String,
      default: 'currentColor',
    },
  },
  methods: {
    confirmToggle() {
      this.$emit('update:isHidden', !this.isHidden);
    },
  },
};
</script>