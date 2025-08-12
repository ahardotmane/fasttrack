import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useAirports = defineStore('airports', () => {
  const airports = ref(null);

  function setAirports(data){
    airports.value=data;
  }

  return { airports, setAirports }
},
{
    persist: {
      storage: sessionStorage, 
      paths: ['X85BS'] 
    }
})