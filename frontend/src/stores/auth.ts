import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useAuth = defineStore('auth', () => {
  const redirectionUrl = ref(null)
  function setRedirection(link:any) {
    redirectionUrl.value=link;
  }
  function getRedirection() {
    const data = redirectionUrl.value;
    redirectionUrl.value=null;
    return data;
  }

  return { redirectionUrl, setRedirection, getRedirection }
})