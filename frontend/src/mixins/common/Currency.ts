import { useCurrency } from "@/stores/currency";
import { mapActions, mapState } from "pinia";
import CurrencyService from "@/services/business/CurrencyService";
import { Loading } from "element-plus/es/components/loading/src/service.mjs";

export default {
    data() {
        return {
            currencyService: new CurrencyService(this),
        }
    },
    computed: {
      ...mapState(useCurrency, ['currencies','selectedCurrency']),
      selectedSymbol(){
        if(!this.selectedCurrency) return this.selectedCurrency;
        return this.getCurrencySymbol(this.selectedCurrency);
      },
      availableCurrencies(){
<<<<<<< HEAD
        const codes = Object.keys(this.currencies);
=======
        if(!this.currencies) return [];
        const codes = Object.keys(this.currencies)
>>>>>>> 393d4e8dd00459c1ac4298195f884781459d4bc3
        codes.unshift("MAD");
        return codes.map(e=>{return {"name":this.getCurrencySymbol(e),"code":e};});
      }
    },
    methods: {
        ...mapActions(useCurrency, ['setCurrencies','setSelectedCurrency']),
        fetchCurrencies(){
            if(this.currencies==null){
                this.currencyService.getCurrencies({
                    onSuccess: (data) => {
                        this.setCurrencies(data);
                    },
                    onError: (error) => {},
                    onComplete: () => {},
                    beforeSend: () => {this.setCurrencies(null);  }
                })
            }
        },
        getCurrencySymbol(code) {
            try {
                const parts = new Intl.NumberFormat(undefined, {
                style: 'currency',
                currency: code,
                currencyDisplay: 'symbol',
                }).formatToParts(1);

                const symbolPart = parts.find(p => p.type === 'currency');
                return symbolPart?.value || code;
            } catch {
                return code;
            }
        },
        getPrice(price){
            if("MAD"===this.selectedCurrency)
                return price;
            if(!this.currencies||!this.currencies[this.selectedCurrency]) return price;
            return price*this.currencies[this.selectedCurrency];
        },
        getFormattedPrice(price){
            return this.getPrice(price)?.toLocaleString("en-US", { minimumFractionDigits: 2, maximumFractionDigits: 2 })??price;
        }
    }
};