import { useAirlines } from "@/stores/airlines";
import { mapActions, mapState, mapWritableState } from "pinia";
import AirlinesService from "@/services/business/AirlinesService";

export default {
    data() {
        return {
            airlinesService: new AirlinesService()
        }
    },
    computed: {
        ...mapWritableState(useAirlines, ['airlines']),
        availableAirlines(){
            let out:any[] = [];
            if(this.airlines) 
                out = [...this.airlines];
            out.push({
                name:"Other",
                countryCode: "",
                IATA: "",
                slug: "",
                imageUrl: null
            })
            return out;
        }
    },
    methods: {
        ...mapActions(useAirlines, ['setAirlines']),
        fetchAirlines(){
            if(this.airlines==null){
                this.airlinesService.getAirlines({
                    onSuccess: (data) => {
                        this.setAirlines(data??null)
                    },
                    onError: (error) => {},
                    onComplete: () => {},
                    beforeSend: () => {this.setAirlines(null);}
                },1000,0)
            }
        }
    }
};