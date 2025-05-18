<template >
    <v-menu offset-y :close-on-content-click="false" activator="#menu-notification-activator">
      <v-card class="notification-model">
        <v-tabs v-model="tab" background-color="transparent" color="primary" grow>
            <v-tab>Unread</v-tab>
            <v-tab>Read</v-tab>
        </v-tabs>

        <div @scroll="onScroll" class="notif-content">
          <v-skeleton-loader v-if="loading" width="100%"
              type="article, actions"></v-skeleton-loader>
          <div v-text="'No Data found'" class="mt-4 mb-4 text-center primary--text font-large" v-if="contents?.length==0&&!refreshing&&!loading">
          </div>
          <div v-else class="ml-auto mr-2 mt-2">
              <CancelIconBtn class="ml-auto" icon="mdi-broom" v-if="!loading&&tab===0" @click="clearNotifications">
                  Mark all read
              </CancelIconBtn>
          </div>
          <v-divider class="mt-2 mb-2" v-if="tab==0&&!(contents?.length==0&&!refreshing&&!loading)"></v-divider>
          <template v-for="(item, index) in contents" :key="index">
              <v-list @click="navigate(item)" class="stylingListItem pointer w-100">
                  <div class="d-flex w-100">
                      <v-list-item class="w-100">
                        <v-list-item-title class="font-small" v-if="item.from">{{item.from.email}}</v-list-item-title>
                        <v-list-item-title class="font-small" v-else>VML Team</v-list-item-title>
                        <v-list-item-subtitle :class="{'subtitle-notif':currentExpand===index}">
                          {{item.message}}
                        </v-list-item-subtitle>
                        <template v-slot:append>
                          <div class="d-flex flex-column gap-10">
                            <v-btn icon size="x-small" v-if="tab==0&&!item.redirectTo" @click.stop="markRead(item.idMessage)">
                                <v-icon color="green" class="fz-16">mdi-check-all</v-icon>
                            </v-btn>
                            <v-btn icon size="x-small" v-if="currentExpand!==index" @click.stop="currentExpand=index">
                                <v-icon class="fz-16">mdi-chevron-double-down</v-icon>
                            </v-btn>
                            <v-btn icon size="x-small" v-if="currentExpand===index" @click.stop="currentExpand=null">
                                <v-icon class="fz-16">mdi-chevron-double-up</v-icon>
                            </v-btn>
                            <v-btn icon size="x-small" @click.stop="copyToClipBoard(item.toCopy?item.toCopy:item.message)">
                                <v-icon class="fz-16">mdi-content-copy</v-icon>
                            </v-btn>
                          </div>
                        </template>
                      </v-list-item>
                  </div>
                  <div class="d-flex w-100">
                      <small class="ml-auto mr-3">{{formatDate(item.createdAt)}}</small>
                  </div>
              </v-list>
              <v-divider v-if="index!==(contents.length-1)"></v-divider>
          </template>
          <v-list v-if="refreshing&&!loading">
              <v-list-item>
                  <v-progress-circular class="mx-auto w-100" :size="30" color="primary" indeterminate="true"></v-progress-circular>
              </v-list-item>
          </v-list>
      </div>
      </v-card>
    </v-menu>
</template>
<script>
import Notifications from '@/mixins/common/Notifications';
export default {
  mixins: [Notifications],
  data() {
    return {
      tab: null,
      loading: true,
      refreshing: false,
      pageDetails: null,
      register: false,
      num: 0,
      finished: true,
      page: 0,
      contents: [],
      selected: null,
      currentExpand: null
    }
  },
  methods: {
    onScroll({ target: { scrollTop, clientHeight, scrollHeight } }) {
      if (scrollTop + clientHeight >= (scrollHeight - 20)) {
        if (this.finished && !this.loading && !this.refreshing && this.pageDetails != null && (this.pageDetails.number + 1) < this.pageDetails.totalPages) {
          this.getData(this.tab, true)
        }
      }
    },
    navigate(item) {
      if (item.redirectTo) {
        window.location.href = item.redirectTo;

      }
    },
    clearNotifications() {
      this.alertService.clearNotifications({
        onSuccess: (response) => {
          this.alertNumber=0;
          this.contents = [];
        },
        onError: (error) => {
        },
        onComplete: () => {
        },
        beforeSend: () => { }
      });
    },
    markRead(id){
      this.alertService.markAsRead({
        onSuccess: (response) => {
          this.contents = this.contents.filter(e => e.idMessage !== id);
          this.alertNumber--;
        },
        onError: (error) => {
          
        },
        onComplete: () => {
        },
        beforeSend: () => { }
      },id);
    }
  },
  watch: {
    tab(newVal, old) {
      if (old != null && (this.loading || this.refreshing)) {
        return;
      }
      this.getData(this.tab);
    }
  }
}
</script>
<style lang="css" scoped>
    .clear-notif-btn {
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
  .subtitle-notif{
    display: block!important;
    overflow: visible!important;
    text-overflow: unset!important;
  }
</style>