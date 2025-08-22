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
      planColors(){
        return this.planDescription?.colors??{};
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
        getPlanDescription(code){
            return {...(this.selectedPlansDesc?.[code]??{}),color:(this.planColors?.[code]??"#000")}
        }
    }
};