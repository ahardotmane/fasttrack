import { useRights } from "@/stores/rights";
import { mapActions, mapState } from "pinia";

export default {
  computed: {
      ...mapState(useRights, ['rights','fetchedRights']),
      rightsList(){
        let toHave = [];
        for(let i in this.rights){
          if(this.rights[i]===true)
            toHave.push(i);
        }
        return toHave.concat(this.rights?.roles?this.rights.roles:[]);
      }
    },
    methods: {
      ...mapActions(useRights, ['setRights','fetchedRightsFinished'])
    }
  };