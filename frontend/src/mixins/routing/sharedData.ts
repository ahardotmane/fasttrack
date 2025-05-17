import { useSharedData } from "@/stores/sharedData";
import { mapActions, mapState } from "pinia";

export default {
  computed: {
      ...mapState(useSharedData, ['sharedData'])
    },
    methods: {
      ...mapActions(useSharedData, ['setSharedData','clearSharedData']),
      hasSharedData(key){
        if(this.sharedData&&this.sharedData[key]){
            return true;
        }
        return false;
      }
    }
  };