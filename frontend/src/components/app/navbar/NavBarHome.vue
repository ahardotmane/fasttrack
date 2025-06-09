<template>
    <ButtonScrollTop />
    <nav class="nb-default w-100">
        <div class="nb-container d-flex flex-aligned mx-auto w-100">
            <div class="d-flex flex-aligned gap-10">
                <v-icon class="nb-menu" v-if="false&&this.$vuetify.display.smAndDown" @click="showMobile=!showMobile">
                    {{showMobile?'mdi-window-close':'mdi-menu'}}
                </v-icon>
                <router-link to="/home" class="nav-logo d-flex flex-center">
                    <img src="/logo.png" class="logo">
                </router-link>
            </div>
            <div class="nb-links-container" :class="{'mobile-nav':'this.$vuetify.display.smAndDown'}">
                <router-link to="/home" class="nb-link"><v-icon>mdi-home</v-icon> Home</router-link>
                <router-link to="/home" class="nb-link"><v-icon>mdi-map-marker-radius-outline</v-icon>Locations</router-link>
                <router-link to="/support" class="nb-link"><v-icon>mdi-star-shooting</v-icon> Reviews</router-link>

                <router-link v-if="!isWPPApp" to="/login" class="nb-link"> 
                    <v-icon>{{ sessionService.isAuthenticated() ? 'mdi-view-dashboard' : 'mdi-login-variant' }}</v-icon>
                    {{ sessionService.isAuthenticated()?'Dashboard':'Log in' }}
                </router-link>
                <router-link to="/support" class="nb-link"><v-icon>mdi-headset</v-icon> Contact us</router-link>
            </div>
            <router-link to="/support?demo=1" :class="{'hidden':hideLogin}">
                <outlined-btn type="primary" class="nav-btn">Get Demo</outlined-btn>
            </router-link>
        </div>
    </nav>
</template>
<script>
import SessionService from "@/services/common/SessionService";
import ButtonScrollTop from "@/components/app/ButtonScrollTop.vue";

export default{
    props:{
        hideLogin:{
            type:Boolean,
            default(){
                return false;
            }
        },
        
    },
    data() {
        return {
            sessionService:SessionService,
            showMobile:false
        }
    },
    components:{
        ButtonScrollTop
    }
}
</script>
<style>

.nb-menu{
    font-size: xxx-large;
}
.nb-container {
    max-width: 1200px !important;
    justify-content: space-between;
    padding: 15px 20px;
    height: 80px;
}
.nav-logo {
    color: #212121 !important;
    font-size: 20px;
    font-family: sans-serif;
    
}
.nav-logo-svg {
    width: 40px;
    height: 40px;
    margin-right: 5px;
}
.nav-logo-text {
    width: 80px;
    line-height: 22px;
    font-size: 18px;
    font-weight: 900;
}
.nb-link {
    font-weight: 600;
    color: #424242;
    margin: 10px;
}
.nb-link:hover {
    color: #D4AF37;
}
.nav-btn {
    width: 120px;
    margin-left: 10px;
    font-size: 15px;
}
a.router-link-active.nb-link {
  color: #D4AF37;
}
.logo{
    width: 170px;
}
</style>