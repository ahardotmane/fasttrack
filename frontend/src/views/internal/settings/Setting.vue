<template>
  <div v-if="loading" class="card setting">
    <SkeletonTable :nbColumn="5"></SkeletonTable>
  </div>
  <div v-else class="card setting">
    <div class="actions">
      <AddNewElementBtn :text=" $t('SETTINGS.ADD')"  @click="openAddSettingDialog" />
    </div>
    <div class="table-wrapper">
      <table class="table table-hover">
        <thead>
          <tr>
            <th>{{ $t('SETTINGS.LABEL') }}</th>
            <th>{{ $t('SETTINGS.TYPE') }}</th>
            <th>{{ $t('SETTINGS.VALUE') }}</th>
            <th>{{ $t('GLOBAL.ACTIONS') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(field, key) in this.settings" :key="key">
            <td><InputText :id="key" :value="capitalizeFirstLetter(key)" disabled size="small"/></td>
            <td><InputText  :id="key" :value="$t('SETTINGS.' + field.inputType)" disabled size="small" /></td>
            <td>
              <InputText v-if="field.inputType !== 'TELEPHONE'" :id="key" :value="field.value" disabled  size="small" />
              <InputMask v-if="field.inputType === 'TELEPHONE'" :id="key" v-model="field.value" mask="(999) 999-9999" disabled  size="small" />
            </td>
            <td><EditIcon :size="30"  @click="openEditSettingDialog({name: key, value: field.value, type: field.inputType})"></EditIcon></td>
          </tr>
        </tbody>
      </table>
    </div>
    <!--
    <div class="row">
        <div class="col-md-1">
          <label class="block font-semibold mb-1 capitalize">{{ $t('GLOBAL.ACTIONS') }}</label>    
        </div>
        <div class="col-md-3">
          <label class="block font-semibold mb-1 capitalize">{{ $t('SETTINGS.LABEL') }}</label>
        </div>
        <div class="col-md-4">
          <label class="block font-semibold mb-1 capitalize">{{ $t('SETTINGS.TYPE') }}</label>
        </div>
        <div class="col-md-4">
          <label class="block font-semibold mb-1 capitalize">{{ $t('SETTINGS.VALUE') }}</label>
        </div>
    </div>

    <div v-for="(field, key) in settings" :key="key" class="mb-4">
      <div class="row">
        <div class="col-1">
          <EditIcon :size="30"  @click="openEditSettingDialog({name: key, value: field.value, type: field.inputType})"></EditIcon>
        </div>
        <div class="col-md-3">
          <InputText 
            :id="key"
            :value="capitalizeFirstLetter(key)"
            disabled 
            fluid
            size="small"
          />
        </div>
        <div class="col-md-4">
          <InputText 
            :id="key"
            :value="$t('SETTINGS.' + field.inputType)"
            disabled 
            fluid
            size="small"
          />
        </div>
        <div class="col-md-4">
          <InputText v-if="field.inputType !== 'TELEPHONE'" :id="key" :value="field.value" class="border rounded px-3 py-1 w-full" fluid disabled  size="small" />
          <InputMask v-if="field.inputType === 'TELEPHONE'" :id="key" v-model="field.value" class="border rounded px-3 py-1 w-full" mask="(999) 999-9999" fluid disabled  size="small" />
        </div>
      </div>
    </div>
    <div class="d-flex flex-column flex-md-row justify-content-end gap-2 mt-3">
      <CancelIconBtn  icon="mdi mdi-close" @click="reset" >
        {{ $t('GLOBAL.BACK') }}
      </CancelIconBtn>
      <SaveIconBtn icon="mdi mdi-check" @click="saveData">
        {{ $t('GLOBAL.SAVE') }}
      </SaveIconBtn>
    </div>-->
    <AddEditSettingDialog
      ref="dialogRef"
      :inputsType="inputsType"
      @add="handleAddSetting"
      @update="handleUpdateSetting"
    />
  </div>
</template>

<script>
import SettingService from "@/services/business/SettingService";
import notificationService from "@/services/common/NotificationService";
import AddEditSettingDialog from "../Dialog/AddEditSettingDialog.vue";
import SkeletonTable from "../CommonSkeleton/SkeletonTable.vue";
import { $t } from "@/plugins/i18n";
import AddNewElementBtn from "@/components/buttons/AddNewElementBtn.vue";
import { paginateData } from "@/utils/globalFunctions.ts";
import EditIcon from "@/components/icons/common/EditIcon.vue";

export default {
  name: "Settings",
  components: {AddEditSettingDialog, SkeletonTable},
  data() {
    return {
      dialogRef: null,
      loading: false,
      settingService: new SettingService(this),
      settings: {},
      newFormSettings: {},
      formSetting: {},
      inputsType: [ 
        { value: $t('SETTINGS.TEXT') , code :'TEXT'},
        { value: $t('SETTINGS.DATE') , code :'DATE'},
        { value: $t('SETTINGS.NUMBER') , code :'NUMBER'},
        { value: $t('SETTINGS.TELEPHONE') , code :'TELEPHONE'}
      ],
      pagination: {
        currentPage: 1,
        pageSize: 5
      },
    };
  },
  methods: {
    fetchSettings() {
      this.settingService.getSetting({
        beforeSend: () => { this.loading = true; },
        onSuccess: (response) => {
          this.formSetting = response;
          this.newFormSettings = this.formSetting; 
          this.settings = this.formSetting?.data; 
        },
        onError: (error) => { },
        onComplete: () => {this.loading = false;}
      });
    },
    openAddSettingDialog() {
      this.$refs.dialogRef.addNew();
    },
    openEditSettingDialog(setting) {
      this.$refs.dialogRef.updateOne(setting);
    },
    handleAddSetting(newSetting) {
      if (!newSetting.name) return;
      if (newSetting.name.toLowerCase() in this.newFormSettings.data) {
        notificationService.errorSwal('Error', $t('SETTINGS.ERROR_LABEL'));
        return;
      }

      this.newFormSettings.data[newSetting.name.toLowerCase()] = {
        value: newSetting.value,
        inputType: newSetting.type
      };
      this.settingService.changeSetting(this.newFormSettings, {
        onSuccess: (response) => {
          this.formSetting = response;
          this.newFormSettings = response;
          this.settings = this.formSetting?.data; 
          notificationService.success($t('SETTINGS.SUCCES'));
        },
        onError: (error) => {
          this.newFormSettings = this.formSetting;
          notificationService.error(error.message);
        }
      });
      this.$refs.dialogRef.hide();
    },
    handleUpdateSetting({ data, id }) {
      this.newFormSettings.data[id.toLowerCase()] = {
        value: data.value,
        inputType: data.type
      };
      this.settingService.changeSetting(this.newFormSettings, {
        onSuccess: (response) => {
          this.formSetting = response;
          this.newFormSettings = this.formSetting;
          this.settings = this.formSetting?.data; 
          notificationService.success($t('SETTINGS.SUCCES'));
          console.log('error');
          
        },
        onError: (error) => {
          this.newFormSettings = this.formSetting;
          notificationService.error(error.message);
        }
      });
      this.$refs.dialogRef.hide();
    },
    capitalizeFirstLetter(str) {
      if (!str) return '';
      return str.charAt(0).toUpperCase() + str.slice(1);
    },
    saveData() {
      this.settingService.changeSetting(this.formSetting, {
        onSuccess: (response) => {
          this.formSetting = response;
          this.settings = this.formSetting?.data; 
          notificationService.success($t('SETTINGS.SUCCES'));
        },
        onError: (error) => {
          notificationService.error(error.message);
        }
      });
    },
    reset() {
      notificationService.inform(this.$t('GLOBAL.CANCEL'));
      window.location.reload();
    }
  },
  created() {
    this.fetchSettings();
  }
};
</script>

<style lang="css" scoped>
.setting {
  max-width: 100%;
  padding: 1rem;
  font-family: sans-serif;
}
</style>
