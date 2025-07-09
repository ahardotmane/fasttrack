<template>
  <div class="d-flex flex flex-row login-form-container relative max-h-[100%] overflow-hidden">
    <!-- Form Container with Transition -->
    <div
      class="form-wrapper transition-all duration-700 ease-in-out"
      :class="isSignUp ? 'translate-x-full' : 'translate-x-0'"
    >
      <!-- Sign In Form -->
      <form
        v-if="!isSignUp"
        @submit.prevent="login"
        class="d-flex md:w-[50vw] md:rounded-r-[2rem] 2xl:rounded-r-[3rem] z-10 2xl:gap-15 flex-column login-form lg:text-sm 2xl:text-base"
      >
        <router-link to="/" class="text-center mt-auto">
          <large-logo class="mx-auto lg:scale-75 2xl:scale-125 w-fit" />
        </router-link>

        <h2 class="text-2xl font-bold text-center mb-6 text-gray-800 2xl:mt-2">Sign In</h2>

        <div class="field">
          <label for="username" class="block mb-2 font-medium w-fit">Username</label>
          <InputText
            id="username"
            v-model="username"
            type="text"
            class="w-full padding-field"
            :class="{ 'border-red-500': errors.username }"
            placeholder="Username"
            autofocus
            @focus="clearError('username')"
          />
          <span v-if="errors.username" class="text-red-500 text-sm">{{ errors.username }}</span>
        </div>

        <div class="field">
          <label for="password" class="block mb-2 font-medium w-fit">Password</label>
          <Password
            id="password"
            v-model="password"
            promptLabel="Choose a password"
            weakLabel="Too simple"
            mediumLabel="Average complexity"
            strongLabel="Complex password"
            class="w-full"
            inputClass="w-full padding-field"
            :class="{ 'border-red-500': errors.password }"
            @focus="clearError('password')"
          />
          <span v-if="errors.password" class="text-red-500 text-sm">{{ errors.password }}</span>
        </div>

        <Button
          label="Sign In"
          type="submit"
          class="w-full mt-2 mb-2 p-button-primary"
          :disabled="hasErrors"
        />

        <a
          class="mt-neg-link w-fit text-sm text-gray-600 hover:text-blue-500 mt-2"
          target="_blank"
          href="https://customan.2sales.eu/forgetPassword"
        >
          Forgot Password?
        </a>

        <div class="text-center mt-4 mb-auto">
          <span class="text-gray-600">Don't have an account? </span>
          <button
            type="button"
            @click="toggleForm"
            class="text-blue-500 hover:text-blue-700 font-medium transition-colors duration-200"
          >
            Sign Up
          </button>
        </div>
      </form>

      <!-- Sign Up Form -->
      <form
        v-if="isSignUp"
        @submit.prevent="signup"
        class="d-flex md:w-[50vw] max-md:ml-[-100%] md:rounded-l-[2rem] 2xl:rounded-l-[3rem] z-10 flex-column login-form signup-form lg:text-sm 2xl:text-base"
      >
        <router-link to="/" class="text-center mt-auto">
          <large-logo class="mx-auto lg:scale-75 2xl:scale-125 w-fit" />
        </router-link>

        <h2 class="text-2xl font-bold text-center mb-6 text-gray-800 2xl:mt-2">Sign Up</h2>

        <div class="field">
          <div class="flex flex-row gap-4">
            <div class="flex-1">
              <label for="firstName" class="block 2xl:mb-2 font-medium w-fit">First Name</label>
              <InputText
                id="firstName"
                v-model="firstName"
                type="text"
                class="w-full padding-field"
                :class="{ 'border-red-500': errors.firstName }"
                placeholder="First Name"
                @focus="clearError('firstName')"
              />
              <span v-if="errors.firstName" class="text-red-500 text-sm">{{
                errors.firstName
              }}</span>
            </div>
            <div class="flex-1">
              <label for="lastName" class="block 2xl:mb-2 font-medium w-fit">Last Name</label>
              <InputText
                id="lastName"
                v-model="lastName"
                type="text"
                class="w-full padding-field"
                :class="{ 'border-red-500': errors.lastName }"
                placeholder="Last Name"
                @focus="clearError('lastName')"
              />
              <span v-if="errors.lastName" class="text-red-500 text-sm">{{ errors.lastName }}</span>
            </div>
          </div>
        </div>

        <div class="field">
          <label for="email" class="block 2xl:mb-2 font-medium w-fit">Email</label>
          <InputText
            id="email"
            v-model="email"
            type="email"
            class="w-full padding-field"
            :class="{ 'border-red-500': errors.email }"
            placeholder="Email"
            @focus="clearError('email')"
          />
          <span v-if="errors.email" class="text-red-500 text-sm">{{ errors.email }}</span>
        </div>

        <div class="field">
          <label for="signupUsername" class="block 2xl:mb-2 font-medium w-fit">Username</label>
          <InputText
            id="signupUsername"
            v-model="signupUsername"
            type="text"
            class="w-full padding-field"
            :class="{ 'border-red-500': errors.signupUsername }"
            placeholder="Username"
            @focus="clearError('signupUsername')"
          />
          <span v-if="errors.signupUsername" class="text-red-500 text-sm">{{
            errors.signupUsername
          }}</span>
        </div>

        <div class="field">
          <label for="signupPassword" class="block 2xl:mb-2 font-medium w-fit">Password</label>
          <Password
            id="signupPassword"
            v-model="signupPassword"
            promptLabel="Choose a password"
            weakLabel="Too simple"
            mediumLabel="Average complexity"
            strongLabel="Complex password"
            class="w-full"
            inputClass="w-full padding-field"
            :class="{ 'border-red-500': errors.signupPassword }"
            @focus="clearError('signupPassword')"
          />
          <span v-if="errors.signupPassword" class="text-red-500 text-sm">{{
            errors.signupPassword
          }}</span>
        </div>

        <Button
          label="Sign Up"
          type="submit"
          class="w-full 2xl:mt-2 2xl:mb-2 p-button-primary"
          :disabled="hasErrors"
        />

        <div class="text-center mt-4 mb-auto">
          <span class="text-gray-600">Already have an account? </span>
          <button
            type="button"
            @click="toggleForm"
            class="text-blue-500 hover:text-blue-700 font-medium transition-colors duration-200"
          >
            Sign In
          </button>
        </div>
      </form>
    </div>

    <!-- Image Container with Transition -->
    <div
      class="max-md:hidden w-[100%] h-full image-container transition-all duration-700 ease-in-out"
      :class="isSignUp ? '-translate-x-full' : 'translate-x-0'"
    >
      <img
        v-if="!isSignUp"
        src="/public/login-img.jpg"
        class="absolute inset-0 object-cover h-full w-[60%] transition-all duration-700 ease-in-out"
        :class="isSignUp ? 'ml-[100%]' : 'ml-[40%]'"
      />
      <img
        v-if="isSignUp"
        src="/public/signup-img.jpg"
        class="absolute inset-0 object-cover h-full w-[60%] transition-all duration-700 ease-in-out"
        :class="isSignUp ? 'ml-[100%]' : 'ml-[40%]'"
      />
    </div>
  </div>
</template>
  
  <script>
import axios from 'axios'
import AuthService from '@/services/common/AuthService'
import { useAuth } from '@/stores/auth'
import { mapActions } from 'pinia'
import LargeLogo from '@/components/icons/common/LargeLogo.vue'
import InputText from 'primevue/inputtext'
import Password from 'primevue/password'
import Button from 'primevue/button'

export default {
  components: { LargeLogo, InputText, Password, Button },
  data() {
    return {
      // Sign In fields
      username: '',
      password: '',
      // Sign Up fields
      firstName: '',
      lastName: '',
      email: '',
      signupUsername: '',
      signupPassword: '',
      // Form state
      isSignUp: false,
      redirected: null,
      authService: new AuthService(this, axios, this.$router),
      // Error states
      errors: {
        username: '',
        password: '',
        firstName: '',
        lastName: '',
        email: '',
        signupUsername: '',
        signupPassword: ''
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
    validateSignIn() {
      this.errors.username = this.username.trim() ? '' : 'Username is required'
      this.errors.password = this.password.trim() ? '' : 'Password is required'
      return !this.errors.username && !this.errors.password
    },
    validateSignUp() {
      this.errors.firstName = this.firstName.trim() ? '' : 'First Name is required'
      this.errors.lastName = this.lastName.trim() ? '' : 'Last Name is required'
      this.errors.email = this.email.trim() ? '' : 'Email is required'
      this.errors.signupUsername = this.signupUsername.trim() ? '' : 'Username is required'
      this.errors.signupPassword = this.signupPassword.trim() ? '' : 'Password is required'
      return (
        !this.errors.firstName &&
        !this.errors.lastName &&
        !this.errors.email &&
        !this.errors.signupUsername &&
        !this.errors.signupPassword
      )
    },
    login() {
      if (this.validateSignIn()) {
        this.authService.login(this.username, this.password, this.redirected)
      }
    },
    signup() {
      if (this.validateSignUp()) {
        console.log('Signup attempt:', {
          firstName: this.firstName,
          lastName: this.lastName,
          email: this.email,
          username: this.signupUsername,
          password: this.signupPassword
        })
        // this.authService.signup(...)
      }
    },
    toggleForm() {
      this.isSignUp = !this.isSignUp
      // Clear errors when switching forms
      this.errors = {
        username: '',
        password: '',
        firstName: '',
        lastName: '',
        email: '',
        signupUsername: '',
        signupPassword: ''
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

.signup-form {
  border-radius: 3rem 0 0 3rem !important;
}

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
</style>