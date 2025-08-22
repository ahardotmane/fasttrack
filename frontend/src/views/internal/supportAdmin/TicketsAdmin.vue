<template>
  <div v-if="loading" class="card tickets">
    <SkeletonTable :nbColumn="5"></SkeletonTable>
  </div>
  <div v-else class="card tickets">
    <div class="d-flex flex-column flex-md-row justify-content-between align-items-start ml-2 mb-2 mt-2">
        <FloatLabel variant="on" class="w-90 w-md-50 w-lg-30 mb-2">
            <IconField>
                <InputText v-model="filters.search" class="w-100" fluid size="small" />
                <InputIcon class="me-2">
                    <i class="mdi mdi-book-search-outline"></i>
                </InputIcon>
            </IconField>
            <label for="dd-research">{{$t('TICKETS.SEARCH_PLACEHOLDER')}}</label>
        </FloatLabel>
    </div>
    <Tabs v-model:value="valueList">
        <TabList>
            <Tab v-for="tab in tabs" :key="tab.title" :value="tab.value" @click="onTabChange(tab.value)">{{ tab.title }}</Tab>
        </TabList>
        <TabPanels>
            <TabPanel v-for="tab in tabs" :key="tab.content" :value="tab.value">
                <div class="table-wrapper">
                    <table class="table table-hover table-striped">
                        <thead>
                            <tr>
                                <th>{{ $t('TICKETS.TITLE') }}</th>
                                <th>{{ $t('GLOBAL.ADD_BY') }}</th>
                                <th>{{ $t('TICKETS.TYPE') }}</th>
                                <th>{{ $t('TICKETS.STATUS') }}</th>
                                <th>{{ $t('TICKETS.URGENT') }}</th>
                                <th>{{ $t('GLOBAL.ACTION') }}</th>
                            </tr>
                        </thead>
                        <tbody v-if="filterdTickets.length">
                            <tr v-for="(c, index) in paginatedTickets" :key="index">
                                <td>{{ c.title }}</td>
                                <td>{{ c.createdBy.lastName + ' ' + c.createdBy?.firstName }}</td>
                                <!--<td>
                                    {{ c?.description.slice(0, 25)}} 
                                    <a v-if="c?.description.length > 25" @click="openViewCommentDialog(c?.description)" class="link" style="cursor: pointer;"> 
                                        {{ $t('GLOBAL.SEE_MORE') }}</a>
                                </td>-->
                                <td><Tag :value="c.typeLabel" severity="info" class="mb-2" rounded></Tag></td>
                                <td><Tag :value="c.statusLabel"  severity="secondery" class="mb-2" rounded></Tag> </td>
                                <td><Tag :value="c.urgent ? $t('GLOBAL.YES') : $t('GLOBAL.NO')" :severity="c.urgent ? 'danger' : 'warn'" class="mb-2" rounded></Tag></td>
                                <td>
                                  <div class="icons-wrapper">
                                    <ConsultDetailBtn :size="30" @click="openTicketDetail(c.id)"></ConsultDetailBtn>
                                  </div>
                                </td>
                              </tr>
                            </tbody>
                            <tbody v-else>
                            <tr>
                                <td colspan="6">
                                    <div class="d-flex flex-center">
                                        <el-empty :description="$t('GLOBAL.NO_RECORD_FOUND')" />
                                    </div>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <PaginationComponent :total="filterdTickets.length" v-model="pagination" />
            </TabPanel>
        </TabPanels>
    </Tabs>
    <ViewFullText ref="viewTicketDescription"/>
  </div>
</template>

<script>
import {$t } from "@/plugins/i18n";
import SkeletonTable from "../CommonSkeleton/SkeletonTable.vue";
import ViewFullText from '../Dialog/ViewFullText.vue';
import TicketService from "@/services/business/TicketService";
import { paginateData } from "@/utils/globalFunctions.ts";

export default {
  name: 'TicketsAdmin',
  components:{ ViewFullText, SkeletonTable},
  data() {
    return {
        tickets: [],
        valueList: '0',
        tabs:[],
        pagination: {
            currentPage: 1,
            pageSize: 5,
        },
        filters: {
            search: ''
        },
        closedTickets: [],
        pendingTickets: [],
        canceledTickets: [],
        ticketService: new TicketService(this),
        viewTicketDescription: null,
        loading: false,
    };
  },
  computed:{
    filterdTickets() {
        return this.tabs[parseInt(this.valueList)].content.filter(ticket => {
            const searchTerm = this.filters.search.toLowerCase();
            return ticket.title.toLowerCase().includes(searchTerm) ||
                ticket.description.toLowerCase().includes(searchTerm) ||
                ticket.createdBy.firstName.toLowerCase().includes(searchTerm) ||
                ticket.createdBy.lastName.toLowerCase().includes(searchTerm) ||
                ticket.typeLabel.toLowerCase().includes(searchTerm) ||
                ticket.statusLabel.toLowerCase().includes(searchTerm);
        });
    },
    paginatedTickets() {
      return paginateData(this.filterdTickets, this.pagination.pageSize, this.pagination.currentPage);
    }
  }
  ,methods: {
    fetchTickets() {
      this.ticketService.getTickets({
        beforeSend() { this.loading = true},
        onSuccess: (response) => {
          this.tickets = response;
          this.closedTickets = this.tickets.filter(ticket => ticket.status === 'RESOLVED' || ticket.status === 'CLOSED');
          this.pendingTickets = this.tickets.filter(ticket => ticket.status !== 'RESOLVED' && ticket.status !== 'CANCELED' && ticket.status !== 'CLOSED');
          this.canceledTickets = this.tickets.filter(ticket => ticket.status === 'CANCELED');
          this.tabs = [
            { title: this.$t('TICKETS.RESOLVED'), content: this.closedTickets, value: '0' },
            { title: this.$t('TICKETS.PENDING'), content: this.pendingTickets, value: '1' },
            { title: this.$t('TICKETS.CANCELED'), content: this.canceledTickets, value: '2' }
          ];
        },
        onError: (error) => { }, 
        onComplete() {this.loading = false;}
      });
    },
    openViewCommentDialog(comment){
      this.$refs.viewTicketDescription.consultComment(comment, this.$t('TICKETS.DESCRIPTION'));  
    },
    onTabChange(value) {
      this.valueList = value;
    },
    openTicketDetail(idTicket){
      this.$router.push({ name: 'TicketDetail', params: { id: idTicket } });
    }
  }, created() {
    this.fetchTickets();
  }
}
</script>

<style scoped>
.card {
  border-radius: 0.5rem;
}

.tickets {
  max-width: 100%;
  padding: 2rem;
  font-family: sans-serif;
}

.icons-wrapper {
  display: flex;
  align-items: flex-start;
}
</style>