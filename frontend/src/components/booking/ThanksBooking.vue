<template>
    <div class="flex flex-col lg:flex-row w-[80%] lg:w-full 2xl:w-[90%] lg:px-[2rem] mx-auto h-fit gap-y-10 lg:gap-x-6">
        <div class="lg:w-[70%] lg:mr-[32%] flex flex-col gap-y-10">
            <div class="flex flex-col items-center mt-10">
                <VALIDATION class="w-20 h-20 mb-10 text-green-500" />
                <h1 class="text-3xl font-semibold text-center mt-5">{{ $t('Thanks.TITLE') }}</h1>
            </div>

            <ContactCard class="lg:fixed lg:right-4 lg:top-4 lg:w-[30%] lg:my-[6rem]" />

            <div class="flex flex-col gap-2 w-full mt-10">
                <div class="w-full sm:w-[70%] md:w-[50%] lg:w-[60%] mx-auto">
                 <div class="flex justify-between py-2 border-b border-gray-200 m-3">
                    <span class="font-serif text-gray-600 text-base font-medium w-1/3">
                      <strong>{{ $t('USER.FULLNAME') }}:</strong>
                    </span>
                    <span class="font-serif text-right text-lg text-gray-500 w-2/3">{{ settings.lastname + ' ' + settings.firstname }}</span>
                 </div>

                 <div class="flex justify-between py-2 m-3">
                  <span class="font-serif text-gray-600 text-base font-medium w-1/3">
                    <strong>{{ $t('BOOKING.IBAN') }}:</strong>
                  </span>
                  <span class="font-serif text-right text-lg text-gray-500 w-2/3">{{ settings.iban }}</span>
                 </div>

                 <div class="flex justify-between py-2 border-b border-gray-200 m-3">
                   <span class="font-serif text-gray-600 text-base font-medium w-1/3">
                    <strong>{{ $t('BOOKING.RIB') }}:</strong>
                   </span>
                     <span class="font-serif text-right text-lg text-gray-500 w-2/3 break-all">{{ settings.rib }}</span>
                 </div>

                 <div class="flex justify-between py-2 m-3">
                   <span class="font-serif text-gray-600 text-base font-medium w-1/3">
        <strong>{{ $t('ORDERS.ADDRESS') }}:</strong>
                     </span>
    <span class="font-serif text-right text-lg text-gray-500 w-2/3">{{ settings?.address }}</span>
                  </div>

                    

                </div>
            </div>
            <div class="w-full sm:w-[70%] md:w-[50%] lg:w-[60%] mx-auto mt-6">
                <div class="text-yellow-700 px-4 py-3 rounded-lg text-base">
                * {{ $t('BOOKING.WARNING_RECEIPT')  }}
            </div>
            </div>
            <button class="flex w-fit items-center gap-2 rounded-md border border-gray-300 bg-white px-6 py-3 text-sm font-medium text-gray-800 hover:bg-gray-50 hover:border-gray-400 transition-all duration-200 mt-6 shadow-sm hover:shadow-md mx-auto">
                <router-link to="/orders">
                <span class="text-lg">{{ $t('BOOKING.SHOW_BOOKINGS') }}</span>
                </router-link>
            </button>
        </div>
    </div>
</template>

<script>
import ContactCard from '@/components/home/questions/ContactCard.vue'
import Validation from '@//components/icons/booking/Validation.vue';

export default {
    components: {
        "VALIDATION": Validation
    }
}
</script>

