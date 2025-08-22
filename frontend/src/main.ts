import './assets/css/main.css'

import { createApp, h } from 'vue'
import { createPinia } from 'pinia'
import {createVuetify} from 'vuetify';
import ElementPlus from 'element-plus';
import * as components from 'vuetify/components'
import * as directives from 'vuetify/directives'
import Vue3Toasity, {toast } from 'vue3-toastify';
import Swal from 'sweetalert2';
import ECharts from 'vue-echarts'; 
import 'echarts';
import VueEasyLightbox from 'vue-easy-lightbox';
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate';

import App from './App.vue'
import router from './router'
import axiosPlugin from '@/plugins/axios-plugin';
import globalComponents from '@/components/ComponentRegistry';
import globalMixins from '@/mixins/MixinsRegistry';
import i18n from '@/plugins/i18n';
import PrimeVue from 'primevue/config';
import PrimeConfig from '@/plugins/prime-vue';

import ganttastic from '@infectoone/vue-ganttastic'
import AnimateOnScroll from 'primevue/animateonscroll';


const vuetify = createVuetify({
  components,
  directives,
})


function setAppConf(app) {
  const pinia = createPinia();
  pinia.use(piniaPluginPersistedstate)
  app.use(pinia)

  globalComponents.forEach((component) => {
      app.component(component.name, component.component);
  });

  globalMixins.forEach((mixin) => {
    app.mixin(mixin);
  });

  app.use(PrimeVue, {
  theme: {
    preset: PrimeConfig
  }
})

  app.use(vuetify)
  app.use(ElementPlus);
  app.use(axiosPlugin)
  app.use(i18n);
  //app.use(router);
  app.use(VueEasyLightbox);
  app.component('v-chart', ECharts);
  app.directive(AnimateOnScroll)


  app.use(
    Vue3Toasity,
    { 
        closeButton: true,
        containerClassName: 'toast-container-class',
        toastClassName: 'toast-class',
        bodyClassName: 'toast-body-class',
        progressClassName: 'progress-bar',
        autoClose: 4000,      
        style: {
          opacity: '1',
          userSelect: 'initial',
        },
        position: 'bottom-right',
  });

  app.use(ganttastic);

  app.config.globalProperties.$swal = Swal;

}

const app = createApp(App)
setAppConf(app)
const router_url = {value : '/'}
    //app.use(router(baseUrl));
app.use(router(router_url));
app.config.globalProperties.$indexHtml = true;

app.mount('#app')