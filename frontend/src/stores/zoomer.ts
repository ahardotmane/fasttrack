import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useZoomer = defineStore('zoomer', () => {
  const zoomerData = ref(null);
  const flexibleMode = ref(false);
  const zoomerVisible = ref(false)
  const zoomerDataVideo = ref(null)
  const zoomerVisibleVideo = ref(false)

  function setZoomerData(data:any) {
    zoomerData.value=data;
  }

  function setZoomerVisibility(visible:boolean) {
    zoomerVisible.value=visible;
  }

  function setZoomerDataVideo(data:any) {
    zoomerDataVideo.value=data;
  }

  function setZoomerVisibilityVideo(visible:boolean) {
    zoomerVisibleVideo.value=visible;
  }

  return { flexibleMode,zoomerData, zoomerVisible,zoomerDataVideo,zoomerVisibleVideo,setZoomerData,setZoomerVisibility,setZoomerDataVideo,setZoomerVisibilityVideo }
})