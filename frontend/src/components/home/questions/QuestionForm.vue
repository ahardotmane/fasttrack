<template>
  <div class="flex flex-col lg:flex-row w-[80%] lg:w-full 2xl:w-[90%] lg:px-[2rem] mx-auto h-fit gap-y-10 lg:gap-x-6">
    <!-- Main Content Area -->
    <div class="lg:w-[70%] lg:mr-[32%] flex flex-col gap-y-10">
      <h1 class="mx-auto mt-10">{{ $t('CONTACT.TITLE') }}</h1>
      <h2 class="mx-auto -mt-6 font-normal text-lg">{{ $t('CONTACT.SUBTITLE') }}</h2>

      <!-- Contact Information Container - Fixed Sidebar on Desktop -->
    <ContactCard class="lg:fixed lg:right-4 lg:top-6 lg:w-[30%] lg:my-[6rem]"/>
      
      <h1 class="mx-auto">{{ $t('CONTACT.FORM.TITLE') }}</h1>
      <div class="flex flex-col gap-2 w-full">
        <div class="flex flex-row gap-6 w-full">
          <div class="d-flex flex-column w-full gap-2">
            <FloatLabel variant="on" class="w-full">
              <InputText id="first_name" v-model="formData.firstName" class="w-full" :invalid="!!errors.firstName" @focus="clearError('firstName')"/>
              <label for="first_name">{{ $t('CONTACT.FORM.FIRST_NAME') }}</label>
            </FloatLabel>
            <small v-if="errors.firstName" class="text-red-600 text-sm">{{ errors.firstName }}</small>
          </div>

          <div class="d-flex flex-column w-full gap-2">
            <FloatLabel variant="on" class="w-full">
              <InputText id="last_name" v-model="formData.lastName" class="w-full" :invalid="!!errors.lastName" @focus="clearError('lastName')"/>
              <label for="last_name">{{ $t('CONTACT.FORM.LAST_NAME') }}</label>
            </FloatLabel>
            <small v-if="errors.lastName" class="text-red-600 text-sm">{{ errors.lastName }}</small>
          </div>
        </div>

        <FloatLabel variant="on" class="w-full">
          <InputText id="title" v-model="formData.title" class="w-full" :invalid="!!errors.email" @focus="clearError('title')"/>
          <label for="title">{{ $t('CONTACT.FORM.TITLE_LABEL') }}</label>
        </FloatLabel>
        <small v-if="errors.title" class="text-red-600 text-sm">{{ errors.title }}</small>

        <FloatLabel variant="on" class="w-full">
          <InputText id="email" v-model="formData.email" class="w-full" :invalid="!!errors.email" @focus="clearError('email')"/>
          <label for="email">{{ $t('CONTACT.FORM.EMAIL') }}</label>
        </FloatLabel>
        <small v-if="errors.email" class="text-red-600 text-sm">{{ errors.email }}</small>

        <FloatLabel variant="on" class="w-full">
          <Textarea :invalid="!!errors.question"
            id="question" @focus="clearError('question')"
            v-model="formData.question"
            rows="5"
            cols="30"
            style="resize: none"
            class="w-full"
          />
          <label for="question">{{ $t('CONTACT.FORM.QUESTION') }}</label>
        </FloatLabel>
        <small v-if="errors.question" class="text-red-600 text-sm">{{ errors.question }}</small>

        <Button :loading="loading" class="mt-4" severity="success" @click="submitContactForm">{{ $t('CONTACT.FORM.SUBMIT') }}</Button>
      </div>
      <h1 class="text-black text-3xl font-bold">{{ $t('CONTACT.FAQ.TITLE') }}</h1>
      <div class="w-full mx-auto bg-white">
        <FAQItem
          v-for="(faq, index) in translatedFAQs"
          :key="index"
          :title="faq.title"
          :description="faq.description"
          :initially-expanded="faq.expanded || false"
        />
      </div>
    </div>

    
  </div>
</template>
    
<script>
import FAQItem from '../services-details/common/FAQItem.vue';
import ValidationFunctions from '@/mixins/functions/ValidationFunctions';
import ContactService from '@/services/business/ContactService'
import NotificationService from '@/services/common/NotificationService';
import ContactCard from '@/components/home/questions/ContactCard.vue'

export default {
  mixins:[ValidationFunctions],
  components: {
    FAQItem,
    ContactCard
  },
  data() {
    return {
      contactService: new ContactService(this),
      formData: {
        firstName: '',
        lastName: '',
        email: '',
        question: '',
        title: ''
      },
      errors: {
        firstName: '',
        lastName: '',
        email: '',
        question: '',
        title: ''
      },
      loading:false,
      faqKeys: [
        {
          titleKey: 'CONTACT.FAQ.ITEMS.WHAT_IS_VIP.TITLE',
          descriptionKey: 'CONTACT.FAQ.ITEMS.WHAT_IS_VIP.DESCRIPTION',
          expanded: true
        },
        {
          titleKey: 'CONTACT.FAQ.ITEMS.DIFFERENCE.TITLE',
          descriptionKey: 'CONTACT.FAQ.ITEMS.DIFFERENCE.DESCRIPTION'
        },
        {
          titleKey: 'CONTACT.FAQ.ITEMS.INCLUDED.TITLE',
          descriptionKey: 'CONTACT.FAQ.ITEMS.INCLUDED.DESCRIPTION'
        }
      ]
    }
  },
  computed: {
    translatedFAQs() {
      return this.faqKeys.map(faq => ({
        title: this.$t(faq.titleKey),
        description: this.$t(faq.descriptionKey),
        expanded: faq.expanded
      }))
    }
  },
  methods: {
    clearError(field) {
      this.errors[field] = ''
    },
    submitContactForm(){
      if(this.validateContactForm()){
        this.contactService.sendContact({
          beforeSend: () => {this.loading=true;},
          onSuccess: (response) => {
            NotificationService.success(this.$t("CONTACT.FORM.DONE_OPERATION"));
          },
          onError: (error) => {},
          onComplete: () => {this.loading=false;}
        },this.formData)
      }
    },
    validateContactForm() {
        const t = (key) => this.$t(key);

        // Reset errors
        this.errors = {
            firstName: '',
            lastName: '',
            email: '',
            question: '',
            title: ''
        };

        // Required fields
        if (!this.formData.firstName?.trim()) this.errors.firstName = t('CONTACT.FORM.VALIDATION.FIRST_NAME_REQUIRED');
        if (!this.formData.lastName?.trim()) this.errors.lastName = t('CONTACT.FORM.VALIDATION.LAST_NAME_REQUIRED');
        if (!this.formData.email?.trim()) this.errors.email = t('CONTACT.FORM.VALIDATION.EMAIL_REQUIRED');
        if (!this.formData.title?.trim()) this.errors.title = t('CONTACT.FORM.VALIDATION.TITLE_REQUIRED');
        if (!this.formData.question?.trim()) this.errors.question = t('CONTACT.FORM.VALIDATION.QUESTION_REQUIRED');

        // Email format check
        if (!this.errors.email && !this.checkEmail(this.formData.email)) {
            this.errors.email = t('CONTACT.FORM.VALIDATION.EMAIL_INVALID');
        }

        // Return true if no errors
        return Object.values(this.errors).every((err) => !err);
    }
  }
}
</script>

<style>
</style>