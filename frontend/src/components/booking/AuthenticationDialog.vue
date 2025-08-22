<template>
  <Dialog v-model:visible="visible" modal class="w-full max-w-md">
    <template #header>
      <div class="flex justify-center w-full">
        <TabView v-model:activeIndex="activeTabIndex" class="w-full">
          <TabPanel :header="$t('AUTH.SIGN_IN')"></TabPanel>
          <TabPanel :header="$t('AUTH.SIGN_UP')"></TabPanel>
        </TabView>
      </div>
    </template>

    <!-- Sign In Form -->
    <div v-if="activeTabIndex === 0" class="p-2 space-y-4">
      <div>
        <InputText v-model="formSignIn.username" :placeholder="$t('AUTH.EMAIL')" class="w-full" />
        <small v-if="errors.username" class="text-red-500">{{ errors.username }}</small>
      </div>
      <div>
        <Password v-model="formSignIn.password" :placeholder="$t('AUTH.PASSWORD')" fluid :feedback="false" class="w-full" />
        <small v-if="errors.password" class="text-red-500">{{ errors.password }}</small>
      </div>
      <Button :disabled="loading" :label="$t('AUTH.SIGN_IN')" class="w-full mt-2" @click="handleSignIn" />
    </div>

    <!-- Sign Up Form -->
    <div v-else class="p-2 space-y-4">
      <div>
        <InputText v-model="formSignUp.firstName" :placeholder="$t('AUTH.FIRST_NAME')" class="w-full" />
        <small v-if="errors.firstName" class="text-red-500">{{ errors.firstName }}</small>
      </div>
      <div>
        <InputText v-model="formSignUp.lastName" :placeholder="$t('AUTH.LAST_NAME')" class="w-full" />
        <small v-if="errors.lastName" class="text-red-500">{{ errors.lastName }}</small>
      </div>
      <div>
        <InputText v-model="formSignUp.email" :placeholder="$t('AUTH.EMAIL')" class="w-full" />
        <small v-if="errors.email" class="text-red-500">{{ errors.email }}</small>
      </div>
      <div>
        <Password v-model="formSignUp.rawPassword" :placeholder="$t('AUTH.PASSWORD')" fluid :feedback="false" class="w-full" />
        <small v-if="errors.rawPassword" class="text-red-500">{{ errors.rawPassword }}</small>
      </div>
      <div>
        <Password v-model="formSignUp.confirmPassword" :placeholder="$t('AUTH.CONFIRM_PASSWORD')" fluid :feedback="false" class="w-full" />
        <small v-if="errors.confirmPassword" class="text-red-500">{{ errors.confirmPassword }}</small>
      </div>
      <Button :disabled="loading" :label="$t('AUTH.SIGN_UP')" class="w-full mt-2" @click="handleSignUp" />
    </div>
  </Dialog>
</template>

<script>
import AuthService from '@/services/common/AuthService';

export default {
  name: 'AuthDialog',
  data() {
    return {
      authService: new AuthService(this, this.$router),
      visible: false,
      activeTabIndex: 0,
      formSignIn: {
        username: '',
        password: ''
      },
      formSignUp: {
        firstName: '',
        lastName: '',
        email: '',
        rawPassword: '',
        confirmPassword: ''
      },
      errors: {},
      loading:false
    }
  },
  methods: {
    open(){
        this.visible = true;
    },
    validateEmail(email) {
      return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)
    },
    checkPasswordStrength(password) {
      return password.length >= 6
    },
    validateSignIn() {
      const t = (k) => this.$t(k)
      this.errors = { username: '', password: '' }
      if (!this.formSignIn.username.trim()) this.errors.username = t('AUTH.VALIDATION.USERNAME_REQUIRED')
      if (!this.formSignIn.password.trim()) this.errors.password = t('AUTH.VALIDATION.PASSWORD_REQUIRED')
      return Object.values(this.errors).every((err) => !err)
    },
    validateSignUp() {
      const t = (k) => this.$t(k)
      this.errors = {
        firstName: '',
        lastName: '',
        email: '',
        rawPassword: '',
        confirmPassword: ''
      }
      if (!this.formSignUp.firstName.trim()) this.errors.firstName = t('AUTH.VALIDATION.FIRST_NAME_REQUIRED')
      if (!this.formSignUp.lastName.trim()) this.errors.lastName = t('AUTH.VALIDATION.LAST_NAME_REQUIRED')
      if (!this.formSignUp.email.trim()) this.errors.email = t('AUTH.VALIDATION.EMAIL_REQUIRED')
      if (!this.formSignUp.rawPassword.trim()) this.errors.rawPassword = t('AUTH.VALIDATION.PASSWORD_REQUIRED')
      if (!this.formSignUp.confirmPassword.trim()) this.errors.confirmPassword = t('AUTH.VALIDATION.CONFIRM_PASSWORD_REQUIRED')

      if (!this.errors.email && !this.validateEmail(this.formSignUp.email)) {
        this.errors.email = t('AUTH.VALIDATION.EMAIL_INVALID')
      }
      if (!this.errors.rawPassword && !this.checkPasswordStrength(this.formSignUp.rawPassword)) {
        this.errors.rawPassword = t('AUTH.VALIDATION.PASSWORD_WEAK')
      }
      if (!this.errors.rawPassword && !this.errors.confirmPassword && this.formSignUp.rawPassword !== this.formSignUp.confirmPassword) {
        this.errors.confirmPassword = t('AUTH.VALIDATION.PASSWORDS_NOT_MATCH')
      }
      return Object.values(this.errors).every((err) => !err)
    },
    handleSignIn() {
      if (this.validateSignIn()) {
        this.authService.loginNoRedirect({
            beforeSend:()=>{
                this.loading = true;
            },
            onComplete:()=>{
                this.loading = false;
            },
            onSuccess:(data)=>{
                this.visible = false;
            },
            onError:(err)=>{
            
            }
        },this.formSignIn);
      }
    },
    handleSignUp() {
      if (this.validateSignUp()) {
        this.authService.signUpNoRedirect({
            beforeSend:()=>{
                this.loading = true;
            },
            onComplete:()=>{
                this.loading = false;
            },
            onSuccess:(data)=>{
                this.visible = false;
            },
            onError:(err)=>{
            
            }
        },this.formSignUp);
      }
    }
  }
}
</script>
