import { useTitle } from "@/stores/title";
import { mapActions, mapState } from "pinia";

export default {
  computed: {
      ...mapState(useTitle, ['titlePage'])
    },
    methods: {
      ...mapActions(useTitle, ['setTitle'])
    }
  };