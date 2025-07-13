<template>
  <div class="relative group cursor-pointer md:h-[20rem] md:w-[60rem] max-md:w-[90%] bg-[#f1f2f6] rounded-2xl p-3 flex flex-col">
    <div class="flex flex-row">
      <v-icon color="#4169E1">mdi-star</v-icon>
      <v-icon color="#4169E1">mdi-star</v-icon>
      <v-icon color="#4169E1">mdi-star</v-icon>
      <v-icon color="#4169E1">mdi-star</v-icon>
      <v-icon color="#4169E1">mdi-star</v-icon>
      <v-icon class="ml-auto mr-2 -rotate-45 right-0 group-hover:text-[#4169E1]">mdi-arrow-right</v-icon>
    </div>
    <h3 class="text-2xl mx-auto mt-4 text-gray-600">FastTrack Gold Meet & Greet</h3>
    <p class="text-base overflow-hidden max-h-[62%] line-clamp mt-2 text-justify font-sans">
      SkyVIP Services are exceptional!! We were in France and realized that we had very little time
      to catch our return flight connection. We called SkyVIP and in no time at all, they had a
      greeter ready to meet us at CDG airport. He met us at our arrival gate and quickly got us
      through CDG airport to the waiting area for our departure flight to Boston Logan airport. I
      highly recommend SkyVIP to everyone! Outstanding, professional service!! 
    </p>
    <h3 class="text-lg font-sans font-semibold mt-1 mx-auto">Abdelilah AYACHE</h3>
    <p class="text-gray-400 mt-auto mb-2">16 May 2025</p>
  </div>
</template>
    
<script>
</script>
    
<style scoped>
.line-clamp {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 6; /* Adjust this number based on how many lines you want before the ellipsis */
  text-overflow: ellipsis;
}
</style>