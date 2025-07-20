<template>
  <div class="w-full px-4 md:pl-[9%] md:px-0">
    <Tabs v-model:value="value">
      <TabList class="flex flex-wrap gap-2 mb-6">
        <Tab class="flex-1 min-w-0 text-sm md:text-base" value="0">Arrival</Tab>
        <Tab class="flex-1 min-w-0 text-sm md:text-base" value="1">Departure</Tab>
        <Tab class="flex-1 min-w-0 text-sm md:text-base" value="2">Connection Assistance</Tab>
      </TabList>
      <TabPanels>
        <TabPanel value="0">
          <div class="flex flex-col lg:flex-row gap-6">
            <!-- Main content -->
            <div class="w-full lg:w-[70%]">
              <h1 class="text-xl md:text-2xl lg:text-3xl font-bold mb-4">VIP Arrival Service Type</h1>
              <p class="text-sm md:text-base mb-6 text-gray-700 leading-relaxed">
                Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor
                incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud
                exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure
                dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur.
                Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt
                mollit anim id est laborum.
              </p>
              
              <!-- Service cards - responsive grid -->
              <div class="grid grid-cols-1 md:grid-cols-2 xl:grid-cols-3 gap-4 mb-8">
                <card-services />
                <card-services
                  package-name="Gold Package"
                  subtitleColor="#000000"
                  badge-color="#FFD700"
                  title="VIP Salon"
                  subtitle="Exclusive comfort and service "
                  description="Indulge in luxury at exclusive VIP Lounge, where you can enjoy premium amenities and personalized service in a shared environment. Experience the convenience of our tarmac car service, providing direct access to and from the aircraft."
                />
                <card-services
                  package-name="Black Package"
                  badge-color="#000000"
                  title="VIP Private Suite"
                  subtitle="Unmatched luxury and privacy ✨"
                  description="Elevate your journey with our VIP Private Suite, offering supreme luxury and privacy. Relax in your private room, complete with personalized services and exclusive amenities. Our direct tarmac car service ensures seamless airplane transitions."
                />
              </div>
              
              <popular-places-list />
              
              <h1 class="text-black text-xl md:text-2xl lg:text-3xl font-bold mb-4">Frequently Asked Questions</h1>
              <freq-quest-container />
            </div>
            
            <!-- Booking form sidebar -->
            <div class="w-full lg:w-[30%] flex relative">
              <div class="w-full lg:w-[90%] mx-auto border border-gray-200 rounded-2xl h-fit p-4 md:p-6 bg-white shadow-sm">
                <h1 class="text-lg md:text-xl font-semibold text-gray-800 mb-6">
                  Book your journey with SkyVIP
                </h1>

                <form class="space-y-4">
                  <!-- Airport -->
                  <div>
                    <label class="block text-xs font-medium text-gray-700 mb-2">Airport</label>
                    <div class="relative">
                      <select
                        class="w-full p-3 py-1 h-[3rem] border border-gray-300 rounded-lg bg-white text-gray-500 appearance-none focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent text-sm md:text-base"
                      >
                        <option>Select airport</option>
                        <option>JFK - John F. Kennedy International</option>
                        <option>LAX - Los Angeles International</option>
                        <option>LHR - London Heathrow</option>
                        <option>CDG - Charles de Gaulle</option>
                      </select>
                      <i
                        class="fas fa-chevron-down absolute right-3 top-1/2 transform -translate-y-1/2 text-gray-400 pointer-events-none"
                      ></i>
                    </div>
                  </div>

                  <!-- Service type -->
                  <div>
                    <label class="block text-xs font-medium text-gray-700 mb-2">Service type</label>
                    <div class="relative">
                      <select
                        class="w-full py-1 px-10 h-[3rem] border border-gray-300 rounded-lg bg-white text-gray-800 appearance-none focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent text-sm md:text-base"
                      >
                        <option>Arrival</option>
                        <option>Departure</option>
                        <option>Transit</option>
                      </select>
                      <i
                        class="fas fa-plane-arrival absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400"
                      ></i>
                      <i
                        class="fas fa-chevron-down absolute right-3 top-1/2 transform -translate-y-1/2 text-gray-400 pointer-events-none"
                      ></i>
                    </div>
                  </div>

                  <!-- Service date -->
                  <div>
                    <label class="block text-xs font-medium text-gray-700 mb-2">Service date</label>
                    <div class="input-group-middle">
                      <Calendar
                        v-model="serviceDate"
                        placeholder="Service date"
                        class="calendar-middle w-full h-[3rem]"
                      />
                    </div>
                  </div>

                  <!-- Passengers -->
                  <div>
                    <label class="block text-xs font-medium text-gray-700 mb-2">Passengers</label>
                    <div class="input-group-middle">
                      <div class="passenger-selector bg-white relative">
                        <Button
                          type="button"
                          class="passenger-btn w-full h-[3rem] border border-gray-300 rounded-lg bg-white text-gray-800 flex items-center justify-between px-3 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent text-sm md:text-base"
                          @click="togglePassengerDropdown"
                        >
                          <div class="flex items-center min-w-0">
                            <i class="pi pi-users mr-2 text-gray-400 flex-shrink-0"></i>
                            <span class="truncate">
                              {{ passengerCount }} adult{{ passengerCount > 1 ? 's' : '' }} •
                              {{ childrenCount > 0 ? childrenCount + ' children' : 'no children' }}
                            </span>
                          </div>
                          <i class="fas fa-chevron-down text-gray-400 flex-shrink-0"></i>
                        </Button>
                        <div
                          v-if="showPassengerDropdown"
                          class="passenger-dropdown absolute top-full left-0 right-0 bg-white border border-gray-200 rounded-lg shadow-lg mt-1 p-4 z-50"
                        >
                          <div class="passenger-type flex justify-between items-center mb-4">
                            <div class="passenger-label">
                              <div class="font-medium text-gray-800 text-sm md:text-base">Adults</div>
                              <div class="passenger-sublabel text-xs text-gray-500">
                                Over 12 yrs old
                              </div>
                            </div>
                            <div class="passenger-controls flex items-center">
                              <button
                                type="button"
                                class="counter-btn w-8 h-8 flex items-center justify-center border border-gray-300 rounded-l-md bg-white hover:bg-gray-50 disabled:opacity-50 disabled:cursor-not-allowed touch-manipulation"
                                :disabled="passengerCount <= 1"
                                @click="decrementPassengers"
                              >
                                <span class="custom-icon">−</span>
                              </button>
                              <span
                                class="passenger-count w-12 h-8 flex items-center justify-center border-t border-b border-gray-300 bg-white text-sm font-medium"
                                >{{ passengerCount }}</span
                              >
                              <button
                                type="button"
                                class="counter-btn w-8 h-8 flex items-center justify-center border border-gray-300 rounded-r-md bg-white hover:bg-gray-50 touch-manipulation"
                                @click="incrementPassengers"
                              >
                                <span class="custom-icon">+</span>
                              </button>
                            </div>
                          </div>
                          <div class="passenger-type flex justify-between items-center">
                            <div class="passenger-label">
                              <div class="font-medium text-gray-800 text-sm md:text-base">Children</div>
                              <div class="passenger-sublabel text-xs text-gray-500">
                                0-12 yrs old
                              </div>
                            </div>
                            <div class="passenger-controls flex items-center">
                              <button
                                type="button"
                                class="counter-btn w-8 h-8 flex items-center justify-center border border-gray-300 rounded-l-md bg-white hover:bg-gray-50 disabled:opacity-50 disabled:cursor-not-allowed touch-manipulation"
                                :disabled="childrenCount <= 0"
                                @click="decrementChildren"
                              >
                                <span class="custom-icon">−</span>
                              </button>
                              <span
                                class="passenger-count w-12 h-8 flex items-center justify-center border-t border-b border-gray-300 bg-white text-sm font-medium"
                                >{{ childrenCount }}</span
                              >
                              <button
                                type="button"
                                class="counter-btn w-8 h-8 flex items-center justify-center border border-gray-300 rounded-r-md bg-white hover:bg-gray-50 touch-manipulation"
                                @click="incrementChildren"
                              >
                                <span class="custom-icon">+</span>
                              </button>
                            </div>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>

                  <!-- Email -->
                  <div>
                    <label class="block text-xs font-medium text-gray-700 mb-2">Your Email</label>
                    <input
                      type="email"
                      placeholder="Your email"
                      class="w-full h-[3rem] p-3 border border-gray-300 rounded-lg bg-white text-gray-800 placeholder-gray-400 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent text-sm md:text-base"
                    />
                  </div>

                  <!-- Check Price Button -->
                  <button
                    type="submit"
                    class="w-full bg-blue-600 h-[3rem] hover:bg-blue-700 active:bg-blue-800 text-white font-medium py-3 px-4 rounded-lg transition duration-200 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 text-sm md:text-base touch-manipulation"
                  >
                    Check Price
                  </button>

                  <!-- Terms text -->
                  <div class="text-xs text-gray-500 mt-4">
                    <p class="mb-2">
                      By clicking "Check Price" you agree to receive emails from us.
                    </p>
                    <p class="leading-relaxed">
                      Representatives are available 24/7. If you have any questions please call us
                      at
                      <a href="tel:+18555754724" class="text-blue-600 hover:underline break-words"
                        >1 855 575 4724</a
                      >
                      or by email
                      <a
                        href="mailto:reservations@usvipservices.com"
                        class="text-blue-600 hover:underline break-words"
                        >reservations@usvipservices.com</a
                      >
                    </p>
                  </div>
                </form>
              </div>
            </div>
          </div>
        </TabPanel>
        <TabPanel value="1">
          <div class="prose prose-gray max-w-none">
            <p class="text-sm md:text-base leading-relaxed">
              Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque
              laudantium, totam rem aperiam, eaque ipsa quae ab illo inventore veritatis et quasi
              architecto beatae vitae dicta sunt explicabo. Nemo enim ipsam voluptatem quia voluptas
              sit aspernatur aut odit aut fugit, sed quia consequuntur magni dolores eos qui ratione
              voluptatem sequi nesciunt. Consectetur, adipisci velit, sed quia non numquam eius modi.
            </p>
          </div>
        </TabPanel>
        <TabPanel value="2">
          <div class="prose prose-gray max-w-none">
            <p class="text-sm md:text-base leading-relaxed">
              At vero eos et accusamus et iusto odio dignissimos ducimus qui blanditiis praesentium
              voluptatum deleniti atque corrupti quos dolores et quas molestias excepturi sint
              occaecati cupiditate non provident, similique sunt in culpa qui officia deserunt
              mollitia animi, id est laborum et dolorum fuga. Et harum quidem rerum facilis est et
              expedita distinctio. Nam libero tempore, cum soluta nobis est eligendi optio cumque
              nihil impedit quo minus.
            </p>
          </div>
        </TabPanel>
      </TabPanels>
    </Tabs>
  </div>
</template>
  
<script setup>
import { ref } from 'vue'

// Define reactive values for tab state
const value = ref('0')

// Passenger counter state
const passengerCount = ref(1)
const childrenCount = ref(0)
const showPassengerDropdown = ref(false)

// Service date state
const serviceDate = ref(null)

// Passenger dropdown methods
const togglePassengerDropdown = () => {
  showPassengerDropdown.value = !showPassengerDropdown.value
}

const incrementPassengers = () => {
  passengerCount.value++
}

const decrementPassengers = () => {
  if (passengerCount.value > 1) {
    passengerCount.value--
  }
}

const incrementChildren = () => {
  childrenCount.value++
}

const decrementChildren = () => {
  if (childrenCount.value > 0) {
    childrenCount.value--
  }
}

// Close dropdown when clicking outside
const handleClickOutside = (event) => {
  if (!event.target.closest('.passenger-selector')) {
    showPassengerDropdown.value = false
  }
}

// Add event listener for click outside
import { onMounted, onUnmounted } from 'vue'

onMounted(() => {
  document.addEventListener('click', handleClickOutside)
})

onUnmounted(() => {
  document.removeEventListener('click', handleClickOutside)
})
</script>