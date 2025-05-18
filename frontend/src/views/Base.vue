<script setup lang="ts">
import { provide, ref } from 'vue'
import SessionService from "@/services/common/SessionService";
import SideBar from "@/components/app/side-bar/SideBar.vue";

const opened = ref(true);
const hovered = ref(false);

const logout = () => {
  SessionService.destroySession();
}
const toggleSideBar = () => {
  opened.value = !opened.value;
}
const getIcon = (icon: string) => {
  if (!icon) return "mdi-checkbox-blank-circle-outline";
  return icon;
}
const blurSideBar = () => {
  if (hovered.value == false) return;
  hovered.value = false;
}
const hoverSideBar = () => {
  if (hovered.value === true) return;
  hovered.value = true;
}

const scrollBottomEmitter = ref(null);
const scrolling = ref(null);

const mainContainer = ref(null);

const handleScroll = () => {
  const el = mainContainer.value;
  const remainingScroll = el.scrollHeight - (el.scrollTop + el.clientHeight);
  if (remainingScroll <= 10) {
    scrollBottomEmitter.value && scrollBottomEmitter.value();
  }
  scrolling.value && scrolling.value();
}
provide('scrolling', scrolling);

provide('scrollBottom', scrollBottomEmitter);

</script>
<template>
  <div :class="{ 'full-page': true, 'bg-main': true, 'd-flex': true, 'closed': !opened, 'hovered': hovered }">
    <side-bar />
    <header class="ct-header d-flex">
      <div class="pre-header d-flex flex-center">
        <span class="ml-4 title">{{ titlePage }}</span>
      </div>
      <div class="post-header d-flex gap-15">
        <div id="menu-notification-activator" class="notif-btn d-flex flex-center">
          <v-badge :content="0" color="error" size="x-large">
            <v-icon class="icon-header logout-icon">mdi-bell</v-icon>
          </v-badge>
        </div>
        <div @click="logout" class="logout-btn d-flex flex-center">
          <v-icon class="icon-header logout-icon">mdi-logout</v-icon>
        </div>
      </div>
      <NotificationsContent />
    </header>
    <div id="main" ref="mainContainer" @scroll="handleScroll">
      <router-view></router-view>
    </div>
  </div>
</template>
<script lang="ts">
import axios from 'axios';
import RightsService from "@/services/business/RightsService";
import NotificationsContent from '@/components/common/NotificationsContent.vue';
import Notifications from '@/mixins/common/Notifications';
import { truncate } from 'fs';
//import this.$router from '@/this.$router';

export default {
  mixins: [Notifications],
  components: {
    NotificationsContent
  },
  data() {
    return {
      rightService: new RightsService(this, axios)
    }
  },
  methods: {
    checkAccess() {
      let rightsCheck = this.$router.currentRoute.value.meta?.roles;
      if (typeof rightsCheck === 'function') {
        if (!rightsCheck(this.rights)) {
          this.$router.push({ name: 'AccessDenied' });
          return;
        }
      }
    },
    fetRights() {
      (async () => {
        await this.rightService.getRights({
          onSuccess: (response) => {
            this.setRights(response.data);
            this.fetchedRightsFinished();
            this.checkAccess();
          },
          onError: (error) => {
          },
          onComplete: () => {
          },
          beforeSend: () => {
          }
        });
      })();
    },
    setTitle() {
      if (this.titlePage)
        document.title = this.titlePage;
      else
        document.title = 'Fast Track';
    }
  },
  beforeMount() {
    this.setTitle();
  },
  created() {
    this.fetRights();
  },
  watch: {
    titlePage() {
      this.setTitle();
    },
    $route(to, from){
      this.checkAccess();
    }
  },
  errorCaptured(err, vm, info) {
    console.error(err, vm, info);
    return false;
  },
}
</script>
<style lang="css" scoped>
.no-side-bar{
  margin-left: 0px!important;
  width: 100%!important;
}
.no-side-bar-header{
  left: 0!important;
}
.title {
  font-size: larger !important;
}


.full-page {
  width: 100vw;
  height: 100vh;
}

/*.ct-header {
    justify-content: space-between;
    align-items: center;
    background-color: #0a47ed;
    color: white;
    transition: left 0.5s;
    position: fixed;
    right: 0;
    left: 220px;
    height: 50px;
    padding: 0em 1.3em 0em 0em;
    box-sizing: border-box;
    z-index: 101;
}*/

.ct-header {
  justify-content: space-between;
  align-items: center;
  background-color: #ffffff;
  color: #212121;
  transition: left 0.5s;
  position: fixed;
  right: 0;
  left: 88px;
  height: 50px;
  padding: 0em 1.3em 0em 0em;
  box-sizing: border-box;
  z-index: 101;
  border-bottom: 1px solid #E0E0E0;
  box-shadow: 0 0 2px #0000004a;
}


.logout-btn,
.nv-btn,
.notif-btn {
  gap: 10px;
  width: fit-content;
  padding: 0 5px;
  height: 35px;
  font-weight: 700;
  border-radius: 8px;
  transition: box-shadow .2s ease-in;
  text-transform: uppercase;
  cursor: pointer;
  background: #f44336;
  color: #fff;
}


.nv-btn {
  background-color: var(--fs-primary-color);
  border: 1px solid #E0E0E0;
  box-shadow: 0 0 2px #0000004a;
  margin-left: 5px;
}


.notif-btn {
  background-color: #146b63;
}

.closed .ct-header {
  left: 70px;
}

.ct-header .title {
  font-size: 20px;
}


/*.icon-header {
    font-size: 40px;
}*/

/*.logout-icon {
    color: rgb(244, 67, 54);
    caret-color: rgb(244, 67, 54)
}*/

.logout-icon {
  color: white;
}

.icon-header {
  font-size: 25px;
}

#menu {
  margin-top: 25px;
}

#menu>ul>li {
  padding: 15px 5px 15px 10px;
  border-bottom: 1.5px solid #4e5159;
  box-sizing: border-box;
  transition: ease-in-out 0.3s;
  list-style-type: none;
  margin: 0;
  cursor: pointer;
  justify-content: space-between;
  align-items: center;
  display: flex;
}

#main {
  width: calc(100% - 88px);
  margin-top: 50px;
  margin-left: 88px;
  padding: 10px 16px 16px 16px;
  -moz-transition: margin-left 0.5s;
  -o-transition: margin-left 0.5s;
  -webkit-transition: margin-left 0.5s;
  transition: margin-left 0.5s;
  overflow: auto;
  overflow-x: hidden;
}

.closed #main {
  margin-left: 70px;
  width: calc(100% - 70px) !important;
}

#menu>ul>li:hover .menu-title {
  -moz-transition: padding-left 0.3s;
  -o-transition: padding-left 0.3s;
  -webkit-transition: padding-left 0.43s;
  transition: padding-left 0.3s;
  padding-left: 10px;
}

#menu>ul>li:hover,
.sub-els>li:hover {
  color: #2399e5 !important;
}

.menu-title span {
  margin-left: 5px;
}

#menu>ul>li,
.sub-els>li {
  color: white;
}

#menu>ul>li.active,
.sub-els>li.active {
  color: #2399e5 !important;
}

.sub-els li {
  padding: 7px 0px 7px 10px;
  box-sizing: border-box;
  transition: ease-in-out 0.3s;
  list-style-type: none;
  cursor: pointer;
}

#menu>ul>li:hover .menu-title,
.sub-els>li:hover .menu-title {
  -moz-transition: padding-left 0.3s;
  -o-transition: padding-left 0.3s;
  -webkit-transition: padding-left 0.43s;
  transition: padding-left 0.3s;
  padding-left: 10px;
}

.sub-els span {
  font-size: 15px;
}

.sub-els {
  padding-left: 2px;
  background-color: #2e3035;
  animation: fadeInOut 0.5s;
  transition: opacity 0.5s ease-in-out;
}


#main::-webkit-scrollbar {
  width: 10px;
}

#main::-webkit-scrollbar-thumb {
  background: #c4cfd8 !important;
  border-radius: 50px !important;
}

@keyframes fadeInOut {
  from {
    opacity: 0;
  }

  to {
    opacity: 1;
  }
}
</style>@/services/business/RightsService