<template >
    <div class="d-flex flex-center login-form-container">
        <form @submit.prevent="login" class="d-flex w-25 gap-15 flex-column login-form">
            <router-link to="/" class="text-center">
              <large-logo />
            </router-link>
            <input v-model="username" type="text" class="form-control" placeholder="Username" autofocus="true"/>
            <input v-model="password" type="password" class="form-control" placeholder="Password"/>
            <PrimaryBtn class="w-100 mt-1 mb-1" type="submit">
                Login
            </PrimaryBtn>
            <a class="mt-neg-link" target="_blank" href="https://customan.2sales.eu/forgetPassword">Forgot Password ?</a>
        </form>
    </div>
</template>
<script>
import axios from 'axios';
import AuthService from "@/services/common/AuthService";
import { useAuth } from '@/stores/auth';
import { mapActions} from 'pinia';
import LargeLogo from '@/components/icons/common/LargeLogo.vue'
export default {
  components: { LargeLogo },
    data(){
        return{
            username:"",
            password:"",
            redirected:null,
            authService:new AuthService(this,axios,this.$router)
        }
    },
    methods:{
        login(){
            this.authService.login(this.username,this.password,this.redirected);
        },
        ...mapActions(useAuth,['getRedirection'])
    },
    created() {
        this.redirected = this.getRedirection();
    },
    beforeEnter: (to, from, next) => {
        
    }
}
</script>
<style lang="css" scoped>
    .mt-neg-link{
        margin-top: -15px;
        color: #212121;
    }
    .login-form-container {
      min-height: 100vh;
      background: #eff3f6;
    }
    .login-form {
      min-width: 370px;
      overflow: hidden;
      background: #fff;
      padding: 18px 15px;
      border-radius: 8px;
      box-shadow: 0 0 2px #0000001f;
      border: 1px solid #F5F5F5;
    }
</style>