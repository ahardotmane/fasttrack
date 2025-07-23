<!--
<template>
  <div class="card users">
    <div class="table-wrapper" v-if="users.length">
        <table class="table table-hover table-striped table-bordered">
        <thead>
            <tr>
              <th>{{ $t('USER.LASTNAME') }}</th>
              <th>{{ $t('USER.FIRSTNAME') }}</th>
              <th>{{ $t('USER.PHONE') }}</th>
              <th>{{ $t('USER.EMAIL') }}</th>
              <th>{{ $t('USER.ROLE') }}</th>
              <th>{{ $t('USER.STATUT') }}</th>
            </tr>
        </thead>
        <tbody>
            <tr v-for="(user, index) in paginatedUsers" :key="index">
            <td>{{ user.lastname }}</td>
            <td>{{ user.firstname }}</td>
            <td>{{ user.phone }}</td>
            <td>{{ user.email }}</td>
            <td>
                <span v-for="(role, k) in user.roles" :key="k">
                    <CommentBtn :text="role?.name" hasComment /> &nbsp;
                </span>
            </td>
            <td>
                <ActiveBtn 
                :class="user.active ? 'fa-check-circle' : 'fa-times-circle'" :isActive="user.active ? true : false"
                @update:activate="desactivateActivate(index)"/>
            </td>
            </tr>
        </tbody>
        </table> 
        <PaginationComponent :total="users?.length" v-model="pagination" />
    </div>
    <p v-else>{{ $t('GLOBAL.EMPTY') }}</p>
</div>
</template>


<script>
import { paginateData } from "@/utils/globalFunctions.ts";
import notificationService from '@/services/common/NotificationService'

export default {
  name: 'UserTable',
  emits: ['update:activate'],
  data() {
    return {
      pagination: {
        currentPage: 1,
        pageSize: 5
      },
      users: [
        { lastname: 'toto', firstname: 'Imad', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true, roles: [{code: 'ADMIN', name: 'Admin'},{code: 'SUPERADMIN', name: 'Admin owner'}]},
        { lastname: 'toto', firstname: 'Yassir', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: false , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Amine', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true , roles: [{code: 'ADMIN', name: 'Admin'}]},
        { lastname: 'toto', firstname: 'Naouafel', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: false , roles: [{code: 'ADMIN', name: 'Admin'}]},
        { lastname: 'toto', firstname: 'Youness', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: false , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Anouar', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: false , roles: [{code: 'SUPPORT', name: 'Support'}]},
        { lastname: 'toto', firstname: 'Hicham', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: false , roles: [{code: 'ADMIN', name: 'Admin'}]},
        { lastname: 'toto', firstname: 'Zakaria', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: false , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Yassine', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Lamine', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Naoual', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Lamia', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Youssra', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Karim', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: true , roles: [{code: 'USER', name: 'Normal user'}]},
        { lastname: 'toto', firstname: 'Kate', phone: '0708080902', email: 'user@gmail.com', createdAt: '2024-12-01', active: false , roles: [{code: 'USER', name: 'Normal user'}]},
      ],
      tableColumns:[
        'LASTNAME','FIRSTNAME', 'PHONE', 'EMAIL', 'STATUT', 'ROLE'
      ]
    };
  },
  computed: {
    paginatedUsers() {
      return paginateData(this.users, this.pagination.pageSize, this.pagination.currentPage);
    }
  },
  methods: {
    desactivateActivate(index) {
      console.log('before:' , this.paginatedUsers[index]);

      const text = this.paginatedUsers[index].active
        ? this.$t('USER.CONFIRM_DESACTIVATE_USER')
        : this.$t('USER.CONFIRM_ACTIVATE_USER');

      notificationService.confirm(text, {
        done: () => {
          this.paginatedUsers[index].active = !this.paginatedUsers[index].active;
          console.log('after:' , this.paginatedUsers[index]);
        },
        cancel: () => {
          notificationService.inform(this.$t('GLOBAL.CANCEL'));
        },
      });      
    }
  }/*,
  mounted() {
    console.log('USERS:', users);
  }*/
};

</script>


<style scoped>

.users {
  max-width: 100%;
  padding: 1rem;
  font-family: sans-serif;
}

.rating-filter-wrapper {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  margin-bottom: 1.5rem;
}

.rating-filter-wrapper label {
  font-weight: bold;
}

#rating-filter {
  width: 100%;
  padding: 0.5rem;
  font-size: 0.7rem;
  border-radius: 6px;
  border: 1px solid var(--fs-silver-color);
  background-color: var(--fs-lightGrey-color);
}

#rating-filter option, select {
  color: var(--fs-jetBlack-color) !important;
  font-weight: bold;
}

.table-wrapper {
  overflow-x: auto;
}

.review-table {
  width: 100%;
  border-collapse: collapse;
  min-width: 500px;
}

.review-table th, .review-table td {
  border: 1px solid var(--fs-lightGrey-color);
  padding: 0.75rem;
  text-align: left;
  vertical-align: top;
}

.review-table th {
  background-color: var(--fs-bg-color);
  font-weight: bold;
}

@media (min-width: 600px) {
  .rating-filter-wrapper {
    flex-direction: row;
    align-items: center;
    gap: 1rem;
  }

  #rating-filter {
    width: auto;
  }
}
</style>
-->

<template>
 <!-- <div v-if="showFilterCard" class="card users filter">
    <div class="table">
      <div class="row">
        <div class="col">
          <input v-model="filters.lastname" class="form-control" :placeholder="$t('USER.LASTNAME')"/>
        </div>
        <div class="col">
          <input v-model="filters.firstname" class="form-control" :placeholder="$t('USER.FIRSTNAME')"/>
        </div>
      </div>
      
      <div class="row">
        <div class="col">
          <input v-model="filters.phone" class="form-control" :placeholder="$t('USER.PHONE')"/>
        </div>
        <div class="col">
          <input v-model="filters.email" class="form-control" :placeholder="$t('USER.EMAIL')"/>
        </div>
      </div>

      <div class="row">
        <div class="col">
          <input v-model="filters.role" class="form-control" :placeholder="$t('ROLE.NAME')"/>
        </div>
        <div class="col">
          <select v-model="filters.active" class="form-control">
            <option value="">{{ $t('GLOBAL.ALL') }}</option>
            <option :value="true">{{ $t('GLOBAL.ACTIVE') }}</option>
            <option :value="false">{{ $t('GLOBAL.DESACTIVE') }}</option>
          </select>
        </div>
      </div>
    </div>
    <div class="actions">
      <FilterIcon class="mr-2" :text="$t('GLOBAL.CLOSE')" @click="hideFilterCard"></FilterIcon>
    </div>
  </div>
-->
  <div class="card users">
    <div class="actions">
      <!--<FilterIcon v-if="!showFilterCard" class="mr-2" :text="$t('GLOBAL.SEARCH')" @click="showFilterCard = true"></FilterIcon>-->
      <AddUserIcon :text=" $t('USER.ADD')" @click="openAddUserDialog" />
    </div>
  
    <div class="table-wrapper">
      <table class="table table-hover table-striped table-bordered">
        <thead>
          <tr>
            <th>{{ $t('USER.LASTNAME') }}</th>
            <th>{{ $t('USER.FIRSTNAME') }}</th>
            <th>{{ $t('USER.PHONE') }}</th>
            <th>{{ $t('USER.EMAIL') }}</th>
            <th>{{ $t('USER.ROLE') }}</th>
            <th>{{ $t('USER.STATUT') }}</th>
          </tr>
          <tr>
            <th><InputText v-model="filters.lastname"  fluid :placeholder="$t('USER.LASTNAME')"/></th>
            <th><InputText v-model="filters.firstname" fluid :placeholder="$t('USER.FIRSTNAME')"/></th>
            <th><InputText v-model="filters.phone" fluid :placeholder="$t('USER.PHONE')"/></th>
            <th><InputText v-model="filters.email" fluid :placeholder="$t('USER.EMAIL')"/></th>
            <th><Select v-model="filters.role" size="small" :options="availableRoles" optionLabel="name" showClear fluid class="w-full"></Select></th>
            <th><Select v-model="filters.active" size="small" :options="active" optionLabel="name" fluid class="w-full"></Select></th>
          </tr>
        </thead>
        <tbody v-if="filteredUsers.length">
          <tr v-for="(user, index) in paginatedUsers" :key="index">
            <td>{{ user.lastName }}</td>
            <td>{{ user.firstName }}</td>
            <td>{{ user.phone }}</td>
            <td>{{ user.email }}</td>
            <td>
              <span v-for="(role, k) in user.roles" :key="k" class='pl-2'>
                <Tag :value="role?.name" severity="info" class="mb-2"></Tag>
              </span>
            </td>
            <td>
              <div class="icons-wrapper">
                <ActiveBtn
                  :class="user.active ? 'mdi-check-circle' : 'mdi-close'"
                  :isActive="user.active"
                  @update:activate="desactivateActivate(index)"
                />
                <EditIcon :size="30" @click="openEditUserDialog(user)" />
              </div>
            </td>
          </tr>
        </tbody>
        <tbody v-else>
          <tr>
              <td colspan="6">
                <p>{{ $t('GLOBAL.NO_RECORD_FOUND') }}</p>
              </td>
          </tr>
        </tbody>
      </table>
      <PaginationComponent :total="filteredUsers.length" v-model="pagination" />
    </div>

    <AddUserDialog
      ref="dialogRef"
      :roles="availableRoles"
      @add="handleAddUser"
      @update="handleUpdateUser"
    />

  </div>
</template>

<script>
import { paginateData } from "@/utils/globalFunctions.ts";
import notificationService from '@/services/common/NotificationService'
import AddUserDialog from "../Dialog/AddUserDialog.vue";
import {$t } from "@/plugins/i18n"
import UsersService from "@/services/business/UsersService";
import RoleService from "@/services/business/RoleService";

export default {
  name: 'UserTable',
  components: {AddUserDialog},
  emits: ['update:activate', 'add', 'update'],
  data() {
    return {
      dialogRef: null,
      availableRoles: [],
      active: [
        { value : '', name : $t('GLOBAL.ALL')},
        { value : true, name : $t('GLOBAL.ACTIVE')},
        { value : false, name : $t('GLOBAL.DESACTIVE')}
      ],
      showFilterCard: false,
      pagination: {
        currentPage: 1,
        pageSize: 5
      },
      filters: {
        lastname: '',
        firstname: '',
        phone: '',
        email: '',
        role: '',
        active: {value : '', name : $t('GLOBAL.ALL')}
      },
      usersService: new UsersService(this),
      roleService: new RoleService(),
      users: [],
    };
  },
  computed: {
    filteredUsers() {
      return this.users.filter(user => {
        const match = (val, filter) => !filter || val?.toLowerCase().includes(filter.toLowerCase());
        const matchRole = this.filters.role?.name ? user.roles.some(r => r.name.toLowerCase().includes(this.filters.role?.name.toLowerCase())) : true;
        const matchStatus = this.filters.active?.value === '' ? true : user.active === this.filters.active?.value;
        return (
          match(user.lastname, this.filters.lastname) &&
          match(user.firstname, this.filters.firstname) &&
          match(user.phone, this.filters.phone) &&
          match(user.email, this.filters.email) &&
          matchRole && matchStatus
        );
      });
    },
    paginatedUsers() {
      return paginateData(this.filteredUsers, this.pagination.pageSize, this.pagination.currentPage);
    }
  },
  methods: {
    fetUsers(){
      this.usersService.getUsers({
        beforeSend: () => { console.log("Fetching users..."); },
        onSuccess: (data) => { this.users = data; },
        onError: (error) => { notificationService.error(this.$t('USER.ERROR_FETCHING_USERS')); },
        onComplete: () => { console.log("Finished fetching users."); }
    });
      this.availableRoles = this.roleService.getRoles();
    },
    desactivateActivate(index) {
      const user = this.paginatedUsers[index];
      const msg = user.active ? this.$t('USER.CONFIRM_DESACTIVATE_USER') : this.$t('USER.CONFIRM_ACTIVATE_USER');
      notificationService.confirm(msg, {
        done: () => {
          this.usersService.changeStatus(user.id, user.active, {
            onSuccess: (data) => { 
              this.paginatedUsers[index].active = data.active; 
              notificationService.success(this.$t('USER.MODIFICATION_SUCCEED'));
            },
            onError: (error) => { notificationService.error(this.$t('USER.ERROR_MODIFYING_USER')); }
          });
        }, 
        cancel: () => {
          notificationService.inform(this.$t('GLOBAL.CANCEL'));
        }
      });
    },
    openAddUserDialog() {
      this.$refs.dialogRef.addNew();
    },
    openEditUserDialog(user) {
      this.$refs.dialogRef.updateOne(user);
    },
    handleAddUser(userData) {
      const formattedUser = {
        firstName: userData.firstname,
        lastName: userData.lastname,
        phone: userData.phone,
        email: userData.email,
        active: userData.active,
        roles: userData.roles,
        rawPassword: userData.password
      };
      this.users.push(formattedUser);
      this.usersService.addUser(formattedUser);
      this.$refs.dialogRef.hide();
    },
    handleUpdateUser({ data, id }) {
      const formattedUser = {
        id: id,
        firstName: data.firstname,
        lastName: data.lastname,
        phone: data.phone,
        email: data.email,
        active: data.active,
        roles: data.roles,
        rawPassword: data.password
      };
      this.users = this.users.map(user => user.id === id ? formattedUser : user);
      this.usersService.updateUser(id, formattedUser);
      this.$refs.dialogRef.hide();
    },
    hideFilterCard(){
      this.filters = {
        lastname: '',
        firstname: '',
        phone: '',
        email: '',
        role: '',
        active: ''
      },
      this.showFilterCard = false;
    }
  },
  created(){
    this.fetUsers();
  }
}
</script>

<style>

.filter, .col {
  margin-bottom: 1rem;  
}

.users {
  max-width: 100%;
  padding: 1rem;
  font-family: sans-serif;
}

.table-wrapper {
  overflow-x: auto;
}

.table th input,
.table th select {
  width: 100%;
  padding: 0.3rem;
  font-size: 0.9rem;
}

.actions {
  margin-bottom: 1rem;
  display: flex;
  justify-content: flex-end;
}

.icons-wrapper {
  display: flex;
  align-items: flex-start;
}
</style>