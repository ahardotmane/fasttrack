<template>
  <top-image-locations />
  <div class="p-6 max-w-4xl mx-auto">
    <h1 class="text-2xl font-bold text-gray-800 mb-6">{{ $t("AIRPORT.AVAILABLE_PLACES") }}</h1>
    <div class="space-y-4">
      <ul class="grid grid-cols-3 space-y-2">
        <li v-for="airport in airportsList" :key="airport.code" class="text-sm text-gray-700">
          <span class="text-blue-600 hover:text-blue-800 cursor-pointer">
            {{ airport.city }} {{ airport.name }}
          </span>
          <span class="text-gray-500 font-medium">, {{ airport.code }}</span>
        </li>
      </ul>
    </div>
  </div>
</template>
  
  <script>
export default {
  name: 'MoroccoAirports'
}
</script>
  
<style>

</style>