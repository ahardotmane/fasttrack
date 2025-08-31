<template lang="">
    <div class="overflow-x-auto">
    <table class="min-w-full divide-y divide-gray-200 border border-gray-200 rounded-lg">
      <thead class="bg-gray-100">
        <tr>
          <th class="px-4 py-2 text-left text-sm font-medium text-gray-700">{{$t('BOOKING.AIRPORTS')}}</th>
          <th class="px-4 py-2 text-left text-sm font-medium text-gray-700">{{$t('BOOKING.PRICE_FOR')}} {{$t('BOOKING.CHILD_LABEL')}}</th>
          <th class="px-4 py-2 text-left text-sm font-medium text-gray-700">{{$t('BOOKING.PRICE_FOR')}} {{$t('BOOKING.ADULT_LABEL')}}</th>
          <th class="px-4 py-2 text-left text-sm font-medium text-gray-700">{{$t('BOOKING.PRICE_FOR')}} {{$t('BOOKING.BABY_LABEL')}}</th>
        </tr>
      </thead>
      <tbody class="divide-y divide-gray-200">
        <tr v-for="item in data" :key="item.id" class="hover:bg-gray-50">
          <td class="px-4 py-2 text-sm text-gray-800">
            <ul class="flex flex-col gap-2">
              <li v-for="airport in item.airports" :key="airport" class="bg-blue-100 w-fit text-blue-800 px-2 py-1 rounded-full text-xs font-semibold whitespace-pre">
                {{ getAirportByCode(airport).name }}
              </li>
            </ul>
          </td>
          <td class="px-4 py-2 text-sm text-gray-800 text-center font-medium">{{ getTablePrice(item.priceAdult) }}</td>
          <td class="px-4 py-2 text-sm text-gray-800 text-center font-medium">{{ getTablePrice(item.priceMinor) }}</td>
          <td class="px-4 py-2 text-sm text-gray-800 text-center font-medium">{{ getTablePrice(item.priceBaby) }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
<script>
export default {
    props:{
        data:{
            required:true
        }
    },
    methods:{
        getTablePrice(price){
            if(price===0) return this.freeLabel;
            return this.getFormattedPrice(price)+(this.selectedSymbol==this.selectedCurrency?" ":"")+this.selectedSymbol;
        }
    },
    computed: {
        freeLabel(){
            return this.$t("GLOBAL.FREE");
        }
    },
}
</script>
<style lang="css" scoped>
th{
    font-weight: 900;
}
</style>