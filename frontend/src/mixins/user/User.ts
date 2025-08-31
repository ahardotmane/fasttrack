import { useUser } from "@/stores/user";
import { mapActions, mapState } from "pinia";

export default {
  computed: {
      ...mapState(useUser, ['rights','fetchedRights','currentUsername'])
    },
    methods: {
      ...mapActions(useUser, ['setRights','fetchedRightsFinished','setCurrentUsername']),
      hasRight(right){
        if(!this.rights) return false;
        return this.rights.includes(right);
      }
    }
  };