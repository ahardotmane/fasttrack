import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useUser = defineStore('user', () => {
  const rights = ref([])
  const currentUsername = ref(null);
  const fetchedRights = ref(false);
  function setRights(right:any) {
    rights.value=right;
  }

  function setCurrentUsername(data:any) {
    currentUsername.value=data;
  }

  function fetchedRightsFinished(){
    fetchedRights.value=true;
  }

  return { rights, fetchedRights,currentUsername, fetchedRightsFinished, setRights,setCurrentUsername }
})