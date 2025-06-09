<template>
  <div class="w-[16rem] h-[24rem] flex flex-col relative overflow-hidden group rounded-2xl cursor-pointer">
    <img
      src="/public/vip.jpg"
      class="absolute w-full h-full object-cover inset-0 group-hover:scale-110 transition-all duration-[600ms]"
    />
    <div class="z-10 bg-black/50 h-full">
      <h2 class="text-xl font-semibold mx-auto text-white z-20 mt-[15rem] ml-4">VIP Arrival</h2>
      <p class="text-white mb-2 text-justify mx-auto z-20 text-base overflow-hidden line-clamp mt-2 font-sans w-[90%]">
        You will be met at the arrival gate and assisted through the airport to the luggage area
        where you will be met by our porter who will handle the bags.
      </p>
      <outlined-btn type="primary" class="nav-btn mx-auto bg-[#1A1F71] mb-2 ml-4">Learn More</outlined-btn>
    </div>
  </div>
</template>
          
    <script>
</script>
          
      <style scoped>
.line-clamp {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2; /* Adjust this number based on how many lines you want before the ellipsis */
  text-overflow: ellipsis;
}
</style>