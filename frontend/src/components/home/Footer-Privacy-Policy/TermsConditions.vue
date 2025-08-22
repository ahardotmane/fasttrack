<template>
  <div class="flex flex-col lg:flex-row w-[80%] lg:w-full 2xl:w-[90%] lg:px-[2rem] mx-auto h-fit gap-y-10 lg:gap-x-6 justify-center items-center">
    <div class="lg:w-[70%] flex flex-col gap-y-10">
      <h1 class="mx-auto mt-10 text-4xl font-bold text-gray-800">
        {{ $t('TERMS.TITLE') }}
      </h1>
      <h2 class="mx-auto -mt-6 font-normal text-lg text-gray-600 text-center">
        {{ $t('TERMS.CONTENT') }}
      </h2>
      
      <div class="w-4/5 mx-auto bg-white p-6 rounded-lg">
        <p class="text-gray-600 mb-6">
          {{ $t('TERMS.SECTIONS.PAR1.CONTENT') }}
        </p>
        <p class="text-gray-600 mb-6">
          {{ $t('TERMS.SECTIONS.PAR2.CONTENT') }}
        </p>
        <p class="text-gray-600 mb-6">
          {{ $t('TERMS.SECTIONS.PAR3.CONTENT') }}
        </p>
        <p class="text-gray-600 mb-6">
          {{ $t('TERMS.SECTIONS.PAR4.CONTENT') }}
        </p>
        <p class="text-gray-600">
          {{ $t('TERMS.SECTIONS.PAR5.CONTENT') }}
        </p>
      </div>
    </div>
  </div>
</template>
<script>
</script>
