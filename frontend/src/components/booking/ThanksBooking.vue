<template>
    <div class="flex flex-col lg:flex-row w-[80%] lg:w-full 2xl:w-[90%] lg:px-[2rem] mx-auto h-fit gap-y-10 lg:gap-x-6 mb-4">
        <div class="w-full flex flex-col gap-y-1">
            <div class="flex flex-col items-center mt-10">
                <VALIDATION class="w-20 h-20 mb-10 text-green-500" />
                <h1 class="text-3xl font-semibold text-center mt-5">{{ $t('Thanks.TITLE') }}</h1>
            </div>

            <el-alert :title="$t('BOOKING.WARNING_RECEIPT')" type="warning" show-icon :closable="false">
                <template #icon>
                    <Bell />
                </template>
            </el-alert>

            <div class="flex flex-col gap-2 w-full mt-10">
                <div class="w-full sm:w-[70%] md:w-[50%] lg:w-[60%] mx-auto">
                    <div class="flex justify-between py-2 border-b border-gray-200 m-3">
                        <span class="font-serif text-gray-600 text-base font-medium w-1/3">
                            <strong>{{ $t('USER.FULLNAME') }}:</strong>
                        </span>
                        <span class="font-serif text-right text-lg text-gray-500 w-2/3">{{ settings?.iban_name }}</span>
                    </div>
                    <div class="flex justify-between py-2 m-3">
                        <span class="font-serif text-gray-600 text-base font-medium w-1/3">
                            <strong>{{ $t('BOOKING.IBAN') }}:</strong>
                        </span>
                        <span class="font-serif text-right text-lg text-gray-500 w-2/3">{{ settings?.iban }}</span>
                    </div>

                    <div class="flex justify-between py-2 border-b border-gray-200 m-3">
                        <span class="font-serif text-gray-600 text-base font-medium w-1/3">
                            <strong>{{ $t('BOOKING.RIB') }}:</strong>
                        </span>
                        <span class="font-serif text-right text-lg text-gray-500 w-2/3 break-all">{{ settings?.rib }}</span>
                    </div>

                    <div class="flex justify-between py-2 m-3">
                        <span class="font-serif text-gray-600 text-base font-medium w-1/3">
                            <strong>{{ $t('ORDERS.ADDRESS') }}:</strong>
                        </span>
                        <span class="font-serif text-right text-lg text-gray-500 w-2/3">{{ settings?.address_iban }}</span>
                    </div>
                </div>
            </div>

            <div class="d-flex w-full lg:w-2/3 mx-auto flex-between gap-2 flex-mobile">
                <div class="lg:overflow-y-auto bg-gray-50 flex flex-col gap-4 w-100 rounded-lg p-6 border border-gray-200 flex-center">
                    <div class="flex w-full justify-between">
                        <span class="text-gray-600 text-base font-medium w-1/3">
                            <strong>{{ $t('BOOKING.ID') }}:</strong>
                        </span>
                        <span class="text-right text-lg">{{ id }}</span>
                    </div>
                    <div class="flex w-full justify-between">
                        <span class="text-gray-600 text-base font-medium w-1/3">
                            <strong>{{ $t('BOOKING.PRICE') }}:</strong>
                        </span>
                        <span class="text-right text-lg">{{ price }} {{defaultCurrency}}</span>
                    </div>
                </div>

                <ContactCard class="w-100" hide-text booking />
            </div>

            <button class="flex w-fit items-center gap-2 rounded-md border border-gray-300 bg-white px-6 py-3 text-sm font-medium text-gray-800 hover:bg-gray-50 hover:border-gray-400 transition-all duration-200 mt-2 shadow-sm hover:shadow-md mx-auto">
                <router-link to="/orders">
                    <span class="text-lg">{{ $t('BOOKING.SHOW_YOUR_BOOKINGS') }}</span>
                </router-link>
            </button>
        </div>
    </div>
</template>

<script>
import ContactCard from '@/components/home/questions/ContactCard.vue'
import Validation from '@//components/icons/booking/Validation.vue';
import { Bell } from '@element-plus/icons-vue';

export default {
    components: {
        "VALIDATION": Validation,
        ContactCard,
        Bell
    },
    data() {
        return {
            price:null,
            id: null
        }
    },
    created() {
        const { id, price, ...rest } = this.$route.query;

        if(!id)
        {
            this.$router.replace({name:'Home'})
            return;
        }

        this.id = id;
        this.price = price;

        this.$router.replace({ query: { ...rest } });
    }
}
</script>

