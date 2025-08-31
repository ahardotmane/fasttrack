<template>
  <div class="w-full px-4 md:pl-[9%] md:px-0 d-flex flex-mobile gap-5 lg:mt-5">
    <Tabs v-model:value="selectedTab" class="w-full md:w-1/2 lg:w-[70%] mx-1" scrollable>
      <TabList class="flex flex-wrap gap-2 mb-6">
        <Tab class="flex-1 min-w-0 text-sm md:text-base" :value="item.code" v-for="(item,i) in plansList" :key="i" :style="{ color: item.color }">{{item.title}}</Tab>
      </TabList>
      <TabPanels>
        <TabPanel :value="item.code" v-for="(item,i) in plansList" :key="i">
          <div class="flex flex-col lg:flex-row gap-6">
            <div class="w-full">
              <h1 class="text-xl md:text-2xl lg:text-3xl font-bold mb-4">{{item.title}}</h1>
              <h4 class="text-lg md:text-xl lg:text-xl font-bold mb-4" :style="{ color: item.color }">{{item.shortDesc}}</h4>
              <p class="text-sm md:text-base mb-6 text-gray-700 leading-relaxed">
                {{ item.desc }}
              </p>
              
              <div v-for="feature in item.features" :key="feature.title" class="transition-shadow duration-300">
                <div class="flex items-center">
                  <div class="p-3" :style="{ backgroundColor: feature.bg }">
                    <v-icon>{{feature.icon}}</v-icon>
                  </div>
                  <h3 class="text-sm">{{ feature.title }}</h3>
                </div>
              </div>
              <template v-if="item.plans?.length>0">
                <h4 class="text-lg md:text-xl lg:text-xl font-bold mb-4">{{$t('BOOKING.PRICING')}}:</h4>
                <PricingTable :data="item?.plans" />
              </template>
            </div>
            
          </div>
        </TabPanel>
      </TabPanels>
    </Tabs>
    <div class="w-full md:w-1/2 lg:w-[30%]">
      <div class="w-full mx-auto border border-gray-200 rounded-2xl h-fit p-4 md:p-6 shadow-sm bg-gray-50">
        <h1 class="text-lg md:text-xl font-semibold text-gray-800 mb-6">
          {{ $t('BOOKING.BOOK_JOURNEY') }}
        </h1>
        <CheckPriceForm />
      </div>
    </div>
  </div>
</template>
  
<script>
import CheckPriceForm from '@/components/form/CheckPriceForm.vue';
import PricingTable from '@/components/booking/PricingTable.vue'

export default {
  components:{CheckPriceForm,PricingTable},
  data() {
    return {
      selectedTab: null
    }
  },
  created() {
    const givenCode = this.$route.params.code;
    if(givenCode){
      this.selectedTab = givenCode;
    }
    else if(this.plansList?.length>0){
      this.selectedTab = this.plansList[0]?.code;
    }
  },
  watch:{
    plansList(){
      if(this.plansList?.length>0&&!this.$route.params.code){
        this.selectedTab = this.plansList[0]?.code;
      }
    }
  }
}
</script>