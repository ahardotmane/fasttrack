<template>
  <div class="d-flex flex flex-row login-form-container relative max-h-[100%] overflow-hidden sign-up">
    <div class="return-btn-login">
      <GoBackBtn icon="mdi-home" route-name="Home"/>
    </div>
    <!-- Form Container with Transition -->
    <div class="form-wrapper transition-all duration-700 ease-in-out translate-x-full">
      <!-- Sign Up Form -->
      <form @submit.prevent="signup" class="d-flex md:w-[50vw] max-md:ml-[-100%]  z-10 flex-column login-form signup-form lg:text-sm 2xl:text-base">
        <router-link to="/" class="text-center mt-auto w-fit mx-auto">
          <large-logo class="mx-auto lg:scale-75 login-logo w-fit" />
        </router-link>

        <h2 class="text-2xl font-bold text-center mb-6 text-gray-800 2xl:mt-2">{{ $t('AUTH.SIGN_UP') }}</h2>

        <div class="field">
          <div class="flex flex-row gap-4">
            <div class="flex-1">
              <label for="firstName" class="block 2xl:mb-2 font-medium w-fit">{{ $t('AUTH.FIRST_NAME') }}</label>
              <InputText :invalid="!!errors.firstName"
                id="firstName"
                v-model="firstName"
                type="text"
                class="w-full padding-field"
                :class="{ 'border-red-500': errors.firstName }"
                :placeholder="$t('AUTH.FIRST_NAME_PLACEHOLDER')"
                @focus="clearError('firstName')"
              />
              <span v-if="errors.firstName" class="text-red-500 text-sm">{{
                errors.firstName
              }}</span>
            </div>
            <div class="flex-1">
              <label for="lastName" class="block 2xl:mb-2 font-medium w-fit">{{ $t('AUTH.LAST_NAME') }}</label>
              <InputText :invalid="!!errors.lastName"
                id="lastName"
                v-model="lastName"
                type="text"
                class="w-full padding-field"
                :class="{ 'border-red-500': errors.lastName }"
                :placeholder="$t('AUTH.LAST_NAME_PLACEHOLDER')"
                @focus="clearError('lastName')"
              />
              <span v-if="errors.lastName" class="text-red-500 text-sm">{{ errors.lastName }}</span>
            </div>
          </div>
        </div>

        <div class="field">
          <label for="email" class="block 2xl:mb-2 font-medium w-fit">{{ $t('AUTH.EMAIL') }}</label>
          <InputText :invalid="!!errors.email"
            id="email"
            v-model="email"
            type="text"
            class="w-full padding-field"
            :class="{ 'border-red-500': errors.email }"
            :placeholder="$t('AUTH.EMAIL_PLACEHOLDER')"
            @focus="clearError('email')"
          />
          <span v-if="errors.email" class="text-red-500 text-sm">{{ errors.email }}</span>
        </div>

        <div class="field">
          <label for="signupPassword" class="block 2xl:mb-2 font-medium w-fit">{{ $t('AUTH.PASSWORD') }}</label>
          <Password :invalid="!!errors.signupPassword"
            id="signupPassword"
            v-model="signupPassword"
            :promptLabel="$t('AUTH.PASSWORD_STRENGTH.PROMPT')"
            :weakLabel="$t('AUTH.PASSWORD_STRENGTH.WEAK')"
            :mediumLabel="$t('AUTH.PASSWORD_STRENGTH.MEDIUM')"
            :strongLabel="$t('AUTH.PASSWORD_STRENGTH.STRONG')"
            class="w-full"
            inputClass="w-full padding-field"
            :class="{ 'border-red-500': errors.signupPassword }"
            @focus="clearError('signupPassword')"
          />
          <span v-if="errors.signupPassword" class="text-red-500 text-sm">{{
            errors.signupPassword
          }}</span>
        </div>

        <div class="field">
          <label for="confirmPassword" class="block 2xl:mb-2 font-medium w-fit">{{ $t('AUTH.CONFIRM_PASSWORD') }}</label>
          <Password :invalid="!!errors.confirmPassword"
            id="confirmPassword"
            v-model="confirmPassword"
            :promptLabel="$t('AUTH.PASSWORD_STRENGTH.CONFIRM_PROMPT')"
            :weakLabel="$t('AUTH.PASSWORD_STRENGTH.WEAK')"
            :mediumLabel="$t('AUTH.PASSWORD_STRENGTH.MEDIUM')"
            :strongLabel="$t('AUTH.PASSWORD_STRENGTH.STRONG')"
            class="w-full"
            inputClass="w-full padding-field"
            :class="{ 'border-red-500': errors.confirmPassword }"
            @focus="clearError('confirmPassword')"
          />
          <span v-if="errors.confirmPassword" class="text-red-500 text-sm">{{
            errors.confirmPassword
          }}</span>
        </div>

        <Button :label="$t('AUTH.SIGN_UP')" type="submit" class="w-full 2xl:mt-2 2xl:mb-2 p-button-primary"/>
        <div class="text-center mt-4 mb-auto">
          <span class="text-gray-600">{{ $t('AUTH.ALREADY_HAVE_ACCOUNT') }} </span>
          <button type="button" @click="$router.push('/login')" class="text-blue-500 hover:text-blue-700 font-medium transition-colors duration-200  ml-2">
            {{ $t('AUTH.SIGN_IN') }}
          </button>
        </div>
      </form>
    </div>

    <!-- Image Container with Transition -->
    <div class="max-md:hidden w-[100%] h-full image-container transition-all duration-700 ease-in-out -translate-x-full">
      <img
        src="/signup-img.jpg"
        class="absolute inset-0 object-cover h-full w-[60%] transition-all duration-700 ease-in-out ml-[100%]"
      />
    </div>
  </div>
</template>
  
<script>
import AuthService from '@/services/common/AuthService'
import { useAuth } from '@/stores/auth'
import { mapActions } from 'pinia'
import LargeLogo from '@/components/icons/common/LargeLogo.vue'
import InputText from 'primevue/inputtext'
import Password from 'primevue/password'
import Button from 'primevue/button'
import ValidationFunctions from '@/mixins/functions/ValidationFunctions';

export default {
  mixins:[ValidationFunctions],
  components: { LargeLogo, InputText, Password, Button },
  data() {
    return {
      // Sign In fields
      password: '',
      // Sign Up fields
      firstName: '',
      lastName: '',
      email: '',
      signupPassword: '',
      confirmPassword: '',
      // Form state
      redirected: null,
      authService: new AuthService(this, this.$router),
      // Error states
      errors: {
        password: '',
        firstName: '',
        lastName: '',
        email: '',
        signupPassword: '',
        confirmPassword: ''
      }
    }
  },
  computed: {
    hasErrors() {
      return Object.values(this.errors).some((error) => error !== '')
    }
  },
  methods: {
    clearError(field) {
      this.errors[field] = ''
    },
    validateEmail(email) {
      const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
      return emailRegex.test(email)
    },
    validateSignUp() {
      const t = (key) => this.$t(key);
      this.errors = {
          firstName: '',
          lastName: '',
          email: '',
          signupPassword: '',
          confirmPassword: ''
      };
      if (!this.firstName.trim()) this.errors.firstName = t('AUTH.VALIDATION.FIRST_NAME_REQUIRED');
      if (!this.lastName.trim()) this.errors.lastName = t('AUTH.VALIDATION.LAST_NAME_REQUIRED');
      if (!this.email.trim()) this.errors.email = t('AUTH.VALIDATION.EMAIL_REQUIRED');
      if (!this.signupPassword.trim()) this.errors.signupPassword = t('AUTH.VALIDATION.PASSWORD_REQUIRED');
      if (!this.confirmPassword.trim()) this.errors.confirmPassword = t('AUTH.VALIDATION.CONFIRM_PASSWORD_REQUIRED');

      if (!this.errors.email && !this.validateEmail(this.email)) {
        this.errors.email = t('AUTH.VALIDATION.EMAIL_INVALID');
      }

      if (!this.errors.signupPassword && !this.checkPasswordStrength(this.signupPassword)) {
        this.errors.signupPassword = t('AUTH.VALIDATION.PASSWORD_WEAK');
      }

      if (!this.errors.signupPassword && !this.errors.confirmPassword && this.signupPassword !== this.confirmPassword) {
        this.errors.confirmPassword = t('AUTH.VALIDATION.PASSWORDS_NOT_MATCH');
      }

      return Object.values(this.errors).every((err) => !err);
    },
    signup() {
      if (this.validateSignUp()) {
        this.authService.signUp(this.redirected, {
          firstName: this.firstName,
          lastName: this.lastName,
          email: this.email,
          rawPassword: this.signupPassword
        });
      }
    },
    ...mapActions(useAuth, ['getRedirection'])
  },
  created() {
    this.redirected = this.getRedirection()
  },
  beforeEnter: (to, from, next) => {}
}
</script>
  
<style lang="css" scoped>
.mt-neg-link {
  margin-top: -10px;
  color: #212121;
}

.login-form-container {
  min-height: 100vh;
  background: #eff3f6;
  position: relative;
}

.form-wrapper {
  display: flex;
  width: 50vw;
  position: relative;
  z-index: 10;
}

.padding-field {
  @apply 2xl:p-3 bg-white lg:text-sm 2xl:text-base placeholder:lg:text-sm placeholder:2xl:text-base;
}

.login-form {
  min-width: 400px;
  width: 100%;
  overflow: hidden;
  background: #fff;
  padding: 24px 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  border: 1px solid #f5f5f5;
}

/* .signup-form {
  border-radius: 3rem 0 0 3rem !important;
} */

.field {
  margin-bottom: 1.5rem;
}

.p-button-primary {
  background-color: #3b82f6;
  border: none;
  padding: 0.75rem;
  font-size: 1.1rem;
  border-radius: 0.5rem;
  transition: background-color 0.3s ease;
}

.p-button-primary:hover {
  background-color: #2563eb;
}

.p-button-primary:disabled {
  background-color: #93c5fd;
  cursor: not-allowed;
}

.image-container {
  position: absolute;
  right: 0;
  top: 0;
  height: 100%;
}

.image-container img {
  transition: all 0.7s ease-in-out;
}

/* Responsive adjustments */
@media (max-width: 768px) {
  .form-wrapper {
    width: 100vw;
  }

  .login-form {
    border-radius: 0 !important;
    min-width: 100%;
  }
}

/* Ensure PrimeVue Password component input matches InputText styling */
:deep(.p-password input) {
  width: 100%;
}

.login-logo{
  max-width: 500px!important;
}

.return-btn-login {
    position: absolute;
    z-index: 100;
    top: 10px;
    left:10px;
}

.sign-up .return-btn-login {
    right:10px;
    left: unset!important;
}
</style>