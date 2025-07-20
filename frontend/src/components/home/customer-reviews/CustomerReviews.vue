      
<template>
  <div class="w-full flex flex-col mt-10">
    <div class="mx-auto md:w-[40%] max-md:w-[80%] flex">
      <h1 class="font-sans font-semibold text-3xl mx-auto">{{ $t('REVIEWS.OPINION_CLIENT') }}</h1>
    </div>
    <div class="w-fit flex flex-row gap-x-10 mx-auto my-10">
      <p
        class="my-auto cursor-pointer md:ml-auto max-md:ml-[1rem] text-5xl text-[#D4AF37] hover:opacity-75"
      >
        &lt;
      </p>
      <review-card />
      <p
        class="my-auto cursor-pointer md:ml-4 max-md:mr-4 text-5xl text-[#D4AF37] hover:opacity-75"
      >
        &gt;
      </p>
    </div>
  </div>
</template>

<script>
</script>
        
    <style scoped>
</style>