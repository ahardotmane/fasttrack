import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useSettings = defineStore('settings', () => {
  const settings = ref(null);

  function setSettings(data:any) {
    settings.value=data;
  }

  return { settings, setSettings }
},
{
    persist: {
      storage: sessionStorage
    }
})