import { definePreset } from '@primevue/themes'
import Aura from '@primevue/themes/Aura'

export default definePreset(Aura, {
  semantic: {
    primary: {
      50: '{blue.50}',
      100: '{blue.100}',
      200: '{blue.200}',
      300: '{blue.300}',
      400: '{blue.400}',
      500: 'var(--fs-primary-color)',
      600: '{blue.600}',
      700: '{blue.700}',
      800: '{blue.800}',
      900: '{blue.900}',
      950: '{blue.950}'
    },
    secondary: {
      500: 'var(--fs-secondary-color-2)',
    },
    success: {
      500: 'var(--fs-succes-color)'
    },
    danger: {
      500: 'var(--fs-error-color)'
    },
    warning: {
      500: 'var(--fs-lux-color)'
    }
  }
})
