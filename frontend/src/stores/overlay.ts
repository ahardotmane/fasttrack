import { ref } from 'vue'
import { defineStore } from 'pinia'

export const useLoaderOverlay = defineStore('overlay', () => {
  const showOverlayLoader = ref(false);
  const ctLoadingText = ref(null);
  const overlayCount = ref(0);
  async function show(text=null) {
    if(text)
      ctLoadingText.value = text;
    showOverlayLoader.value=true;
    overlayCount.value++;
  }
  async function hide() {
    ctLoadingText.value = null;
    if(overlayCount.value>0){
      overlayCount.value--;
    }
    if(overlayCount.value==0)
      showOverlayLoader.value=false;
  }
  function clearOverlay(){
    overlayCount.value=0;
    showOverlayLoader.value=false;
  }

  return { ctLoadingText,showOverlayLoader, overlayCount,show, hide,clearOverlay }
})
