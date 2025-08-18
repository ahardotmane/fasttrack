import { useAirports } from "@/stores/airports";
import { mapActions, mapState, mapWritableState } from "pinia";
import AirportsService from "@/services/business/AirportsService";

export default {
    data() {
        return {
            airportsService: new AirportsService(this)
        }
    },
    computed: {
        ...mapWritableState(useAirports, ['airports']),
        airportsList() {
            const selected = this.airports?.[this.$i18n.locale] ?? {};
            return JSON.parse(JSON.stringify(Object.keys(selected).map(code => ({
                ...selected[code],
                code
            }))));
        }
    },
    methods: {
        ...mapActions(useAirports, ['setAirports']),
        fetchAirports(){
            if(this.airports==null){
                this.airportsService.getAirports({
                    onSuccess: (data) => {
                        this.setAirports(data);
                    },
                    onError: (error) => {},
                    onComplete: () => {},
                    beforeSend: () => {this.setAirports(null);}
                })
            }
        },
        getAirportByCode(code){
            const el = this.airportsList.filter(e=>e.code==code);
            if(!(el?.length>0))
                return null;
            return el[0];
        }
    }
};