import { useOldData } from "@/stores/old-data";
import { mapActions, mapState } from "pinia";

export default {
    computed: {
        ...mapState(useOldData, ['oldData'])
    },
    methods: {
        ...mapActions(useOldData, ['setOldData'])
    }
};