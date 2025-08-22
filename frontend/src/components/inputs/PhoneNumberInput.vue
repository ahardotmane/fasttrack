<template lang="">
    <InputGroup>
        <InputGroupAddon class="w-[30%] p-0">
            <Dropdown filter :virtualScrollerOptions="{ itemSize: 40 }" :placeholder="$t('PLACEHOLDER.CODE')" type="text" class="m-0" :options="codes" optionLabel="phone_code" optionValue="phone_code" :model-value="code" @update:model-value="val=>$emit('update:code',val)">
                <template #option="slotProps">
                    <span  :class="`flag-icon flag-icon-${slotProps.option.country?.toLowerCase()} mr-2 fz-16`"></span>
                    <span>{{ slotProps.option.phone_code }}</span>
                </template>
            </Dropdown>
        </InputGroupAddon>
        <InputText :model-value="phone" @update:model-value="val=>$emit('update:phone',val)" :invalid="invalid" :placeholder="$t('PLACEHOLDER.PHONE')" class="w-full" />
    </InputGroup>
</template>
<script>
import phones from '@/data/phones';

export default {
    props:{
        invalid:{
            type:Boolean,
            default: false
        },
        code:{
            required:true
        },
        phone:{
            required:true
        }
    },
    data(){
        return{
            codes:phones
        }
    }
}
</script>
<style lang="">
    
</style>