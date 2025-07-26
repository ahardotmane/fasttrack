<template>
  <top-image-locations />
  <div class="p-6 max-w-4xl mx-auto">
    <popular-places-list />
    <h1 class="text-2xl font-bold text-gray-800 mb-6">{{ $t("AIRPORT.POPULAR_PLACES") }}</h1>

    <div class="space-y-4">
      <div class="flex items-center space-x-2">
        <span class="text-lg">🇲🇦</span>
        <h2 class="text-lg font-semibold text-gray-800">{{ $t("AIRPORT.MOROCCO") }}</h2>
      </div>

      <ul class="grid grid-cols-3 space-y-2">
        <li v-for="airport in airports" :key="airport.code" class="text-sm text-gray-700">
          <span class="text-blue-600 hover:text-blue-800 cursor-pointer">
            {{ airport.city }} {{ $t(`AIRPORT.AIRPORTNAMES.${airport.code}`) }}
          </span>
          <span class="text-gray-500 font-medium">, {{ airport.code }}</span>
        </li>
      </ul>
    </div>
  </div>
</template>
  
  <script>
export default {
  name: 'MoroccoAirports',
  data() {
    return {
      airports: [
        {
          name: 'Mohammed V International Airport',
          code: 'CMN',
          city: 'Casablanca'
        },
        {
          name: 'Marrakech Menara Airport',
          code: 'RAK',
          city: 'Marrakech'
        },
        {
          name: 'Agadir-Al Massira Airport',
          code: 'AGA',
          city: 'Agadir'
        },
        {
          name: 'Fès-Saïs Airport',
          code: 'FEZ',
          city: 'Fès'
        },
        {
          name: 'Rabat-Salé Airport',
          code: 'RBA',
          city: 'Rabat'
        },
        {
          name: 'Tangier Ibn Battouta Airport',
          code: 'TNG',
          city: 'Tangier'
        },
        {
          name: 'Nador International Airport',
          code: 'NDR',
          city: 'Nador'
        },
        {
          name: 'Ouarzazate Airport',
          code: 'OZZ',
          city: 'Ouarzazate'
        },
        {
          name: 'Oujda Angads Airport',
          code: 'OUD',
          city: 'Oujda'
        },
        {
          name: 'Essaouira Mogador Airport',
          code: 'ESU',
          city: 'Essaouira'
        },
        {
          name: 'Laâyoune Hassan I Airport',
          code: 'EUN',
          city: 'Laâyoune'
        },
        {
          name: 'Dakhla Airport',
          code: 'VIL',
          city: 'Dakhla'
        },
        {
          name: 'Al Hoceima Cherif Al Idrissi Airport',
          code: 'AHU',
          city: 'Al Hoceima'
        },
        {
          name: 'Errachidia Moulay Ali Cherif Airport',
          code: 'ERH',
          city: 'Errachidia'
        },
        {
          name: 'Tetuan Sania Ramel Airport',
          code: 'TTU',
          city: 'Tetuan'
        }
      ]
    }
  }
}
</script>
  
  <style>
/* Add any custom styles here if needed */
</style>