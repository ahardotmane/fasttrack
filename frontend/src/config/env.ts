//export const BASE_URL = ""
export const BASE_URL = import.meta.env.VITE_REST_URL || `${window.location.origin}`
export const R2_URL = import.meta.env.VITE_R2_URL
export const AIRLINES_URL = import.meta.env.VITE_AIRLINES_URL

