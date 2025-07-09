<template>
    <div class="airport-vip-container mt-10">
      <div class="background-overlay flex flex-col">
        <h1 class="text-white mx-auto">World's leading Meet & Greet service</h1>
        <p class="text-white mx-auto mt-4">We offer our services in all of the following locations</p>
        
        <div class="search-container">
          <IconField class="">
            <InputIcon class="pi pi-search" />
            <InputText 
              v-model="searchValue" 
              placeholder="Search for Country or Airport" 
              class="w-full search-input"
              @input="filterAirports"
              @focus="showDropdown = true"
              @blur="hideDropdown"
            />
          </IconField>
          
          <!-- Dropdown Results -->
          <div v-if="showDropdown && (filteredAirports.length > 0 || searchValue)" class="search-dropdown">
            <div v-if="filteredAirports.length > 0" class="dropdown-section">
              <h3 class="section-title">POPULAR AIRPORTS</h3>
              <div 
                v-for="airport in filteredAirports.slice(0, 10)" 
                :key="airport.code"
                class="airport-item"
                @mousedown="selectAirport(airport)"
              >
                <div class="airport-info">
                  <span class="city-name">{{ airport.city }}</span>
                  <span class="airport-name">{{ airport.name }}</span>
                </div>
                <span class="airport-code">{{ airport.code }}</span>
              </div>
            </div>
            <div v-else-if="searchValue" class="no-results">
              No airports found matching "{{ searchValue }}"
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
        searchValue: '',
        showDropdown: false,
        filteredAirports: [],
        moroccanAirports: [
          {
            city: "Casablanca",
            name: "Mohammed V International Airport",
            code: "CMN"
          },
          {
            city: "Marrakech",
            name: "Marrakech Menara Airport",
            code: "RAK"
          },
          {
            city: "Agadir",
            name: "Agadir-Al Massira Airport",
            code: "AGA"
          },
          {
            city: "Fez",
            name: "Fès–Saïs Airport",
            code: "FEZ"
          },
          {
            city: "Tangier",
            name: "Tangier Ibn Battouta Airport",
            code: "TNG"
          },
          {
            city: "Rabat",
            name: "Rabat-Salé Airport",
            code: "RBA"
          },
          {
            city: "Oujda",
            name: "Oujda Angads Airport",
            code: "OUD"
          },
          {
            city: "Nador",
            name: "Nador International Airport",
            code: "NDR"
          },
          {
            city: "Ouarzazate",
            name: "Ouarzazate Airport",
            code: "OZZ"
          },
          {
            city: "Essaouira",
            name: "Essaouira Mogador Airport",
            code: "ESU"
          },
          {
            city: "Al Hoceima",
            name: "Al Hoceima Airport",
            code: "AHU"
          },
          {
            city: "Errachidia",
            name: "Errachidia Airport",
            code: "ERH"
          },
          {
            city: "Laayoune",
            name: "Hassan I Airport",
            code: "EUN"
          },
          {
            city: "Dakhla",
            name: "Dakhla Airport",
            code: "VIL"
          },
          {
            city: "Zagora",
            name: "Zagora Airport",
            code: "ZAG"
          },
          {
            city: "Tetouan",
            name: "Tetouan Sania Ramel Airport",
            code: "TTU"
          }
        ]
      }
    },
    mounted() {
      // Initialize with all airports
      this.filteredAirports = this.moroccanAirports;
    },
    methods: {
      filterAirports() {
        if (!this.searchValue) {
          this.filteredAirports = this.moroccanAirports;
          return;
        }
        
        const search = this.searchValue.toLowerCase();
        this.filteredAirports = this.moroccanAirports.filter(airport => 
          airport.city.toLowerCase().includes(search) ||
          airport.name.toLowerCase().includes(search) ||
          airport.code.toLowerCase().includes(search)
        );
      },
      selectAirport(airport) {
        this.searchValue = `${airport.city} - ${airport.name}`;
        this.showDropdown = false;
        // Emit event or handle selection as needed
        this.$emit('airport-selected', airport);
      },
      hideDropdown() {
        // Add a small delay to allow click events to register before hiding
        setTimeout(() => {
          this.showDropdown = false;
        }, 200);
      }
    }
  }
  </script>
  
  <style scoped>
  .airport-vip-container {
    @apply relative w-full max-w-[1300px] mx-auto h-[400px] text-white rounded-[40px] mt-2.5;
    background-image: url('/public/Dakhla.jpg');
    background-size: cover;
    background-position: center;
  }
  
  .background-overlay {
    @apply w-full h-full h-[400px] flex items-center justify-center rounded-[40px];
    background: rgba(0, 0, 0, 0.5);
  }
  
  .search-container {
    @apply relative w-[70%] mt-6;
  }
  
  .search-input {
    @apply h-12 px-4 pl-10 rounded-lg border-0;
    background: white;
    color: #374151;
  }
  
  .search-dropdown {
    @apply absolute top-full left-0 w-full bg-white rounded-lg shadow-lg mt-1 max-h-80 overflow-y-auto z-50;
  }
  
  .dropdown-section {
    @apply p-4;
  }
  
  .section-title {
    @apply text-xs font-semibold text-gray-500 uppercase tracking-wide mb-3;
  }
  
  .airport-item {
    @apply flex justify-between items-center p-3 hover:bg-gray-50 cursor-pointer rounded;
    transition: background-color 0.2s ease;
  }
  
  .airport-info {
    @apply flex flex-col;
  }
  
  .city-name {
    @apply font-medium text-gray-900;
  }
  
  .airport-name {
    @apply text-sm text-gray-600;
  }
  
  .airport-code {
    @apply text-sm font-mono text-gray-500 bg-gray-100 px-2 py-1 rounded;
  }
  
  .no-results {
    @apply p-4 text-gray-500 text-center;
  }
  
  /* Icon field styling */
  :deep(.p-iconfield) {
    @apply relative;
  }
  
  :deep(.p-inputicon) {
    @apply absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400 z-10;
  }
  
  @media (max-width: 768px) {
    .search-container {
      @apply w-[90%];
    }
  }
  </style>