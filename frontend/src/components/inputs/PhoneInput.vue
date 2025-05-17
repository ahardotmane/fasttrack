<template lang="">
    <v-text-field hide-spin-buttons :rules="rulePhone" variant="outlined" v-model="phone" label="Phone number" class="phone-input" type="number">
        <template #prepend>
            <v-autocomplete v-model="code" :rules="ruleCode" class="mx-fit phone-code" hide-details variant="outlined" :items="phones" item-title="code" item-value="code">
                <template v-slot:item="{ props, item }">
                    <v-list-item v-bind="props" :title="item.raw.name">
                        <template v-slot:prepend>
                            <country-flag class="m-0 p-0 border" :country="item.raw.alpha2" size='normal'/>
                        </template>
                    </v-list-item>
                </template>
            </v-autocomplete>
        </template>
    </v-text-field>
</template>
<script>
import {PHONE_CODES} from "@/globalvars/phones";

export default {
    props:{
        modelValue: {
            type: String,
            default: null
        },
        ruleCode:{
            type:Array,
            default(){
                return [];
            }
        },
        rulePhone:{
            type:Array,
            default(){
                return [];
            }
        }
    },
    data() {
        return {
            phones:PHONE_CODES,
            phone:null,
            code:null
        }
    },
    methods: {
        clearAll(){
            this.code=null;
            this.phone=null;
        }
    },
    computed: {
        fullPhone(){
            if(!this.code&&this.phone) return this.phone.replaceAll(" ","");
            if(this.code&&!this.phone) return this.code;
            if(!this.code&&!this.phone) return null;
            return (this.code+this.phone).replaceAll(" ","");
        }

    },
    watch:{
        fullPhone(){
            this.$emit('update:modelValue', this.fullPhone);
        }
    }
}
</script>
<style lang="css" scoped>
    .phone-code{
        width:101px;
    }
</style>