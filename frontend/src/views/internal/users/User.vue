<template>
  <div v-if="loading" class="card users">
    <SkeletonTable :nbColumn="5"></SkeletonTable>
  </div>
  <div v-else class="card users">
    <div class="actions">
      <AddUserIcon :text=" $t('USER.ADD')" @click="openAddUserDialog" />
    </div>
  
    <div class="table-wrapper">
      <table class="table table-hover table-striped table-bordered">
        <thead>
          <tr>
            <th>{{ $t('USER.LASTNAME') }}</th>
            <th>{{ $t('USER.FIRSTNAME') }}</th>
            <th>{{ $t('USER.EMAIL') }}</th>
            <th>{{ $t('USER.ROLE') }}</th>
            <th>{{ $t('USER.STATUT') }}</th>
          </tr>
          <tr>
            <th><InputText v-model="filters.lastname"  fluid :placeholder="$t('USER.LASTNAME')"/></th>
            <th><InputText v-model="filters.firstname" fluid :placeholder="$t('USER.FIRSTNAME')"/></th>
            <th><InputText v-model="filters.email" fluid :placeholder="$t('USER.EMAIL')"/></th>
            <th><Select v-model="filters.role" size="small" :options="availableRoles" optionLabel="name" showClear fluid class="w-full"></Select></th>
            <th><Select v-model="filters.active" size="small" :options="active" optionLabel="name" fluid class="w-full"></Select></th>
          </tr>
        </thead>
        <tbody v-if="filteredUsers.length">
          <tr v-for="(user, index) in paginatedUsers" :key="index">
            <td>{{ user.lastName }}</td>
            <td>{{ user.firstName }}</td>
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
                <ResetPasswordBtn :size="30" @click="openResetPwdDialog(user.id)"/>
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
      <PaginationComponent :total="filteredUsers.length" v-model="pagination" />
    </div>

    <AddUserDialog
      ref="dialogRef"
      :roles="availableRoles"
      @add="handleAddUser"
      @update="handleUpdateUser"
    />
    <ResetPasswordDialog ref="resetPwdDialog"
      @updatePassword="handleResetPwd"/>
  </div>
</template>

<script scooped>
import { paginateData } from "@/utils/globalFunctions.ts";
import notificationService from '@/services/common/NotificationService'
import AddUserDialog from "../Dialog/AddUserDialog.vue";
import SkeletonTable from "../CommonSkeleton/SkeletonTable.vue";
import {$t } from "@/plugins/i18n";
import UsersService from "@/services/business/UsersService";
import RoleService from "@/services/business/RoleService";
import ResetPasswordBtn from "@/components/buttons/ResetPasswordBtn.vue";
import ResetPasswordDialog from "../Dialog/ResetPasswordDialog.vue";

export default {
  name: 'UserTable',
  components: {AddUserDialog, SkeletonTable, ResetPasswordDialog},
  emits: ['update:activate', 'add', 'update', 'updatePassword'],
  data() {
    return {
      dialogRef: null,
      resetPwdDialog: null,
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
        email: '',
        role: '',
        active: {value : '', name : $t('GLOBAL.ALL')}
      },
      usersService: new UsersService(this),
      roleService: new RoleService(this),
      users: [],
      loading: false,
    };
  },
  computed: {
    filteredUsers() {
      return this.users.filter(u => {
        const match = (val, filter) => !filter || val?.toLowerCase().includes(filter.toLowerCase());
        const matchRole = this.filters.role?.name ? u.roles.some(r => r.name.toLowerCase().includes(this.filters.role?.name.toLowerCase())) : true;
        const matchStatus = this.filters.active?.value === '' ? true : u.active === this.filters.active?.value;
        return (
          match(u.lastNme, this.filters.lastname) &&
          match(u.firstName, this.filters.firstname) &&
          match(u.email, this.filters.email) &&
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
        beforeSend: () => { this.loading = true },
        onSuccess: (data) => {
          this.users = data;
        },
        onError: (error) => { },
        onComplete: () => { this.loading = false; }
    });
    this.roleService.getRoles(
      {
        beforeSend: () => { this.loading = true; },
        onSuccess: (data) => {
          this.availableRoles = data;
        },
        onError: (error) => {},
        onComplete: () => { this.loading = false;  }
      }
    );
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
            onError: (error) => {}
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
    openEditUserDialog(u) {
      this.$refs.dialogRef.updateOne(u);
    },
    handleAddUser(userData) {
      const formattedUser = {
        firstName: userData.firstName,
        lastName: userData.lastName,
        email: userData.email,
        active: userData.active,
        rolesIds: userData.roles.map(role => role.id),
        rawPassword: userData.password
      };
      this.usersService.addUser(formattedUser, {
        onSuccess: (response) => {
          this.users.push(response);
          notificationService.success(this.$t('USER.ADDING_SUCCEED'));
        }
      });
      this.$refs.dialogRef.hide();
    },
    handleUpdateUser({ data, id }) {
      const formattedUser = {
        id: data.id,
        firstName: data.firstName,
        lastName: data.lastName,
        email: data.email,
        active: data.active,
        rolesIds: data.roles.map(role => role.id),
        //rawPassword: data.password
      };
      this.usersService.editUser(formattedUser, data.id,
        {
          onSuccess: (response) => {
            this.users = this.users.map(user =>
              user.id === response.id ? { ...user, ...response } : user
            );
            notificationService.success(this.$t('USER.MODIFICATION_SUCCEED'));
          },
          onError: (error) => {}
        }
      );
      this.$refs.dialogRef.hide();
    },
    openResetPwdDialog(id) {
      this.$refs.resetPwdDialog.resetPwd(id);
    },
    handleResetPwd(data) {
      this.usersService.resetPassword(
        data.id, {rawPassword:data.pwd}, {
          beforeSend: () => {},
          onSuccess: (response) => {
            notificationService.success(this.$t('USER.PASSWORD_CHANGED'));
            this.$refs.resetPwdDialog.hide();
          },
          onError: () => {},
          onComplete: () => {}
        }
      );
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