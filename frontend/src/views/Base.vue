<script setup lang="ts">
import { provide, ref, onMounted, onBeforeUnmount } from 'vue'
import SessionService from "@/services/common/SessionService";
import SideBar from "@/components/app/side-bar/SideBar.vue";
import RightsService from "@/services/business/RightsService";
import Notifications from '@/mixins/common/Notifications';

const opened = ref(true);
const hovered = ref(false);
const showMobileMenu = ref(false);
const isMobile = ref(false);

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
  if (!hovered.value) return;
  hovered.value = false;
}

const hoverSideBar = () => {
  if (hovered.value) return;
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

const updateIsMobile = () => {
  isMobile.value = window.innerWidth <= 768;
  if (isMobile.value) {
    opened.value = false;
  }
}

const toggleMobileMenu = () => {
  showMobileMenu.value = !showMobileMenu.value;
}

const hideMobileMenu = () => {
  if (isMobile.value) {
    showMobileMenu.value = false;
  }
}

onMounted(() => {
  updateIsMobile();
  window.addEventListener('resize', updateIsMobile);
});

onBeforeUnmount(() => {
  window.removeEventListener('resize', updateIsMobile);
});

provide('scrolling', scrolling);
provide('scrollBottom', scrollBottomEmitter);
</script>

<template>
  <div :class="{ 'full-page': true, 'bg-main': true, 'd-flex': true, 'closed': !opened, 'hovered': hovered }">
    <side-bar
      v-if="!isMobile || showMobileMenu"
      @item-clicked="hideMobileMenu"
    />
    <header class="ct-header d-flex">
      <div class="pre-header d-flex flex-center">
        <v-icon
          class="icon-header menu-icon"
          v-if="isMobile"
          @click="toggleMobileMenu"
        >mdi-menu-close</v-icon>
        <span class="title">{{ titlePage }}</span>
      </div>
      <div class="post-header d-flex flex-aligned gap-2">
        <Select 
          v-model="selectedLanguage"
          :options="languages" 
          optionLabel="name" 
          optionValue="code"
          :placeholder="$t('LANGUAGES.SELECT_PLACEHOLDER')" 
          class="language-chooser select-without-border"
          @update:modelValue="updateLocale"
        >
          <template #value="slotProps">
            <span 
                :class="`flag-icon flag-icon-${getFlagCode(slotProps.value)}`"
                style="font-size: 16px;"
              ></span>
          </template>
          <template #option="slotProps">
            <div class="flex items-center">
              <span 
                :class="`flag-icon flag-icon-${getFlagCode(slotProps.option.code)} mr-2`"
                style="font-size: 16px;"
              ></span>
              <span>{{ $t(slotProps.option.name) }}</span>
            </div>
          </template>
          <template #header>
            <div class="font-medium p-3">{{$t('LANGUAGES.AVAILABLE_LANGUAGES')}}</div>
          </template>
        </Select>
        <div @click="showAssets=true" v-if="hasRight('MANAGE_FILES')" class="notif-btn d-flex flex-center">
          <v-icon class="icon-header logout-icon">mdi-paperclip</v-icon>
        </div>
        <span @click="openPopover" class="pi pi-user user-popover"></span>
      </div>
    </header>
    <div id="main" ref="mainContainer" @scroll="handleScroll">
      <router-view></router-view>
    </div>
    <AssetDialog v-model="showAssets" v-if="hasRight('MANAGE_FILES')" />
    <Popover ref="op">
      <ul class="list-none user-popover-list p-0 m-0 flex flex-col">
        <router-link to="/profile/update">
          <li class="flex items-center gap-2 cursor-pointer rounded-border">
            <i class="pi pi-user"></i>
            <span>Update profile</span>
          </li>
        </router-link>
        <li class="flex items-center gap-2 cursor-pointer rounded-border logout-li" @click="logout">
          <i class="pi pi-sign-out"></i>
           <span>Logout</span>
          </li>
        </ul>
    </Popover>
  </div>
</template>

<script lang="ts">
import AssetDialog from '@/components/dialogs/AssetDialog.vue';

export default {
  mixins: [Notifications],
  components: {
    AssetDialog
  },
  data() {
    return {
      rightService: new RightsService(this),
      showAssets:false
    }
  },
  methods: {
    openPopover(event){
      this.$refs.op.toggle(event);
    },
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
            const body = response.data;
            this.setRights(body?.privileges??[]);
            this.setCurrentUsername(body?.username??null);
            this.fetchedRightsFinished();
            this.checkAccess();
          },
          onError: (error) => {},
          onComplete: () => {},
          beforeSend: () => {}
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
    $route(to, from) {
      this.checkAccess();
    }
  },
  errorCaptured(err, vm, info) {
    console.error(err, vm, info);
    return false;
  },
}
</script>

<style scoped>
@media (max-width: 768px) {

  .ct-header .title {
    font-size: 18px!important;
    margin-left: 5px!important;
  }

  .menu-icon {
    cursor: pointer;
    margin-left: 0.5rem !important;
  }
  
  .ct-header {
    left: 0 !important;
  }

  #main {
    margin-left: 0 !important;
    width: 100vw !important;
    margin-top: 50px;
    padding: 10px 5px 10px 5px;
    transition: margin-left 0.5s;
    overflow: auto;
    overflow-x: hidden;
  }

  .hovered {
    position: fixed;
    width: 100% !important;
    transition: ease-in-out 0.1s;
  }
}

.full-page {
  width: 100vw;
  height: 100vh;
}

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
  background: var(--fs-error-color);
  color: #fff;
}

.nv-btn {
  background-color: var(--fs-primary-color);
  border: 1px solid #E0E0E0;
  box-shadow: 0 0 2px #0000004a;
  margin-left: 5px;
}

.notif-btn {
  background-color: var(--fs-save-color);
}

.closed .ct-header {
  left: 70px;
}

.ct-header .title {
  font-size: 20px;
    margin-left: 16px;
}

.logout-icon {
  color: white;
}

.icon-header {
  font-size: 25px;
}

@media (width > 768px) {
  #main {
    width: calc(100% - 88px);
    margin-top: 50px;
    margin-left: 88px;
    padding: 10px 16px 16px 16px;
    transition: margin-left 0.5s;
    overflow: auto;
    overflow-x: hidden;
  }
  .closed #main {
    margin-left: 70px;
    width: calc(100% - 70px) !important;
  }
}

#main::-webkit-scrollbar {
  width: 10px;
}

#main::-webkit-scrollbar-thumb {
  background: #c4cfd8 !important;
  border-radius: 50px !important;
}
.user-popover{
  border:1px solid black;
  border-radius: 50%;
  cursor: pointer;
  padding: 5px;
}
.user-popover-list li span{
  font-size: smaller;
}
.user-popover-list li{
  padding-top: 7px;
  padding-bottom: 7px;
}
.user-popover-list li:not(:last-child) {
  border-bottom: 1px solid #b9b8b87e;
}
.user-popover-list li{
  color: black;
}
.user-popover-list li:hover{
  color: var(--fs-secondary-color-2);
}
.logout-li{
  color: var(--fs-error-color)!important;
}
.logout-li:hover{
  color: var(--fs-error-color-2)!important;
}
</style>