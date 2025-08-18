import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useBlogs = defineStore('blogs', () => {
  const fetchedBlogs = ref(null);

  function setBlogs(data:any) {
    fetchedBlogs.value=data;
  }

  return { fetchedBlogs, setBlogs }
})