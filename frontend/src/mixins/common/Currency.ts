import { useCurrency } from "@/stores/currency";
import { mapActions, mapState } from "pinia";
import CurrencyService from "@/services/business/CurrencyService";

export default {
    data() {
        return {
            currencyService: new CurrencyService(this),
            defaultCurrency: "MAD"
        }
    },
    computed: {
      ...mapState(useCurrency, ['currencies','selectedCurrency']),
      selectedSymbol(){
        if(!this.selectedCurrency) return this.selectedCurrency;
        return this.getCurrencySymbol(this.selectedCurrency);
      },
      availableCurrencies(){
        if(!this.currencies) return [];
        const codes = Object.keys(this.currencies)
        codes.unshift(this.defaultCurrency);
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
            if(this.defaultCurrency===this.selectedCurrency)
                return price;
            if(!this.currencies||!this.currencies[this.selectedCurrency]) return price;
            return price*this.currencies[this.selectedCurrency];
        },
        getFormattedPrice(price){
            return this.getPrice(price)?.toLocaleString("en-US", { minimumFractionDigits: 2, maximumFractionDigits: 2 })??price;
        }
    }
};