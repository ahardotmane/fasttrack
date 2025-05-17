<template lang="">
    <el-popover v-model:visible="visible" placement="bottom" trigger="click" width="auto">
        <template #reference>
            <v-combobox :model-value="modelValue" :error="error" :rules="rules" class="w-100 h-100 ct-date-input" hide-details variant="outlined" :multiple="false" placeholder="Select date" readonly>
                <template #prepend-inner>
                    <v-icon>mdi-calendar</v-icon>
                </template>
            </v-combobox>
        </template>
        <v-date-picker :readonly="readonly" :model-value="valueData" @update:modelValue="data=>{$emit('update:modelValue',parseDate(data));visible=false;}" :multiple="false" no-title scrollable>
        </v-date-picker>
    </el-popover>
</template>
<script>

export default {
    props:{
        modelValue:{
            type:String
        },
        readonly: {
            type: Boolean,
            default: false
        },
        rules:{
            type:Array,
            required:false
        },
        error: {
            type: Boolean,
            default: false
        },
    },
    data() {
        return {
            visible:false
        }
    },
    methods: {
        parseDate(date) {
            if (!date) return null

            const [month, day, year] = [date.getMonth()+1,date.getDate(),date.getFullYear()]
            return `${month}/${day}/${year}`
        }
    },
    computed: {
        valueData(){
            if(!this.modelValue) return null;
            return new Date(this.modelValue);
        }
    },
}
</script>
<style lang="css" scoped>
.ct-date-input{
    min-width: 150px;
}
</style>