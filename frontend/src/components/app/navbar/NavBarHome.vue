<template>
  <div>
    <div class="w-full nav-bar-news">
      <div class="d-flex gap-3">
        <svg class="w-6 h-6 text-green-600 pointer" width="15" height="15" fill="currentColor" viewBox="0 0 24 24" @click="openWhatsApp">
          <path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347m-5.421 7.403h-.004a9.87 9.87 0 01-5.031-1.378l-.361-.214-3.741.982.998-3.648-.235-.374a9.86 9.86 0 01-1.51-5.26c.001-5.45 4.436-9.884 9.888-9.884 2.64 0 5.122 1.03 6.988 2.898a9.825 9.825 0 012.893 6.994c-.003 5.45-4.437 9.884-9.885 9.884m8.413-18.297A11.815 11.815 0 0012.05 0C5.495 0 .16 5.335.157 11.892c0 2.096.547 4.142 1.588 5.945L.057 24l6.305-1.654a11.882 11.882 0 005.683 1.448h.005c6.554 0 11.89-5.335 11.893-11.893A11.821 11.821 0 0020.885 3.488"/>
        </svg>
        <i class="pi pi-inbox black fz-24 pointer" @click="sendEmail"></i>
      </div>
      <Select  :modelValue="selectedCurrency" :placeholder="$t('CURRENCIES.SELECT_CURRENCY')" class="select-transparent" v-if="!$vuetify.display.smAndDown" :options="availableCurrencies"  optionLabel="name" optionValue="code" @update:modelValue="setSelectedCurrency">
        <template #value="slotProps">
          <div v-if="slotProps.value">{{$t("CURRENCIES."+slotProps.value)}} ({{getCurrencySymbol(slotProps.value)}})</div>
          <div v-else>{{slotProps.placeholder}}</div>
        </template>
        <template #option="slotProps">
          <div class="flex items-center gap-small">
            <span>{{slotProps.option.name}}</span>
            <span>{{ $t("CURRENCIES."+slotProps.option.code) }}</span>
          </div>
        </template>
      </Select>
        
    </div>
    <ButtonScrollTop />
    <nav class="nb-default w-100 bg-white border-b border-gray-300 shadow-sm">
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
          <router-link to="/" class="nav-logo d-flex flex-center">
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
          <router-link to="/services" class="nb-link">
            <v-icon>mdi-airplane</v-icon> {{$t('NAVIGATION.SERVICES')}}
          </router-link>
          <router-link to="/articles" class="nb-link">
            <v-icon>mdi-post</v-icon> {{ $t('NAVIGATION.BLOG') }}
          </router-link>
          <!-- <router-link v-if="!isWPPApp" to="/login" class="nb-link">
            <v-icon>{{
              sessionService.isAuthenticated() ? 'mdi-view-dashboard' : 'mdi-login-variant'
            }}</v-icon>
            {{ sessionService.isAuthenticated() ? 'Dashboard' : $t('USER.LOGIN') }}
          </router-link> -->
          <router-link to="/contact-us" class="nb-link">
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
          :placeholder="$t('LANGUAGES.SELECT_PLACEHOLDER')" 
          class="language-chooser select-without-border"
          @update:modelValue="modifyLocale"
        >
          <template #value="slotProps">
            <span 
                :class="`flag-icon flag-icon-${getFlagCode(slotProps.value)} mr-2`"
                style="font-size: 16px;"
              ></span>
          </template>
          <template #option="slotProps">
            <div class="flex items-center">
              <span 
                :class="`flag-icon flag-icon-${getFlagCode(slotProps.option.code)} mr-2`"
                style="font-size: 16px;"
              ></span>
              <span>{{ $t(slotProps.option.name) }}</span>
            </div>
          </template>
          <template #header>
            <div class="font-medium p-3">{{$t('LANGUAGES.AVAILABLE_LANGUAGES')}}</div>
          </template>
        </Select>

        <!-- Desktop Login Button -->
        <router-link
          :to="sessionService.isAuthenticated()?'/dashboard':'/login'"
          :class="{ hidden: hideLogin }"
          v-if="!$vuetify.display.smAndDown"
        >
          <outlined-btn type="primary" class="nav-btn">{{ $t(sessionService.isAuthenticated()?'USER.DASHBOARD':'USER.LOGIN') }}</outlined-btn>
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

        <router-link to="/services" class="mobile-link" @click="showMobile = false">
          <v-icon>mdi-airplane</v-icon>
          <span>{{$t('NAVIGATION.SERVICES')}}</span>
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

        <router-link to="/contact-us" class="mobile-link" @click="showMobile = false">
          <v-icon>mdi-headset</v-icon>
          <span>{{$t('NAVIGATION.CONTACT_US')}}</span>
        </router-link>

        <!-- Language Chooser (Mobile) -->
        <div class="mobile-selectors-container">
          <Select :modelValue="selectedCurrency" :options="availableCurrencies"  optionLabel="name" optionValue="code" class="mobile-language-chooser" @update:modelValue="(val)=>{setSelectedCurrency(val);showMobile=false;}">
            <template #value="slotProps">
              <div v-if="slotProps.value" class="flex items-center gap-small">
                <span  class="mr-2" style="font-size: 16px;">{{getCurrencySymbol(slotProps.value)}}</span>
                <span>{{ $t("CURRENCIES."+slotProps.value) }}</span>
              </div>
              <span v-else>
                {{ $t('CURRENCIES.SELECT_CURRENCY') }}
              </span>
            </template>
            <template #option="slotProps">
              <div class="flex items-center gap-small">
                <span>{{slotProps.option.name}}</span>
                <span>{{ $t("CURRENCIES."+slotProps.option.code) }}</span>
              </div>
            </template>
            <template #dropdownicon>
              <i class="pi pi-money-bill" />
            </template>
          </Select>

          <Select
            v-model="selectedLanguage"
            :options="languages"
            optionLabel="name"
            optionValue="code"
            :placeholder="$t('LANGUAGES.SELECT_PLACEHOLDER')"
            class="mobile-language-chooser"
            @update:modelValue="modifyLocale"
          >
            <template #value="slotProps">
              <div v-if="slotProps.value" class="flex items-center">
                <span 
                  :class="`flag-icon flag-icon-${getFlagCode(slotProps.value)} mr-2`"
                  style="font-size: 16px;"
                ></span>
                <span>{{ $t(getLanguageName(slotProps.value)) }}</span>
              </div>
              <span v-else>
                {{ $t('LANGUAGES.SELECT_PLACEHOLDER') }}
              </span>
            </template>
            <template #option="slotProps">
              <div class="flex items-center">
                <span 
                  :class="`flag-icon flag-icon-${getFlagCode(slotProps.option.code)} mr-2`"
                  style="font-size: 16px;"
                ></span>
                <span>{{ $t(slotProps.option.name) }}</span>
              </div>
            </template>
            <template #dropdownicon>
              <i class="pi pi-globe" />
            </template>
            <template #header>
              <div class="font-medium p-3">{{$t('LANGUAGES.AVAILABLE_LANGUAGES')}}</div>
            </template>
          </Select>
        </div>

        <!-- Mobile Login Button -->
        <router-link
          :to="sessionService.isAuthenticated()?'/dashboard':'/login'"
          :class="{ hidden: hideLogin }"
          @click="showMobile = false"
        >
          <outlined-btn type="primary" class="mobile-login-btn">{{
            $t(sessionService.isAuthenticated()?'USER.DASHBOARD':'USER.LOGIN')
          }}</outlined-btn>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script>
import SessionService from '@/services/common/SessionService'
import ButtonScrollTop from '@/components/app/ButtonScrollTop.vue'
import Select from 'primevue/select';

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
      showMobile: false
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
    }
  },
  methods: {
    modifyLocale(value) {
      this.updateLocale(value);
      this.showMobile = false // Close mobile sidebar on language change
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
  max-width: 1500px !important;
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
  color: var(--fs-lux-color);
}

.nav-btn {
  min-width: 120px;
  margin-left: 10px;
  font-size: 15px;
}

a.router-link-active.nb-link {
  color: var(--fs-lux-color);
}

.logo {
  width: 170px;
}

.language-chooser :deep(.p-select) {
  height: 40px;
  border-radius: 6px;
  font-size: 14px;
  border: 1px solid #d1d5db;
  min-width: 140px;
}

.language-chooser :deep(.p-select:focus) {
  border-color: var(--fs-lux-color);
  box-shadow: 0 0 0 1px var(--fs-lux-color);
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
  color: var(--fs-lux-color);
}

.mobile-link.router-link-active {
  color: var(--fs-lux-color);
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

.mobile-selectors-container {
  padding: 0 20px;
  margin: 20px 0;
  display: flex;
  flex-direction: column;
  gap: 15px;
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
  border-color: var(--fs-lux-color);
  box-shadow: 0 0 0 1px var(--fs-lux-color);
}

/* Hide desktop nav on mobile */
@media (max-width: 959px) {
  .nb-links-container {
    display: none;
  }
  .nav-bar-news{
    display: none!important;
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
.currency-selector{
  color: var(--fs-primary-color);
  border-radius: 50%;
  border: 1px solid var(--fs-primary-color);
  width: 40px;
  height: 40px;
  display: flex;
  justify-content: center;
  align-items: center;
  transition: background-color 0.6s ease-in;
}

.select-transparent{
  background-color: transparent!important;
  border:unset!important;
}

.currency-selector:hover{
  color: white!important;
  background-color: var(--fs-primary-color)!important;
}
.nav-bar-news{
  height: 30px;
  padding: 2px 30px;
  background-color: #f1f2f6;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>