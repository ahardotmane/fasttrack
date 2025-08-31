<template>
  <div class="w-[16rem] h-[24rem] flex flex-col relative overflow-hidden group rounded-2xl cursor-pointer">
    <img
      :src="imageSrc"
      class="absolute w-full h-full object-cover inset-0 group-hover:scale-110 transition-all duration-[600ms]"
    />
    <div class="z-10 bg-black/50 h-full">
      <h2 class="text-xl font-semibold mx-auto text-white z-20 mt-[15rem] ml-4">{{ title }}</h2>
      <p class="text-white mb-2 text-justify mx-auto z-20 text-base overflow-hidden line-clamp-2 mt-2 font-sans w-[90%]">
        {{ description }}
      </p>
      <outlined-btn @click="$router.push('/services')" type="primary" class="white mx-auto bg-[#1A1F71] mb-2 ml-4">{{ buttonText }}</outlined-btn>
    </div>
  </div>
</template>

<script>
export default {
  name: 'WhyFeatures',
  props: {
    title: {
      type: String,
      required: true
    },
    description: {
      type: String,
      required: true
    },
    buttonText: {
      type: String,
      required: true
    },
    imageSrc: {
      type: String,
      required: true
    }
  }
}
</script>

<style scoped>
.line-clamp {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2; /* Adjust this number based on how many lines you want before the ellipsis */
  text-overflow: ellipsis;
}
</style>