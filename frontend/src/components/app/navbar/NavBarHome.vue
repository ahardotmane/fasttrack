<template>
    <div>
        <ButtonScrollTop />
        <nav class="nb-default w-100">
            <div class="nb-container d-flex flex-aligned mx-auto w-100">
                <div class="d-flex flex-aligned gap-10">
                    <!-- Mobile Menu Button -->
                    <v-icon 
                        class="nb-menu" 
                        v-if="$vuetify.display.smAndDown" 
                        @click="showMobile = !showMobile"
                    >
                        {{ showMobile ? 'mdi-window-close' : 'mdi-menu' }}
                    </v-icon>
                    
                    <!-- Logo -->
                    <router-link to="/home" class="nav-logo d-flex flex-center">
                        <img src="/logo.png" class="logo">
                    </router-link>
                </div>
                
                <!-- Desktop Navigation -->
                <div 
                    class="nb-links-container" 
                    :class="{ 'mobile-nav': $vuetify.display.smAndDown }"
                    v-if="!$vuetify.display.smAndDown"
                >
                    <router-link to="/home" class="nb-link">
                        <v-icon>mdi-home</v-icon> Home
                    </router-link>
                    <router-link to="/home" class="nb-link">
                        <v-icon>mdi-map-marker-radius-outline</v-icon> Locations
                    </router-link>
                    <router-link to="/support" class="nb-link">
                        <v-icon>mdi-star-shooting</v-icon> Reviews
                    </router-link>
                    <router-link v-if="!isWPPApp" to="/login" class="nb-link"> 
                        <v-icon>{{ sessionService.isAuthenticated() ? 'mdi-view-dashboard' : 'mdi-login-variant' }}</v-icon>
                        {{ sessionService.isAuthenticated() ? 'Dashboard' : 'Log in' }}
                    </router-link>
                    <router-link to="/support" class="nb-link">
                        <v-icon>mdi-headset</v-icon> Contact us
                    </router-link>
                </div>
                
                <!-- Desktop Login Button -->
                <router-link 
                    to="/support?demo=1" 
                    :class="{ 'hidden': hideLogin }"
                    v-if="!$vuetify.display.smAndDown"
                >
                    <outlined-btn type="primary" class="nav-btn">Login</outlined-btn>
                </router-link>
            </div>
        </nav>
        
        <!-- Mobile Sidebar Overlay -->
        <div 
            v-if="showMobile && $vuetify.display.smAndDown" 
            class="mobile-overlay"
            @click="showMobile = false"
        ></div>
        
        <!-- Mobile Sidebar -->
        <div 
            class="mobile-sidebar"
            :class="{ 'mobile-sidebar-open': showMobile && $vuetify.display.smAndDown }"
        >
            <div class="mobile-sidebar-header">
                <img src="/logo.png" class="mobile-logo">
                <v-icon @click="showMobile = false" class="mobile-close">
                    mdi-window-close
                </v-icon>
            </div>
            
            <div class="mobile-sidebar-content">
                <router-link 
                    to="/home" 
                    class="mobile-link"
                    @click="showMobile = false"
                >
                    <v-icon>mdi-home</v-icon>
                    <span>Home</span>
                </router-link>
                
                <router-link 
                    to="/home" 
                    class="mobile-link"
                    @click="showMobile = false"
                >
                    <v-icon>mdi-map-marker-radius-outline</v-icon>
                    <span>Locations</span>
                </router-link>
                
                <router-link 
                    to="/support" 
                    class="mobile-link"
                    @click="showMobile = false"
                >
                    <v-icon>mdi-star-shooting</v-icon>
                    <span>Reviews</span>
                </router-link>
                
                <router-link 
                    v-if="!isWPPApp" 
                    to="/login" 
                    class="mobile-link"
                    @click="showMobile = false"
                >
                    <v-icon>{{ sessionService.isAuthenticated() ? 'mdi-view-dashboard' : 'mdi-login-variant' }}</v-icon>
                    <span>{{ sessionService.isAuthenticated() ? 'Dashboard' : 'Log in' }}</span>
                </router-link>
                
                <router-link 
                    to="/support" 
                    class="mobile-link"
                    @click="showMobile = false"
                >
                    <v-icon>mdi-headset</v-icon>
                    <span>Contact us</span>
                </router-link>
                
                <!-- Mobile Login Button -->
                <router-link 
                    to="/support?demo=1" 
                    :class="{ 'hidden': hideLogin }"
                    @click="showMobile = false"
                >
                    <outlined-btn type="primary" class="mobile-login-btn">Login</outlined-btn>
                </router-link>
            </div>
        </div>
    </div>
</template>

<script>
import SessionService from "@/services/common/SessionService";
import ButtonScrollTop from "@/components/app/ButtonScrollTop.vue";

export default {
    props: {
        hideLogin: {
            type: Boolean,
            default() {
                return false;
            }
        },
    },
    data() {
        return {
            sessionService: SessionService,
            showMobile: false
        }
    },
    components: {
        ButtonScrollTop
    },
    // Close mobile menu when route changes
    watch: {
        $route() {
            this.showMobile = false;
        }
    }
}
</script>

<style>
.nb-menu {
    font-size: xxx-large;
    cursor: pointer;
    color: #424242;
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

.logo {
    width: 170px;
}

/* Mobile Sidebar Styles */
.mobile-overlay {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: rgba(0, 0, 0, 0.5);
    z-index: 998;
}

.mobile-sidebar {
    position: fixed;
    top: 0;
    left: -300px;
    width: 280px;
    height: 100%;
    background: white;
    z-index: 999;
    transition: left 0.3s ease;
    box-shadow: 2px 0 10px rgba(0, 0, 0, 0.1);
}

.mobile-sidebar-open {
    left: 0;
}

.mobile-sidebar-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 20px;
    border-bottom: 1px solid #e0e0e0;
}

.mobile-logo {
    width: 140px;
}

.mobile-close {
    font-size: 24px;
    color: #424242;
    cursor: pointer;
}

.mobile-sidebar-content {
    padding: 20px 0;
}

.mobile-link {
    display: flex;
    align-items: center;
    padding: 15px 20px;
    color: #424242;
    text-decoration: none;
    font-weight: 600;
    transition: background-color 0.3s ease;
}

.mobile-link:hover {
    background-color: #f5f5f5;
    color: #D4AF37;
}

.mobile-link.router-link-active {
    color: #D4AF37;
    background-color: #f5f5f5;
}

.mobile-link .v-icon {
    margin-right: 15px;
}

.mobile-login-btn {
    width: 240px;
    margin: 20px 20px 0 20px;
    font-size: 15px;
}

/* Hide desktop nav on mobile */
@media (max-width: 959px) {
    .nb-links-container {
        display: none;
    }
}
</style>