<template>
  <template v-if="isTruncated && !expanded">
     {{ truncatedText }}<a @click.prevent="expanded = true" class="pointer"> ...</a>
  </template>
  <template v-else>
      {{ text }}
      <a v-if="text.length > limit" href="#" @click.prevent="expanded = false" class="pointer"> {{ showLessText }}</a>
    </template>
</template>

<script>
export default {
  name: 'ReadMore',
  props: {
    text: {
      type: String,
      required: true
    },
    limit: {
      type: Number,
      default: 100
    },
    ellipsis: {
      type: Boolean,
      default: true
    },
    showLessText: {
      type: String,
      default: 'Show less'
    }
  },
  data() {
    return {
      expanded: false
    };
  },
  computed: {
    isTruncated() {
      return this.text.length > this.limit;
    },
    truncatedText() {
      return this.text.slice(0, this.limit);
    }
  }
};
</script>

<style>
.pointer {
  cursor: pointer;
}
</style>