<template>
  <div class="flex flex-col lg:flex-row w-[80%] lg:w-full 2xl:w-[90%] lg:px-[2rem] mx-auto h-fit gap-y-10 lg:gap-x-6 justify-center items-center">
    <div class="lg:w-[70%] flex flex-col gap-y-10">
      <h1 class="mx-auto mt-10 text-4xl font-bold text-gray-800">{{ $t('PRIVACY.TITLE') }}</h1>
      <h2 class="mx-auto -mt-6 font-normal text-lg text-gray-600 text-center">{{ $t('PRIVACY.DESCRIPTION') }}</h2>

      <div class="w-4/5 mx-auto bg-white p-6 rounded-lg ">
        <h3 class="text-2xl font-semibold text-gray-700 mb-4">{{ $t('PRIVACY.SECTIONS.INTRODUCTION.TITLE') }}</h3>
        <p class="text-gray-600 mb-6">{{ $t('PRIVACY.SECTIONS.INTRODUCTION.CONTENT') }}</p>

        <h3 class="text-2xl font-semibold text-gray-700 mb-4">{{ $t('PRIVACY.SECTIONS.INFORMATION_COLLECTION.TITLE') }}</h3>
        <p class="text-gray-600 mb-6">{{ $t('PRIVACY.SECTIONS.INFORMATION_COLLECTION.CONTENT') }}</p>

        <h3 class="text-2xl font-semibold text-gray-700 mb-4">{{ $t('PRIVACY.SECTIONS.INFORMATION_USE.TITLE') }}</h3>
        <p class="text-gray-600 mb-6">{{ $t('PRIVACY.SECTIONS.INFORMATION_USE.CONTENT') }}</p>

        <h3 class="text-2xl font-semibold text-gray-700 mb-4">{{ $t('PRIVACY.SECTIONS.INFORMATION_PROTECTION.TITLE') }}</h3>
        <p class="text-gray-600 mb-6">{{ $t('PRIVACY.SECTIONS.INFORMATION_PROTECTION.CONTENT') }}</p>

        <h3 class="text-2xl font-semibold text-gray-700 mb-4">{{ $t('PRIVACY.SECTIONS.CHANGES.TITLE') }}</h3>
        <p class="text-gray-600">{{ $t('PRIVACY.SECTIONS.CHANGES.CONTENT') }}</p>
      </div>
    </div>
  </div>
</template>
<script>

</script>

<style scoped>

</style>