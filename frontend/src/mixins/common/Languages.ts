import {AVAILABLE_LANGUAGES} from '@/globalvars/languages';

export default{
    data() {
        return {
            selectedLanguage: this.getStoredLanguage(),
            languages: AVAILABLE_LANGUAGES
        }
    },
    methods: {
        getStoredLanguage() {
            const storedLanguage = localStorage.getItem('selectedLanguage')
            return storedLanguage || this.$i18n.locale || 'en'
        },
        saveLanguageToStorage(language) {
            localStorage.setItem('selectedLanguage', language)
        },
        initializeLanguage() {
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
            return language ? this.$t(language.name) : code
        },

        getFlagCode(languageCode) {
            // Map language codes to flag codes
            const flagMap = {
                'en': 'gb', // English -> Great Britain flag
                'fr': 'fr'  // French -> France flag
            }
            return flagMap[languageCode] || languageCode
        }
    },
    watch:{
        selectedLanguage(newVal) {
            this.$i18n.locale = newVal
            this.saveLanguageToStorage(newVal)
        }
    }
}