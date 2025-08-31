<template lang="">
    <div class="lg:overflow-y-auto bg-gray-50 rounded-lg p-6 border border-gray-200">
      <h3 v-if="!hideText" class="text-lg font-semibold mb-4 text-gray-800">{{ $t('CONTACT.GENERAL_INFO.TITLE') }}</h3>
      <p v-if="!hideText" class="text-gray-600 mb-6 text-sm">
        {{ $t('CONTACT.GENERAL_INFO.DESCRIPTION') }}
      </p>
      
      <!-- Display dynamic address if available -->
      <div v-if="settings?.address&&!booking" class="relative mb-3 p-2 bg-blue-50 rounded-lg border border-blue-200 flex">
        <div class="flex items-center gap-2 mb-1 mx-auto">
          <svg class="w-4 h-4 text-blue-600" fill="currentColor" viewBox="0 0 20 20">
            <path fill-rule="evenodd" d="M5.05 4.05a7 7 0 119.9 9.9L10 18.9l-4.95-4.95a7 7 0 010-9.9zM10 11a2 2 0 100-4 2 2 0 000 4z" clip-rule="evenodd"/>
          </svg>
          <span class="font-medium text-blue-800 ">{{ settings?.address }}</span>
        </div>
      </div>
      
      <div class="flex flex-col sm:flex-row lg:flex-col gap-4 mb-4">
        <!-- Phone Button -->
        <button  v-if="!booking"
          @click="makePhoneCall"
          class="flex items-center justify-center gap-3 bg-red-50 hover:bg-red-100 transition-colors duration-200 px-4 py-3 rounded-lg border border-red-200 flex-1"
        >
          <div class="w-8 h-8 bg-red-500 rounded flex items-center justify-center">
            <svg class="w-4 h-4 text-white" fill="currentColor" viewBox="0 0 20 20">
              <path d="M2 3a1 1 0 011-1h2.153a1 1 0 01.986.836l.74 4.435a1 1 0 01-.54 1.06l-1.548.773a11.037 11.037 0 006.105 6.105l.774-1.548a1 1 0 011.059-.54l4.435.74a1 1 0 01.836.986V17a1 1 0 01-1 1h-2C7.82 18 2 12.18 2 5V3z"/>
            </svg>
          </div>
          <span class="font-medium text-gray-800">
            {{ settings?.phone || $t('CONTACT.PHONE_NUMBER') }}
          </span>
        </button>
        
        <!-- Email Button -->
        <button 
          @click="sendEmail"
          class="flex items-center justify-center gap-3 bg-blue-50 hover:bg-blue-100 transition-colors duration-200 px-4 py-3 rounded-lg border border-blue-200 flex-1"
        >
          <div class="w-8 h-8 bg-blue-500 rounded flex items-center justify-center">
            <svg class="w-4 h-4 text-white" fill="currentColor" viewBox="0 0 20 20">
              <path d="M2.003 5.884L10 9.882l7.997-3.998A2 2 0 0016 4H4a2 2 0 00-1.997 1.884z"/>
              <path d="M18 8.118l-8 4-8-4V14a2 2 0 002 2h12a2 2 0 002-2V8.118z"/>
            </svg>
          </div>
          <span class="font-medium text-gray-800">
            {{ settings?.email || $t('CONTACT.EMAIL') }}
          </span>
        </button>
      </div>
      
      <!-- WhatsApp Button -->
      <button 
        @click="openWhatsApp"
        class="w-full flex items-center justify-center gap-3 bg-green-50 hover:bg-green-100 transition-colors duration-200 px-4 py-3 rounded-lg border border-green-200"
      >
        <svg class="w-6 h-6 text-green-600" fill="currentColor" viewBox="0 0 24 24">
          <path d="M17.472 14.382c-.297-.149-1.758-.867-2.03-.967-.273-.099-.471-.148-.67.15-.197.297-.767.966-.94 1.164-.173.199-.347.223-.644.075-.297-.15-1.255-.463-2.39-1.475-.883-.788-1.48-1.761-1.653-2.059-.173-.297-.018-.458.13-.606.134-.133.298-.347.446-.52.149-.174.198-.298.298-.497.099-.198.05-.371-.025-.52-.075-.149-.669-1.612-.916-2.207-.242-.579-.487-.5-.669-.51-.173-.008-.371-.01-.57-.01-.198 0-.52.074-.792.372-.272.297-1.04 1.016-1.04 2.479 0 1.462 1.065 2.875 1.213 3.074.149.198 2.096 3.2 5.077 4.487.709.306 1.262.489 1.694.625.712.227 1.36.195 1.871.118.571-.085 1.758-.719 2.006-1.413.248-.694.248-1.289.173-1.413-.074-.124-.272-.198-.57-.347m-5.421 7.403h-.004a9.87 9.87 0 01-5.031-1.378l-.361-.214-3.741.982.998-3.648-.235-.374a9.86 9.86 0 01-1.51-5.26c.001-5.45 4.436-9.884 9.888-9.884 2.64 0 5.122 1.03 6.988 2.898a9.825 9.825 0 012.893 6.994c-.003 5.45-4.437 9.884-9.885 9.884m8.413-18.297A11.815 11.815 0 0012.05 0C5.495 0 .16 5.335.157 11.892c0 2.096.547 4.142 1.588 5.945L.057 24l6.305-1.654a11.882 11.882 0 005.683 1.448h.005c6.554 0 11.89-5.335 11.893-11.893A11.821 11.821 0 0020.885 3.488"/>
        </svg>
        <span class="font-medium text-gray-800">{{ $t('CONTACT.WHATSAPP') }}</span>
      </button>
    </div>
</template>
<script>
export default {
    props:{
      hideText:{
        type:Boolean,
        default:false
      },
      booking:{
        type:Boolean,
        default:false
      }
    }
}
</script>
<style lang="">
    
</style>