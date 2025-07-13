import { createI18n } from 'vue-i18n'
import en from '@/locales/en'
import fr from '@/locales/fr'

const messages = {
  en,
  fr
}

const userLocale = navigator.language.startsWith('fr') ? 'fr' : 'en'

const i18n = createI18n({
  legacy: false,
  locale: localStorage.getItem('selectedLanguage') || userLocale,
  fallbackLocale: 'en',
  messages
})

export const $t = i18n.global.t

export default i18n
