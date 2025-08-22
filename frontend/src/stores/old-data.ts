import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useOldData = defineStore('oldData', () => {
  const oldData = ref(null);

  function setOldData(data){
    oldData.value=data;
  }

  return { oldData, setOldData }
},
{
    persist: {
      storage: sessionStorage
    }
})