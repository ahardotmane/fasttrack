<template>
  <div class="w-full flex flex-col">
    <div class="w-fit mx-auto md:max-w-[40%]">
      <h1 class="mt-10 font-sans font-semibold text-3xl max-md:w-[80%] max-md:mx-auto">
        {{ $t('FAST_TRACK.TITLE') }}
      </h1>
      <p class="text-gray-500 max-md:w-[80%] max-md:mx-auto">
        {{ $t('FAST_TRACK.DESCRIPTION') }}
      </p>
    </div>
    <div class="w-fit flex flex-row flex-mobile flex-wrap gap-x-10 mx-auto my-10 gap-4">
      <card-home v-for="(item,i) in plansList" :key="i"
        :badge-color="item.color"
        subtitleColor="#000000"
        :title="item.title"
        :code="item.code"
        :subtitle="item.shortDesc"
        :description="item.desc"
      />
    </div>
  </div>
</template>
      
<script>
</script>
      
  <style scoped>
</style>