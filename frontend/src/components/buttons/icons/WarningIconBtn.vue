<template>
  <GlobalIconBtn v-bind="$props" class="icon-warning">
    <slot></slot>
  </GlobalIconBtn>
</template>

<script lang="ts">
export default {
  props: {
    icon: {
      type: String,
      required: true
    },
    iconOnly: {
      type: Boolean,
      default() {
        return false
      }
    },
    iconSize: {
      type: String,
      default() {
        return '22px'
      }
    }
  }
}
</script>

<style lang="css" scoped>
.icon-warning {
  background-color: rgb(219 195 65);
  color: black;
  font-size: 12px;
}
</style>
