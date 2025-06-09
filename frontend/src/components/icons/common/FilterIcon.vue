<template>
    <OutlinedPrimaryIconBtn :icon="'mdi-filter'">
        {{ text }}
    </OutlinedPrimaryIconBtn>
</template>


<script>
export default {
  name: 'ToggleFilterBtn',
  props: {
    iconSize: {
      type: String,
      default: '1.2em',
    },
    iconColor: {
      type: String,
      default: 'currentColor',
    },
    text:{
        type: String,
        default: ''
    }
  }
};
</script>