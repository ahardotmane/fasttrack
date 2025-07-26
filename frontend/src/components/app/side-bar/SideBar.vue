<script setup>
    import { ref } from 'vue';
    import SimpleSideBarLink from './SimpleSideBarLink.vue';
    import ParentSideBarLink from './ParentSideBarLink.vue';
    import navigation from '@/settings/navigation';
    
    const menu = ref(navigation);
    const isClosed = ref(true);
</script>

<template>
    <div class="side-bar" :class="{'closed': isClosed}" v-on:mouseover="isClosed=false" v-on:mouseleave="isClosed=true">
        <div class="side-bar-header">
            <div class="side-bar-img">
              <large-logo />
            </div>
            <div class="menu-icon" v-if="isMobile()">
              <v-icon @click="$emit('item-clicked')">mdi-menu-open</v-icon>
            </div>
        </div>
        <div class="side-bar-links-container">
            <template v-for="(link, key) in menu" :key="`tsd${key}`">
                <div v-if="showRole(link)" @click="$emit('item-clicked')">
                  <ParentSideBarLink :validate="showRole" v-if="link?.children?.length > 0" :link="link" :active="isRouteActive(link.children)" />
                  <SimpleSideBarLink v-else :link="link" />
                </div>
            </template>
        </div>
    </div>
</template>

<script>
export default {
  methods: {
    isRouteActive(children) {
      if (!children) return false;
      if (children?.filter(e => this.$route.path === e?.path)?.length > 0)
        return true;
      return false;
    },
    haveRight(list) {
      if (!list) return true;
      for (let el of list) {
        if (this.rightsList.includes(el))
          return true;
      }
      return false;
    },
    excludedRight(list) {
      if (!list) return false;
      for (let el of list) {
        if (this.rightsList.includes(el))
          return true;
      }
      return false;
    },
    showRole(el){
      return el.roles && (el.roles.length === 0 || this.haveRight(el?.roles)) && !this.excludedRight(el?.excludedRoles);
    },
    isMobile() {
      return window.innerWidth <= 768;
    }
  }
}
</script>

<style lang="css">
@media (max-width: 768px) {
  .side-bar {
    position: fixed;
    background-color: var(--fs-secondary-bg);
    color: var(--fs-secondary-color-1);
    z-index: 10002;
    height: 100vh !important;
    left: 0;
    top: 0;
    width: 100vw;
    box-shadow: 2px 0 5px rgba(0, 0, 0, 0.3);
    overflow: hidden;
    transition: width .6s ease;
  }
  .hovered .side-bar {
    position: fixed;
    width: 100% !important;
    transition: ease-in-out 0.1s;
  }
  .side-bar-links-container {
    width: 100%;
    overflow: hidden;
  }
  .side-bar-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 8px 12px;
  }
  .menu-icon {
    cursor: pointer;
    margin-right: 10px;
  }
  .side-bar-img img {
      max-width: 50%;
      margin-left: auto!important;
      margin-right: auto!important;
  }
}
@media (width> 768px){
  .side-bar {
    position: fixed;
    width: 290px;
    height: 100%;
    background-color: var(--fs-secondary-bg);
    color: var(--fs-secondary-color-1);
    z-index: 10002;
    box-shadow: 0 0 3px #0000005c;
    overflow: hidden;
    transition: width .6s ease;
  }
  .hovered .side-bar {
    position: fixed;
    width: 280px !important;
    transition: ease-in-out 0.1s;
  }
  .side-bar-links-container {
    width: 100%;
    height: calc(100vh - 100px);
    overflow: hidden;
  }
  .closed.side-bar {
    width: 88px;
  }
  .side-bar-img {
    height: 100px;
    display: flex;
    align-items: center;
    width: 100%;
    margin-top: 10px;
    margin-bottom: 15px;
  }
  .side-bar-img img {
      width: 200px;
      height: 100px;
      min-width: 200px;
      min-height: 100px;
      display: block;
  }
}
.side-bar:hover .side-bar-links-container {
  overflow-y: auto;
}
.side-bar-links-container::-webkit-scrollbar {
    width: 4px!important;
}
.side-bar-links-container::-webkit-scrollbar-thumb {
    background: #5f5f5f!important;
    border-radius: 10px!important;
}
.side-bar-links-container::-webkit-scrollbar-track {
    border-radius: 0!important;
}
</style>