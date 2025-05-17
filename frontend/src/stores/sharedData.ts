import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useSharedData = defineStore('sharedData', () => {
  const sharedData = ref(null)
  function setSharedData(data:any) {
    sharedData.value=data;
  }

  function clearSharedData(){
    sharedData.value=null;
  }

  return { sharedData, setSharedData, clearSharedData }
})