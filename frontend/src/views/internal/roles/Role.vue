<template>
  <div v-if="loading" class="card roles">
    <SkeletonTable :nbColumn="5"></SkeletonTable>
  </div>
  <div v-else class="card roles">
    <div class="actions">
      <AddUserIcon :text=" $t('ROLE.ADD')"  @click="openAddRoleDialog" />
    </div>
  
    <div class="table-wrapper">
      <table class="table table-hover table-striped table-bordered">
        <thead>
          <tr>
            <th>{{ $t('ROLE.CODE') }}</th>
            <th>{{ $t('ROLE.LABEL') }}</th>
            <th>{{ $t('ROLE.ACCES') }}</th>
            <th>{{ $t('ROLE.STATUT') }}</th>
          </tr>
          <tr>
            <th>
              <InputText v-model="filters.code"  fluid :placeholder="$t('ROLE.CODE')"/>
            </th>
            <th>
              <InputText v-model="filters.name" fluid :placeholder="$t('ROLE.LABEL')"></InputText>
            </th>
            <th>
              <Select v-model="filters.acces" :placeholder="$t('ROLE.ACCES')" :options="availableAccess" optionLabel="name" optionValue="name" size="small" fluid class="w-full" showClear></Select>
            </th>
            <th>
              <Select v-model="filters.active" size="small" :options="active" optionLabel="name" fluid class="w-full"></Select>
            </th>
          </tr>
        </thead>
        <tbody v-if="filteredRoles.length">
          <tr v-for="(role, index) in paginatedRoles" :key="index">
            <td>{{ role.code }}</td>
            <td>{{ role.name }}</td>
            <td>
              <span v-for="(access, k) in role.privileges" :key="k" class='pl-4'>
                <Tag :value="access?.name" severity="info" class="mb-2"></Tag>
              </span>
            </td>
            <td>
              <div class="icons-wrapper">
                <ActiveBtn
                  :class="role.active ? 'mdi-check-circle' : 'mdi-close'"
                  :isActive="role.active"
                  @update:activate="desactivateActivate(index)"
                />
                <EditIcon :size="30" @click="openEditRoleDialog(role)" />
              </div>
            </td>
          </tr>
        </tbody>
        <tbody v-else>
          <tr>
              <td colspan="6">
                <div class="d-flex flex-center">
                  <el-empty :description="$t('GLOBAL.EMPTY')" />
                </div>
              </td>
          </tr>
        </tbody>
      </table>
      <PaginationComponent :total="filteredRoles.length" v-model="pagination" />
    </div>

    <AddRoleDialog
      ref="dialogRef"
      :privileges="availableAccess"
      @add="handleAddRole"
      @update="handleUpdateRole"
    />

  </div>
</template>

<script>
import { paginateData } from "@/utils/globalFunctions.ts";
import notificationService from '@/services/common/NotificationService'
import AddRoleDialog from "../Dialog/AddRoleDialog.vue";
import RoleService from "@/services/business/RoleService";
import SkeletonTable from "../CommonSkeleton/SkeletonTable.vue";
import {$t } from "@/plugins/i18n"
import AccessService from "@/services/business/AccessService";


export default {
  name: 'RoleTable',
  components: {AddRoleDialog, SkeletonTable},
  emits: ['update:activate', 'add', 'update'],
  data() {
    return {
      dialogRef: null,
      loading: false,
      active: [
        { value : '', name : $t('GLOBAL.ALL')},
        { value : true, name : $t('GLOBAL.ACTIVE')},
        { value : false, name : $t('GLOBAL.DESACTIVE')}
      ],
      pagination: {
        currentPage: 1,
        pageSize: 5
      },
      filters: {
        code: '',
        name: '',
        acces: '',
        active: {value : '', name : $t('GLOBAL.ALL')}
      },
      roleService:  new RoleService(this),
      access: new AccessService(this),
      roles: [],
      availableAccess: [],
    };
  },
  computed: {
    filteredRoles() {
      return this.roles.filter(role => {
        const match = (val, filter) => !filter || val?.toLowerCase().includes(filter.toLowerCase());
        const matchAcces = this.filters.acces ? role.privileges.some(r => r.name.toLowerCase().includes(this.filters.acces.toLowerCase())) : true;
        const matchStatus = this.filters.active?.value === '' ? true : role.active === this.filters.active?.value;
        return (
          match(role.code, this.filters.code) &&
          match(role.name, this.filters.name) &&
          matchAcces && matchStatus
        );
      });
    },
    paginatedRoles() {
      return paginateData(this.filteredRoles, this.pagination.pageSize, this.pagination.currentPage);
    }
  },
  methods: {
    fetRoles(){
        this.roleService.getRoles({
        beforeSend: () => { this.loading = true; },
        onSuccess: (response) => { this.roles = response; },
        onError: (error) => {},
        onComplete: () => { this.loading = false;}
      });
      this.access.getAccess({
        onSuccess: (response) => { this.availableAccess = response; },
        onError: (error) => {notificationService.error(error.message);}
      });
    },
    desactivateActivate(index) {
      const role = this.paginatedRoles[index];
      const msg = role.active
        ? this.$t('ROLE.CONFIRM_DESACTIVATE_ROLE')
        : this.$t('ROLE.CONFIRM_ACTIVATE_ROLE');

      notificationService.confirm(msg, {
        done: () => {
          this.roleService.changeStatus(role.id, {
            onSuccess: (response) => {
              this.paginatedRoles[index].active = response.active; 
              notificationService.success(this.$t('ROLE.MODIFICATION_SUCCEED'));
            },
            onError: (error) => {
               this.paginatedRoles[index].active = role.active;
              notificationService.error(error.message);
            }
          });
        },
        cancel: () => {
          notificationService.inform(this.$t('GLOBAL.CANCEL'));
        }
      });
    },
    openAddRoleDialog() {
      this.$refs.dialogRef.addNew();
    },
    openEditRoleDialog(role) {
      this.$refs.dialogRef.updateOne(role);
    },
    handleAddRole(roleData) {
      const formattedRole = {
        code: roleData.code,
        name: roleData.name,
        active: roleData.active,
        privilegeIds: roleData.privileges.map(access => ( access.id ))
      };
      this.roleService.addRole(formattedRole, {
        onSuccess: (response) => { 
          this.roles.push(response);
          notificationService.success(this.$t('ROLE.ADD_SUCCEED'));
        },
        onError: (error) => { notificationService.error(error.message); }
      });
      this.$refs.dialogRef.hide();
    },
    handleUpdateRole({ data, id }) {
      const formattedRole = {
        id: id,
        code: data.code,
        name: data.name,
        active: data.active,
        privilegeIds: data.privileges.map(access => ( access.id ))
      };
      this.roleService.editRole(formattedRole, id, {
        onSuccess: (response) => { 
          this.roles = this.roles.map(role => role.id === response.id ? {...role, ...response} : role);
          notificationService.success(this.$t('ROLE.MODIFICATION_SUCCEED'));
        },
        onError: (error) => { notificationService.error(error.message); }
      });
      this.$refs.dialogRef.hide();
    }
  },
  created() {
    this.fetRoles();
  }
}
</script>

<style scoped>
.roles {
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