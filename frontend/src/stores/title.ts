import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useTitle = defineStore('title', () => {
  const titlePage = ref("")
  function setTitle(titleToReplace:any) {
    titlePage.value=titleToReplace;
  }

  return { titlePage, setTitle }
})
