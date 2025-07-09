<template>
  <div class="flex flex-col w-[80%] 2xl:w-[60%] mx-auto h-fit gap-y-10">
    <h1 class="mx-auto mt-10">Contact Us</h1>
    <h2 class="mx-auto -mt-6 font-normal text-lg">Our multilingual team is ready to assist 24/7</h2>
    
    <!-- Contact Information Container -->
    <div class="bg-gray-50 rounded-lg p-6 border border-gray-200">
      <h3 class="text-lg font-semibold mb-4 text-gray-800">For general information</h3>
      <p class="text-gray-600 mb-6 text-sm">
        We will be happy to answer any questions that you may have and provide you with a quote for the services of your choosing.
      </p>
      
      <div class="flex flex-col sm:flex-row gap-4 mb-4">
        <!-- Phone Button -->
        <button 
          @click="makePhoneCall"
          class="flex items-center justify-center gap-3 bg-red-50 hover:bg-red-100 transition-colors duration-200 px-4 py-3 rounded-lg border border-red-200 flex-1"
        >
          <div class="w-8 h-8 bg-red-500 rounded flex items-center justify-center">
            <svg class="w-4 h-4 text-white" fill="currentColor" viewBox="0 0 20 20">
              <path d="M2 3a1 1 0 011-1h2.153a1 1 0 01.986.836l.74 4.435a1 1 0 01-.54 1.06l-1.548.773a11.037 11.037 0 006.105 6.105l.774-1.548a1 1 0 011.059-.54l4.435.74a1 1 0 01.836.986V17a1 1 0 01-1 1h-2C7.82 18 2 12.18 2 5V3z"/>
            </svg>
          </div>
          <span class="font-medium text-gray-800">+1 855 575 98 47</span>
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
          <span class="font-medium text-gray-800">reservations@usvipservices.com</span>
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
        <span class="font-medium text-gray-800">Contact us via WhatsApp</span>
      </button>
    </div>
    
    <h1 class="mx-auto">Confused? Ask Our Team Your Question.</h1>
    <div class="flex flex-row gap-6 w-full">
      <FloatLabel variant="on" class="w-full">
        <InputText id="first_name" v-model="value3" class="w-full" />
        <label for="first_name">First Name</label>
      </FloatLabel>
      <FloatLabel variant="on" class="w-full">
        <InputText id="last_name" v-model="value3" class="w-full" />
        <label for="last_name">Last Name</label>
      </FloatLabel>
    </div>
    <FloatLabel variant="on" class="w-full">
      <InputText id="email" v-model="value3" class="w-full" />
      <label for="email">Email</label>
    </FloatLabel>
    <FloatLabel variant="on" class="w-full">
      <Textarea
        id="question"
        v-model="value3"
        rows="5"
        cols="30"
        style="resize: none"
        class="w-full"
      />
      <label for="question">Your Question</label>
    </FloatLabel>
    <h1 class="text-black text-3xl font-bold">Frequently Asked Questions</h1>
    <div class="w-full mx-auto bg-white">
      <FAQItem
        v-for="(faq, index) in faqs"
        :key="index"
        :title="faq.title"
        :description="faq.description"
        :initially-expanded="faq.expanded || false"
      />
    </div>
  </div>
</template>
    
<script>
import FAQItem from '../services-details/common/FAQItem.vue'

export default {
  components: {
    FAQItem
  },
  data() {
    return {
      faqs: [
        {
          title: 'What is VIP Airport Meet & Greet service?',
          description: `
              <p class="mb-4">VIP Airport Meet & Greet service offers travelers personalized assistance and expedited procedures at the airport.</p>
              <p><strong>Personalized Greeting:</strong> Professional greeter meets you at arrival.</p>
              <p><strong>Fast Track Security:</strong> Expedited security checkpoints.</p>
            `,
          expanded: true
        },
        {
          title:
            'What is the difference between Meet & Greet, VIP Salon, and VIP Private Suite services?',
          description: `
              <p><strong>Meet & Greet:</strong> Basic personalized assistance.</p>
              <p><strong>VIP Salon:</strong> Includes lounge access.</p>
              <p><strong>VIP Private Suite:</strong> Premium private facilities.</p>
            `
        },
        {
          title: 'What is included in VIP Airport Meet & Assist?',
          description: 'Comprehensive support services for a seamless airport experience.'
        }
      ]
    }
  },
  methods: {
    makePhoneCall() {
      window.open('tel:+18555759847', '_self')
    },
    sendEmail() {
      window.open('mailto:reservations@usvipservices.com', '_self')
    },
    openWhatsApp() {
      // You can customize the WhatsApp message here
      const message = encodeURIComponent('Hello, I would like to inquire about your VIP services.')
      const phoneNumber = '18555759847' // Replace with actual WhatsApp number
      window.open(`https://wa.me/${phoneNumber}?text=${message}`, '_blank')
    }
  }
}
</script>

<style>
</style>