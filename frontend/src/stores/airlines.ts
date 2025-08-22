import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useAirlines = defineStore('airlines', () => {
  const airlines = ref(null);

  function setAirlines(data){
    airlines.value=data;
  }

  return { airlines, setAirlines }
},
{
    persist: {
      storage: localStorage
    }
})