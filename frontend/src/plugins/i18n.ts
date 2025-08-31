import { createI18n } from 'vue-i18n'
import en from '@/locales/en'
import fr from '@/locales/fr'
import es from '@/locales/es'

const AVAILABLE_LANGUAGES = ['en','es','fr'] 

const messages = {
  en,
  fr,
  es
}

const browserLang = navigator.language?.split('-')?.[0];

const userLocale = AVAILABLE_LANGUAGES.includes(browserLang) ? browserLang : 'en';

const i18n = createI18n({
  legacy: false,
  locale: localStorage.getItem('selectedLanguage') || userLocale,
  fallbackLocale: 'en',
  messages
})

export const $t = i18n.global.t

export default i18n
