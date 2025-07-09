<template>
  <div class="airport-vip-container">
    <div class="background-overlay">
      <div class="content-wrapper">
        <div class="header-text">
          <h5 class="tagline">YOUR JOURNEY, OUR PRIORITY</h5>
          <h1 class="main-heading">
            Avoid long lines at the airport<br />with our personal VIP assistance
          </h1>
        </div>

        <div class="booking-form">
          <div class="form-inputs-row">
            <div class="input-group-first">
              <span class="p-input-icon-left">
                <Dropdown
                  v-model="selectedAirport"
                  :options="airports"
                  optionLabel="name"
                  placeholder="Select airport of service"
                  class="dropdown-first"
                />
              </span>
            </div>

            <div class="input-group-middle">
              <Dropdown
                v-model="selectedServiceType"
                :options="serviceTypes"
                optionLabel="name"
                placeholder="Service type"
                class="dropdown-middle"
              />
            </div>

            <div class="input-group-middle">
              <Calendar v-model="serviceDate" placeholder="Service date" class="calendar-middle" />
            </div>

            <div class="input-group-middle">
              <div class="passenger-selector bg-white">
                <Button
                  type="button"
                  class="passenger-btn"
                  @click="togglePassengerDropdown"
                >
                  <i class="pi pi-users"></i>
                  <span
                    >{{ passengerCount }} adult{{ passengerCount > 1 ? 's' : '' }} •
                    {{ childrenCount > 0 ? childrenCount + ' children' : 'no children' }}</span
                  >
                </Button>
                <div v-if="showPassengerDropdown" class="passenger-dropdown">
                  <div class="passenger-type">
                    <div class="passenger-label">
                      <div>Adults</div>
                      <div class="passenger-sublabel">Over 12 yrs old</div>
                    </div>
                    <div class="passenger-controls">
                      <button
                        class="counter-btn"
                        :disabled="passengerCount <= 1"
                        @click="decrementPassengers"
                      >
                        <span class="custom-icon">−</span>
                      </button>
                      <span class="passenger-count">{{ passengerCount }}</span>
                      <button
                        class="counter-btn"
                        @click="incrementPassengers"
                      >
                        <span class="custom-icon">+</span>
                      </button>
                    </div>
                  </div>
                  <div class="passenger-type">
                    <div class="passenger-label">
                      <div>Children</div>
                      <div class="passenger-sublabel">0-12 yrs old</div>
                    </div>
                    <div class="passenger-controls">
                      <button
                        class="counter-btn"
                        :disabled="childrenCount <= 0"
                        @click="decrementChildren"
                      >
                        <span class="custom-icon">−</span>
                      </button>
                      <span class="passenger-count">{{ childrenCount }}</span>
                      <button
                        class="counter-btn"
                        @click="incrementChildren"
                      >
                        <span class="custom-icon">+</span>
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            <div class="input-group-last">
              <InputText v-model="email" placeholder="Email" class="input-last" />
            </div>
          </div>

          <div class="button-container">
            <Button
              label="Check Price"
              class="check-price-btn"
              @click="checkPrice"
            />
            <small class="disclaimer"
              >By clicking "Check Price" you agree to receive email notifications.</small
            >
          </div>
        </div>

        <div class="trusted-by">
          <div class="logo-container">
            <a href="https://www.royalairmaroc.com/" target="_blank"><img src="/public/RAM.png" alt="Forbes" class="logo" /></a>
            <img src="https://placehold.co/100x40" alt="Points Guy" class="logo" />
            <img src="https://placehold.co/100x40" alt="Barron's" class="logo" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
    
<script>
export default {
  data() {
    return {
      selectedAirport: null,
      selectedServiceType: null,
      serviceDate: null,
      email: '',
      passengerCount: 1,
      childrenCount: 0,
      showPassengerDropdown: false,

      airports: [
        { name: 'JFK - New York', code: 'JFK' },
        { name: 'LAX - Los Angeles', code: 'LAX' },
        { name: 'LHR - London Heathrow', code: 'LHR' },
        { name: 'CDG - Paris Charles de Gaulle', code: 'CDG' },
        { name: 'DXB - Dubai International', code: 'DXB' }
      ],

      serviceTypes: [
        { name: 'Arrival Assistance', code: 'ARR' },
        { name: 'Departure Assistance', code: 'DEP' },
        { name: 'Connection Assistance', code: 'CON' },
        { name: 'Full Service', code: 'FULL' }
      ]
    }
  },

  methods: {
    checkPrice() {
      // Handle price check logic
      alert(
        'Checking price for service at ' +
          (this.selectedAirport ? this.selectedAirport.name : 'selected airport')
      )
    },

    togglePassengerDropdown() {
      this.showPassengerDropdown = !this.showPassengerDropdown

      // Close dropdown when clicking outside
      if (this.showPassengerDropdown) {
        this.$nextTick(() => {
          document.addEventListener('click', this.closePassengerDropdown)
        })
      }
    },

    closePassengerDropdown(event) {
      const dropdown = this.$el.querySelector('.passenger-dropdown')
      const button = this.$el.querySelector('.passenger-btn')

      if (dropdown && !dropdown.contains(event.target) && !button.contains(event.target)) {
        this.showPassengerDropdown = false
        document.removeEventListener('click', this.closePassengerDropdown)
      }
    },

    incrementPassengers() {
      this.passengerCount++
    },

    decrementPassengers() {
      if (this.passengerCount > 1) {
        this.passengerCount--
      }
    },

    incrementChildren() {
      this.childrenCount++
    },

    decrementChildren() {
      if (this.childrenCount > 0) {
        this.childrenCount--
      }
    }
  }
}
</script>
    
<style scoped>
.airport-vip-container {
  @apply relative w-full max-w-[1300px] mx-auto min-h-[600px] text-white rounded-[40px] mt-2.5;
  background-image: url('/public/flight-attendent.webp');
  background-size: cover;
  background-position: center;
}

.background-overlay {
  @apply w-full h-full min-h-[600px] flex items-center justify-center rounded-[40px];
  background: rgba(0, 0, 0, 0.5);
}

.content-wrapper {
  @apply w-[91%] max-w-[1250px] py-10;
}

.header-text {
  @apply text-center mb-10;
}

.tagline {
  @apply text-base mb-2.5 font-medium;
}

.main-heading {
  @apply text-5xl font-bold leading-tight m-0;
}

.booking-form {
  @apply bg-transparent p-5 mb-7;
}

.form-inputs-row {
  @apply flex flex-row;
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
  @apply w-full h-12 rounded-none;
}

.input-last {
  @apply w-full h-12 rounded-r-md rounded-l-none;
}

.passenger-selector {
  @apply relative bg-white;
}

.passenger-btn {
  @apply text-gray-600 text-left flex items-center border border-gray-300 p-2 bg-white w-[full] h-12 rounded-none;
}

.passenger-btn i {
  @apply mr-2;
}

.passenger-dropdown {
  @apply absolute top-full left-0 w-[130%] bg-white shadow-lg z-[1000] mt-1 p-4 border border-gray-200;
}

.passenger-type {
  @apply flex justify-between items-center py-2 border-b border-gray-100;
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

.button-container {
  @apply flex flex-col items-center p-2;
}

.check-price-btn {
  @apply w-full max-w-96 bg-blue-600 border-blue-600 font-semibold p-3 rounded-r-md mt-10;
}

.disclaimer {
  @apply text-gray-300 text-xs mt-2;
}

.trusted-by {
  @apply text-center;
}

.logo-container {
  @apply flex justify-center items-center flex-wrap gap-10;
}

.logo {
  @apply h-10 opacity-80;
}

@media (min-width: 1560px) {
  .main-heading {
    @apply text-6xl;
  }
}

@media (max-width: 768px) {
  .main-heading {
    @apply text-3xl;
  }

  .form-inputs-row {
    @apply flex-col;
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
}</style>