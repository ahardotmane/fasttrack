import { usePlans } from "@/stores/plans";
import { mapActions, mapState } from "pinia";
import PlansService from "@/services/business/PlansService";

export default {
    data() {
        return {
            plansService: new PlansService(this)
        }
    },
    computed: {
      ...mapState(usePlans, ['plans','planDescription']),
      selectedPlansDesc(){
        if(!this.planDescription) return this.planDescription;
        return this.planDescription?.[this.$i18n.locale]??{};
      },
      plansList(){
        if(!this.selectedPlansDesc) return [];
        let out = Object.entries(this.selectedPlansDesc).map(([key, value]) => ({ code: key, ... value }));
        if(!this.plans) return out;
        return out.map(e=>({...e,plans:this.getServicesByCode(e.code)}));
      }
    },
    methods: {
        ...mapActions(usePlans, ['setPlans','setPlansDescription']),
        fetchPlans(){
            if(this.plans==null){
                this.plansService.getPlans({
                    onSuccess: (data) => {
                        this.setPlans(data);
                    },
                    onError: (error) => {},
                    onComplete: () => {},
                    beforeSend: () => {this.setPlans(null);}
                })
            }
        },
        fetchPlansDesc(){
            if(this.planDescription==null){
                this.plansService.getPlansDescription({
                    onSuccess: (data) => {
                        this.setPlansDescription(data);
                    },
                    onError: (error) => {},
                    onComplete: () => {},
                    beforeSend: () => {this.setPlansDescription(null);}
                })
            }
        },
        getServicesByAirport(airportCode) {
            if(!this.plans||!airportCode) return [];
            return this.plans.filter(plan => plan.airports.includes(airportCode?.toUpperCase()))
        },
        getServicesByCode(code) {
            if(!this.plans||!code) return [];
            return this.plans.filter(plan => plan.code===code);
        },
        getPlanDescription(code){
            return this.selectedPlansDesc?.[code]??{};
        }
    }
};