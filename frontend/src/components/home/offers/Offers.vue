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
    <div class="w-fit flex md:flex-row max-md:flex-col gap-x-10 mx-auto my-10 max-md:gap-4">
      <card-home />
      <card-home
        :package-name="$t('FAST_TRACK.GOLD_PACKAGE')"
        badge-color="#FFD700"
        subtitleColor="#000000"
        :title="$t('FAST_TRACK.VIP_SALON')"
        :subtitle="$t('FAST_TRACK.VIP_SALON_SUBTITLE')"
        :description="$t('FAST_TRACK.VIP_SALON_DESCRIPTION')"
      />
      <card-home
        :package-name="$t('FAST_TRACK.BLACK_PACKAGE')"
        subtitleColor="#172476"
        badge-color="#000000"
        :title="$t('FAST_TRACK.VIP_PRIVATE_SUITE')"
        :subtitle="$t('FAST_TRACK.VIP_PRIVATE_SUITE_SUBTITLE')"
        :description="$t('FAST_TRACK.VIP_PRIVATE_SUITE_DESCRIPTION')"
      />
    </div>
  </div>
</template>
      
<script>
</script>
      
  <style scoped>
</style>