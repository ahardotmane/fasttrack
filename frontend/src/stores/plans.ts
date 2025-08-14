import { ref } from 'vue'
import { defineStore } from 'pinia'

export const usePlans = defineStore('plans', () => {
  const plans = ref(null);
  const planDescription = ref(null);

  function setPlans(data:any) {
    plans.value=data;
  }

  function setPlansDescription(data){
    planDescription.value=data;
  }

  return { plans,planDescription, setPlans,setPlansDescription }
})