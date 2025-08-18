import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useCurrency = defineStore('currency', () => {
  const currencies = ref(null);
  const selectedCurrency = ref("MAD");

  function setCurrencies(data:any) {
    currencies.value=data;
  }

  function setSelectedCurrency(data){
    selectedCurrency.value=data;
  }

  return { currencies,selectedCurrency, setCurrencies,setSelectedCurrency }
},
{
    persist: {
      storage: sessionStorage, 
      paths: ['X7P3Q'] 
    }
})