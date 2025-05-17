import { useLoaderOverlay } from "@/stores/overlay";
import { mapActions, mapState,mapWritableState } from "pinia";

export default {
  data(){
    return{

    }
  },
  computed: {
      ...mapState(useLoaderOverlay, ['showOverlayLoader','ctLoadingText']),
      ...mapWritableState(useLoaderOverlay, ['overlayCount']),
    },
    methods: {
      ...mapActions(useLoaderOverlay, ['show','hide','clearOverlay']),
      blockScreen(text=null):void {
        (async () => {
          await this.show(text);
        })();
      },
      releaseScreen():void {
        (async () => {
          await this.hide();
        })();
      },
      isBlocked():boolean {
        return this.showOverlayLoader;
      }
    }
  };