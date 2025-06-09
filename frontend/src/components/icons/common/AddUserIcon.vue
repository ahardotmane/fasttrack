<template>
    <PrimaryIconBtn :icon="'mdi-account-plus'">
        {{ text }}
    </PrimaryIconBtn>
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