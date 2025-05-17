import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useRights = defineStore('rights', () => {
  const rights = ref({})
  const fetchedRights = ref(false);
  function setRights(right:any) {
    rights.value=right;
  }

  function fetchedRightsFinished(){
    fetchedRights.value=true;
  }

  return { rights, fetchedRights, fetchedRightsFinished, setRights }
})
