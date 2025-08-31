<template lang="">
    <div class="booking-form" :class="{'linear-form':linear}">
        <div class="form-inputs-row">
            <div class="input-group-first">
            <span class="p-input-icon-left">
                <dropdown :invalid="errors.selectedAirport" @focus="clearError('selectedAirport')"
                v-model="form.selectedAirport"
                :options="airportsList"
                optionLabel="name"
                :placeholder="$t('BOOKING.AIRPORT')"
                class="dropdown-first bg-white border-left" />
            </span>
            </div>

            <div class="input-group-middle">
            <dropdown
                v-model="form.selectedServiceType" @focus="clearError('selectedServiceType')"
                :options="serviceTypes" :invalid="errors.selectedServiceType"
                optionLabel="name"
                :placeholder="$t('BOOKING.SERVICE_TYPE')"
                class="dropdown-middle bg-white no-border">
                <template #value="slotProps">
                    <div v-if="slotProps.value" class="flex align-items-center gap-1">
                        <component :is="getServiceTypeIcon(slotProps.value?.code)" />
                        <div>{{ $t(slotProps.value?.name) }}</div>
                    </div>
                    <span v-else>
                        {{ slotProps.placeholder }}
                    </span>
                </template>
                <template #option="slotProps">
                    <div class="flex align-items-center gap-2">
                        <component :is="getServiceTypeIcon(slotProps?.option?.code)" />
                        <div>{{ $t(slotProps.option?.name) }}</div>
                    </div>
                </template>
            </dropdown>
            </div>

            <div class="input-group-middle ">
            <Calendar :invalid="errors.serviceDate" @focus="clearError('serviceDate')"
                v-model="form.serviceDate" showIcon iconDisplay="input" :minDate="new Date()"
                :placeholder="$t('VIP.SERVICE_DATE')"
                class="calendar-middle no-border" />
            </div>

            <div class="input-group-middle">
            <div class="passenger-selector bg-white" :class="{'border-1':!linear,'no-border':linear}">
                <button
                type="button"
                class="passenger-btn w-full"
                @click="togglePassengerDropdown">
                    <i class="pi pi-users"></i>
                    <span>
                        {{ totalPassenger }} {{ $t('BOOKING.PASSENGER'+(totalPassenger > 1 ? 'S' : '')) }}
                    </span>
                </button>
                <div v-if="showPassengerDropdown" class="passenger-dropdown">
                    <div class="passenger-type">
                        <div class="passenger-label">
                        <div>{{ $t('BOOKING.ADULT') }}</div>
                        <div class="passenger-sublabel">{{ $t('VIP.ADULT_DESCRIPTION')
                            }}</div>
                        </div>
                        <div class="passenger-controls">
                        <button
                            class="counter-btn"
                            :disabled="form.passengerCount <= 1"
                            @click="decrementPassengers">
                            <span class="custom-icon">−</span>
                        </button>
                        <span class="passenger-count">{{ form.passengerCount }}</span>
                        <button class="counter-btn" @click="incrementPassengers">
                            <span class="custom-icon">+</span>
                        </button>
                        </div>
                    </div>
                    <div class="passenger-type">
                        <div class="passenger-label">
                        <div>{{ $t('BOOKING.CHILD') }}</div>
                        <div class="passenger-sublabel">{{ $t('VIP.CHILD_DESCRIPTION')
                            }}</div>
                        </div>
                        <div class="passenger-controls">
                        <button
                            class="counter-btn"
                            :disabled="form.childrenCount <= 0"
                            @click="decrementChildren">
                            <span class="custom-icon">−</span>
                        </button>
                        <span class="passenger-count">{{ form.childrenCount }}</span>
                        <button class="counter-btn" @click="incrementChildren">
                            <span class="custom-icon">+</span>
                        </button>
                        </div>
                    </div>
                    <div class="passenger-type">
                        <div class="passenger-label">
                        <div>{{ $t('BOOKING.BABY') }}</div>
                        <div class="passenger-sublabel">{{ $t('VIP.BABY_DESCRIPTION')
                            }}</div>
                        </div>
                        <div class="passenger-controls">
                        <button
                            class="counter-btn"
                            :disabled="form.babyCount <= 0"
                            @click="decrementBaby">
                            <span class="custom-icon">−</span>
                        </button>
                        <span class="passenger-count">{{ form.babyCount }}</span>
                        <button class="counter-btn" @click="incrementBaby">
                            <span class="custom-icon">+</span>
                        </button>
                        </div>
                    </div>
                </div>
            </div>
            </div>

            <div class="input-group-last">
            <inputtext :invalid="errors.email" @focus="clearError('email')"
                v-model="form.email"
                :placeholder="$t('USER.EMAIL')"
                class="input-last bg-white border-right" />
            </div>
        </div>

        <div class="button-container">
            <Button
            :label="$t('VIP.CHECK_PRICE')"
            class="check-price-btn"
            @click="checkPrice" />
            <small class="disclaimer">
            {{ $t('VIP.DISCLAIMER') }}
            </small>
        </div>
    </div>
    <LateDialog ref="lateDialog" />
</template>
<script>
import ArrivalIcon from '@/components/icons/booking/ArrivalIcon.vue';
import DepartureIcon from '@//components/icons/booking/DepartureIcon.vue';
import ConnectionIcon from '@/components/icons/booking/ConnectionIcon.vue';
import NotificationService from '@/services/common/NotificationService';
import OldData from '@/mixins/booking/OldData';
import LateDialog from '@/components/booking/LateDialog.vue';

export default {
    mixins:[OldData],
    components:{
        "DEPARTUREIcon":DepartureIcon,
        "ARRIVALIcon":ArrivalIcon,
        "CONNECTIONIcon":ConnectionIcon,
        LateDialog
    },
    props:{
        linear:{
            type:Boolean,
            default: false
        }
    },
    data() {
        return {
            errors: {   
                selectedAirport: false,
                selectedServiceType: false,
                serviceDate: false,
                email: false
            },
            form:{
                selectedAirport: null,
                selectedServiceType: null,
                serviceDate: null,
                email: '',
                passengerCount: 1,
                childrenCount: 0,
                babyCount: 0,
            },
            showPassengerDropdown: false,

            serviceTypes: [
                { name: 'BOOKING.ARRIVAL', code: 'ARRIVAL' },
                { name: 'BOOKING.DEPARTURE', code: 'DEPARTURE' },
                { name: 'BOOKING.CONNECTION', code: 'CONNECTION' }
            ]
        };
    },
    computed: {
        totalPassenger(){
            return this.form.passengerCount+this.form.childrenCount+this.form.babyCount;
        }
    },
    methods: {
        clearError(key){
            this.errors[key] = false;
        },
        validateForm() {
            this.errors.selectedAirport = !this.form.selectedAirport;
            this.errors.selectedServiceType = !this.form.selectedServiceType;
            this.errors.serviceDate = !this.form.serviceDate;
            this.errors.email = !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.form.email);

            if (this.errors.selectedAirport) {
                NotificationService.error(this.$t("ERRORS.REQUIRED_AIRPORT"));
                return false;
            }
            if (this.errors.selectedServiceType) {
                NotificationService.error(this.$t("ERRORS.REQUIRED_SERVICE_TYPE"));
                return false;
            }
            if (this.errors.serviceDate) {
                NotificationService.error(this.$t("ERRORS.REQUIRED_DATE"));
                return false;
            }
            if (this.errors.email) {
                NotificationService.error(this.$t("ERRORS.INVALID_EMAIL"));
                return false;
            }

            return true;
        },
        checkPrice() {
            if(this.validateForm()){
                if(this.isWithinNext24Hours(this.form.serviceDate)){
                    this.$refs?.lateDialog?.open();
                    return;
                }
                this.setOldData({
                    airport: this.form.selectedAirport?.code,
                    type: this.form.selectedServiceType?.code,
                    date: new Date(this.form.serviceDate),
                    email: this.form.email,
                    passengerCount: this.form.passengerCount,
                    childrenCount: this.form.childrenCount,
                    babyCount: this.form.babyCount
                })
                this.$router.push("/book");
            }
        },

        getServiceTypeIcon(code){
            return `${code}Icon`;
        },

        togglePassengerDropdown() {
            this.showPassengerDropdown = !this.showPassengerDropdown;

            if (this.showPassengerDropdown) {
                this.$nextTick(() => {
                document.addEventListener('click', this.closePassengerDropdown);
                });
            }
            },

        closePassengerDropdown(event) {
            const dropdown = this.$el?.querySelector?.('.passenger-dropdown');
            const button = this.$el?.querySelector?.('.passenger-btn');

            if (dropdown && !dropdown.contains(event.target) && !button.contains(event.target)) {
                this.showPassengerDropdown = false;
                document.removeEventListener('click', this.closePassengerDropdown);
            }
        },

        incrementPassengers() {
            this.form.passengerCount++;
        },

        decrementPassengers() {
            if (this.form.passengerCount > 1) {
                this.form.passengerCount--;
            }
        },

        incrementChildren() {
            this.form.childrenCount++;
        },

        decrementChildren() {
            if (this.form.childrenCount > 0) {
                this.form.childrenCount--;
            }
        },

        incrementBaby() {
            this.form.babyCount++;
        },

        decrementBaby() {
            if (this.form.babyCount > 0) {
                this.form.babyCount--;
            }
        }
    }    
}
</script>
<style lang="css">
.booking-form {
  @apply bg-transparent p-5 mb-7;
}

@media (min-width: 1100px){
    .form-inputs-row {
        @apply flex flex-col gap-2;
    }

    .linear-form .form-inputs-row {
        @apply flex flex-row max-md:gap-2;
        gap:0!important;
    }

    /* input groups */
    .input-group-first:not(.linear-form *),
    .input-group-middle:not(.linear-form *),
    .input-group-last:not(.linear-form *) {
        @apply w-full;
    }

    /* dropdowns, calendars, inputs */
    .dropdown-first:not(.linear-form *),
    .dropdown-middle:not(.linear-form *),
    .calendar-middle:not(.linear-form *),
    .input-last:not(.linear-form *) {
        @apply rounded-md;
    }

    
    /* no-border */
    .linear-form .no-border.p-inputtext,
    .linear-form .no-border .p-inputtext,
    .linear-form .no-border.p-select,
    .linear-form .no-border .p-select {
        border-radius: 0px !important;
    }

    /* border-right */
    .linear-form .border-right.p-inputtext,
    .linear-form .border-right .p-inputtext,
    .linear-form .border-right.p-select,
    .linear-form .border-right .p-select {
        border-top-right-radius: 12px !important;
        border-bottom-right-radius: 12px !important;
        border-top-left-radius: 0px !important;
        border-bottom-left-radius: 0px !important;
    }

    /* border-left */
    .linear-form .border-left.p-inputtext,
    .linear-form .border-left .p-inputtext,
    .linear-form .border-left.p-select,
    .linear-form .border-left .p-select {
        border-top-left-radius: 12px !important;
        border-bottom-left-radius: 12px !important;
        border-top-right-radius: 0px !important;
        border-bottom-right-radius: 0px !important;
    }

}


.input-group-first {
  @apply w-[17rem];
}

.input-group-middle {
  @apply flex-1;
}

.input-group-last {
  @apply w-64;
}

.dropdown-first {
  @apply w-full h-12 rounded-l-md p-1 rounded-r-none;
}

.dropdown-middle {
  @apply w-full h-12 rounded-none p-1;
}

.calendar-middle {
  @apply w-full h-12 rounded-none bg-white;
}

.input-last {
  @apply w-full h-12 md:rounded-r-md md:rounded-l-none;
}

/* Passenger selector */
.passenger-selector {
  @apply relative bg-white max-md:w-full;
}

.passenger-btn {
  @apply text-gray-600 text-left flex items-center border border-gray-300 p-2 bg-white md:w-[full] h-12 rounded-none;
}

.passenger-btn i {
  @apply mr-2;
}

.passenger-dropdown {
  @apply absolute top-full left-0 max-md:w-full md:w-[100%] bg-white shadow-lg z-[1000] mt-1 p-4 border border-gray-200;
}

.passenger-type {
  @apply flex justify-between items-center py-2 border-b border-gray-100;
}

.passenger-type:last-child {
  @apply border-b-0;
}

.passenger-label {
  @apply font-medium text-gray-700;
}

.passenger-sublabel {
  @apply text-xs text-gray-500 mt-0.5;
}

.passenger-controls {
  @apply flex items-center gap-1;
}

.counter-btn {
  @apply flex items-center justify-center text-2xl w-8 h-8 bg-gray-100 rounded;
}

.counter-btn:disabled {
  @apply opacity-50 cursor-not-allowed;
}

.passenger-count {
  @apply w-7 text-center font-medium text-gray-800 text-lg;
}

/* Buttons & disclaimer */
.button-container {
  @apply flex flex-col items-center p-2;
}

.check-price-btn {
  @apply w-full max-w-96 bg-blue-600 border-blue-600 font-semibold p-3 rounded-r-md mt-10;
}

.disclaimer {
  @apply text-gray-500 text-xs mt-2;
}

/* Responsive */
@media (max-width: 1100px) {
  .form-inputs-row {
    @apply flex flex-col gap-2;
  }

  .input-group-first,
  .input-group-middle,
  .input-group-last {
    @apply w-full;
  }

  .dropdown-first,
  .dropdown-middle,
  .calendar-middle,
  .input-last {
    @apply rounded-md;
  }
}


</style>