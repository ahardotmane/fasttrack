<template>
  <div class="w-full mx-auto bg-white">
    <FAQItem
      v-for="(faq, index) in faqs"
      :key="index"
      :title="faq.title"
      :description="faq.description"
      :initially-expanded="faq.expanded || false"
    />
  </div>
</template>
  
  <script>
import FAQItem from '../common/FAQItem.vue'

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
  }
}
</script>