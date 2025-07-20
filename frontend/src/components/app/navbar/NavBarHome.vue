<template>
  <div>
    <!-- Flag Icons CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/gh/lipis/flag-icons@6.6.6/css/flag-icons.min.css" />
    
    <ButtonScrollTop />
    <nav class="nb-default w-100">
      <div class="nb-container d-flex flex-aligned mx-auto w-100">
        <div class="d-flex flex-aligned gap-10">
          <!-- Mobile Menu Button -->
          <v-icon
            class="nb-menu"
            v-if="$vuetify.display.smAndDown"
            @click="showMobile = !showMobile"
          >
            {{ showMobile ? 'mdi-window-close' : 'mdi-menu' }}
          </v-icon>

          <!-- Logo -->
          <router-link to="/home" class="nav-logo d-flex flex-center">
            <img src="/logo.png" class="logo" />
          </router-link>
        </div>

        <!-- Desktop Navigation -->
        <div
          class="nb-links-container mx-auto"
          :class="{ 'mobile-nav': $vuetify.display.smAndDown }"
          v-if="!$vuetify.display.smAndDown"
        >
          <router-link to="/" class="nb-link"> <v-icon>mdi-home</v-icon> {{$t('NAVIGATION.HOME')}} </router-link>
          <router-link to="/locations" class="nb-link">
            <v-icon>mdi-map-marker-radius-outline</v-icon> {{$t('NAVIGATION.LOCATION')}}
          </router-link>
          <router-link to="/support" class="nb-link">
            <v-icon>mdi-star-shooting</v-icon> {{ $t('REVIEWS.TITLE') }}
          </router-link>
          <!-- <router-link v-if="!isWPPApp" to="/login" class="nb-link">
            <v-icon>{{
              sessionService.isAuthenticated() ? 'mdi-view-dashboard' : 'mdi-login-variant'
            }}</v-icon>
            {{ sessionService.isAuthenticated() ? 'Dashboard' : $t('USER.LOGIN') }}
          </router-link> -->
          <router-link to="/customer-questions" class="nb-link">
            <v-icon>mdi-headset</v-icon> {{$t('NAVIGATION.CONTACT_US')}}
          </router-link>
        </div>

        <!-- Language Chooser (Desktop) -->
        <Select 
          v-model="selectedLanguage" 
          v-if="!$vuetify.display.smAndDown"
          :options="languages" 
          optionLabel="name" 
          optionValue="code"
          placeholder="Select Language" 
          class="language-chooser ml-auto mr-6"
          @update:modelValue="updateLocale"
        >
          <template #value="slotProps">
            <span 
                :class="`fi fi-${getFlagCode(slotProps.value)} mr-2`"
                style="font-size: 16px;"
              ></span>
          </template>
          <template #option="slotProps">
            <div class="flex items-center">
              <span 
                :class="`fi fi-${getFlagCode(slotProps.option.code)} mr-2`"
                style="font-size: 16px;"
              ></span>
              <span>{{ slotProps.option.name }}</span>
            </div>
          </template>
          <template #header>
            <div class="font-medium p-3">{{$t('NAVIGATION.AVAILABLE_LANGUAGES')}}</div>
          </template>
        </Select>

        <!-- Desktop Login Button -->
        <router-link
          to="/login"
          :class="{ hidden: hideLogin }"
          v-if="!$vuetify.display.smAndDown"
        >
          <outlined-btn type="primary" class="nav-btn">{{ $t('USER.LOGIN') }}</outlined-btn>
        </router-link>
      </div>
    </nav>

    <!-- Mobile Sidebar Overlay -->
    <div
      v-if="showMobile && $vuetify.display.smAndDown"
      class="mobile-overlay"
      @click="showMobile = false"
    ></div>

    <!-- Mobile Sidebar -->
    <div
      class="mobile-sidebar"
      :class="{ 'mobile-sidebar-open': showMobile && $vuetify.display.smAndDown }"
    >
      <div class="mobile-sidebar-header">
        <img src="/logo.png" class="mobile-logo" />
        <v-icon @click="showMobile = false" class="mobile-close"> mdi-window-close </v-icon>
      </div>

      <div class="mobile-sidebar-content">
        <router-link to="/" class="mobile-link" @click="showMobile = false">
          <v-icon>mdi-home</v-icon>
          <span>{{$t('NAVIGATION.HOME')}}</span>
        </router-link>

        <router-link to="/locations" class="mobile-link" @click="showMobile = false">
          <v-icon>mdi-map-marker-radius-outline</v-icon>
          <span>{{$t('NAVIGATION.LOCATION')}}</span>
        </router-link>

        <router-link to="/support" class="mobile-link" @click="showMobile = false">
          <v-icon>mdi-star-shooting</v-icon>
          <span>{{ $t('REVIEWS.TITLE') }}</span>
        </router-link>
<!-- 
        <router-link v-if="!isWPPApp" to="/login" class="mobile-link" @click="showMobile = false">
          <v-icon>{{
            sessionService.isAuthenticated() ? 'mdi-view-dashboard' : 'mdi-login-variant'
          }}</v-icon>
          <span>{{ sessionService.isAuthenticated() ? 'Dashboard' : $t('USER.LOGIN') }}</span>
        </router-link> -->

        <router-link to="/customer-questions" class="mobile-link" @click="showMobile = false">
          <v-icon>mdi-headset</v-icon>
          <span>{{$t('NAVIGATION.CONTACT_US')}}</span>
        </router-link>

        <!-- Language Chooser (Mobile) -->
        <div class="mobile-language-container">
          <Select
            v-model="selectedLanguage"
            :options="languages"
            optionLabel="name"
            optionValue="code"
            placeholder="Select Language"
            class="mobile-language-chooser"
            @update:modelValue="updateLocale"
          >
            <template #value="slotProps">
              <div v-if="slotProps.value" class="flex items-center">
                <span 
                  :class="`fi fi-${getFlagCode(slotProps.value)} mr-2`"
                  style="font-size: 16px;"
                ></span>
                <span>{{ getLanguageName(slotProps.value) }}</span>
              </div>
              <span v-else>
                Select Language
              </span>
            </template>
            <template #option="slotProps">
              <div class="flex items-center">
                <span 
                  :class="`fi fi-${getFlagCode(slotProps.option.code)} mr-2`"
                  style="font-size: 16px;"
                ></span>
                <span>{{ slotProps.option.name }}</span>
              </div>
            </template>
            <template #dropdownicon>
              <i class="pi pi-globe" />
            </template>
            <template #header>
              <div class="font-medium p-3">{{$t('NAVIGATION.AVAILABLE_LANGUAGES')}}</div>
            </template>
          </Select>
        </div>

        <!-- Mobile Login Button -->
        <router-link
          to="/support?demo=1"
          :class="{ hidden: hideLogin }"
          @click="showMobile = false"
        >
          <outlined-btn type="primary" class="mobile-login-btn">{{
            $t('USER.LOGIN')
          }}</outlined-btn>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script>
import SessionService from '@/services/common/SessionService'
import ButtonScrollTop from '@/components/app/ButtonScrollTop.vue'
import Select from 'primevue/select'

export default {
  props: {
    hideLogin: {
      type: Boolean,
      default() {
        return false
      }
    }
  },
  data() {
    return {
      sessionService: SessionService,
      showMobile: false,
      selectedLanguage: this.getStoredLanguage(),
      languages: [
        { name: 'English', code: 'en' },
        { name: 'Français', code: 'fr' }
      ]
    }
  },
  components: {
    ButtonScrollTop,
    Select
  },
  mounted() {
    // Initialize the locale from localStorage on component mount
    this.initializeLanguage()
  },
  watch: {
    $route() {
      this.showMobile = false
    },
    selectedLanguage(newVal) {
      this.$i18n.locale = newVal
      this.saveLanguageToStorage(newVal)
    }
  },
  methods: {
    getStoredLanguage() {
      // Get language from localStorage, fallback to current i18n locale or 'en'
      const storedLanguage = localStorage.getItem('selectedLanguage')
      return storedLanguage || this.$i18n.locale || 'en'
    },

    saveLanguageToStorage(language) {
      // Save language to localStorage
      localStorage.setItem('selectedLanguage', language)
    },

    initializeLanguage() {
      // Set the i18n locale to the stored language on component initialization
      const storedLanguage = this.getStoredLanguage()
      this.$i18n.locale = storedLanguage
      this.selectedLanguage = storedLanguage
    },

    updateLocale(value) {
      this.selectedLanguage = value
      this.$i18n.locale = value
      this.saveLanguageToStorage(value)
      this.showMobile = false // Close mobile sidebar on language change
    },

    getLanguageName(code) {
      const language = this.languages.find(lang => lang.code === code)
      return language ? language.name : code
    },

    getFlagCode(languageCode) {
      // Map language codes to flag codes
      const flagMap = {
        'en': 'gb', // English -> Great Britain flag
        'fr': 'fr'  // French -> France flag
      }
      return flagMap[languageCode] || languageCode
    }
  }
}
</script>

<style scoped>
.nb-menu {
  font-size: xxx-large;
  cursor: pointer;
  color: #424242;
}

.nb-container {
  max-width: 1200px !important;
  justify-content: space-between;
  padding: 15px 20px;
  height: 80px;
}

.nav-logo {
  color: #212121 !important;
  font-size: 20px;
  font-family: sans-serif;
}

.nav-logo-svg {
  width: 40px;
  height: 40px;
  margin-right: 5px;
}

.nav-logo-text {
  width: 80px;
  line-height: 22px;
  font-size: 18px;
  font-weight: 900;
}

.nb-link {
  font-weight: 600;
  color: #424242;
  margin: 10px;
}

.nb-link:hover {
  color: #d4af37;
}

.nav-btn {
  width: 120px;
  margin-left: 10px;
  font-size: 15px;
}

a.router-link-active.nb-link {
  color: #d4af37;
}

.logo {
  width: 170px;
}

/* Language Chooser Styles */
.language-chooser {
  margin: 10px;
  max-width: 6rem;
}

.language-chooser :deep(.p-select) {
  height: 40px;
  border-radius: 6px;
  font-size: 14px;
  border: 1px solid #d1d5db;
  min-width: 140px;
}

.language-chooser :deep(.p-select:focus) {
  border-color: #d4af37;
  box-shadow: 0 0 0 1px #d4af37;
}

.language-chooser :deep(.p-select-dropdown) {
  border-left: 1px solid #d1d5db;
}

/* PrimeVue Flag styles */
.flag {
  vertical-align: middle;
  border-radius: 2px;
}

/* Mobile Sidebar Styles */
.mobile-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5);
  z-index: 998;
}

.mobile-sidebar {
  position: fixed;
  top: 0;
  left: -300px;
  width: 280px;
  height: 100%;
  background: white;
  z-index: 999;
  transition: left 0.3s ease;
  box-shadow: 2px 0 10px rgba(0, 0, 0, 0.1);
}

.mobile-sidebar-open {
  left: 0;
}

.mobile-sidebar-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #e0e0e0;
}

.mobile-logo {
  width: 140px;
}

.mobile-close {
  font-size: 24px;
  color: #424242;
  cursor: pointer;
}

.mobile-sidebar-content {
  padding: 20px 0;
}

.mobile-link {
  display: flex;
  align-items: center;
  padding: 15px 20px;
  color: #424242;
  text-decoration: none;
  font-weight: 600;
  transition: background-color 0.3s ease;
}

.mobile-link:hover {
  background-color: #f5f5f5;
  color: #d4af37;
}

.mobile-link.router-link-active {
  color: #d4af37;
  background-color: #f5f5f5;
}

.mobile-link .v-icon {
  margin-right: 15px;
}

.mobile-login-btn {
  width: 240px;
  margin: 20px 20px 0 20px;
  font-size: 15px;
}

.mobile-language-container {
  padding: 0 20px;
  margin: 20px 0;
}

.mobile-language-chooser {
  width: 100%;
}

.mobile-language-chooser :deep(.p-select) {
  width: 100%;
  height: 40px;
  border-radius: 6px;
  font-size: 14px;
  border: 1px solid #d1d5db;
}

.mobile-language-chooser :deep(.p-select:focus) {
  border-color: #d4af37;
  box-shadow: 0 0 0 1px #d4af37;
}

/* Hide desktop nav on mobile */
@media (max-width: 959px) {
  .nb-links-container {
    display: none;
  }
}

/* Utility classes for PrimeVue */
.flex {
  display: flex;
}

.items-center {
  align-items: center;
}

.justify-center {
  justify-content: center;
}

.mr-2 {
  margin-right: 0.5rem;
}

.w-full {
  width: 100%;
}

.font-medium {
  font-weight: 500;
}

.p-3 {
  padding: 0.75rem;
}

@media (min-width: 768px) {
  .md\:w-32 {
    width: 8rem;
  }
}
</style>