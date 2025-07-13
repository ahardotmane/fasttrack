<template>
    <OutlinedPrimaryIconBtn :icon="'mdi-airplane-cog'">
        {{ text }}
    </OutlinedPrimaryIconBtn>
</template>


<script>
export default {
  name: 'ToggleAddBtn',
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