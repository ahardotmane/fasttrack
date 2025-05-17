import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useNotification = defineStore('notification', () => {
  const alertNumber = ref(0)

  return { alertNumber }
})
