<template>
  <div class="card setting">
    <div class="actions">
      <AddNewElementBtn :text=" $t('SETTINGS.ADD')"  @click="openAddSettingDialog" />
    </div>
    <div class="row">
        <div class="col-md-4">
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
        <div class="col-md-4">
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
          <InputText v-if="field.inputType !== 'TELEPHONE'"
            :id="key"
            :value="field.value"
            class="border rounded px-3 py-1 w-full"
            fluid
            disabled 
            size="small"
          />
          <InputMask v-if="field.inputType === 'TELEPHONE'"
            :id="key"
            v-model="field.value"
            class="border rounded px-3 py-1 w-full"
            mask="(999) 999-9999"
            fluid
            disabled 
            size="small"
          />
        </div>
        
      </div>
    </div>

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
import { $t } from "@/plugins/i18n";
import AddNewElementBtn from "@/components/buttons/AddNewElementBtn.vue";

export default {
  name: "Settings",
  components: {AddEditSettingDialog},
  data() {
    return {
      dialogRef: null,
      settingService: new SettingService(),
      settings: {},
      inputsType: [ 
        { value: $t('SETTINGS.TEXT') , code :'TEXT'},
        { value: $t('SETTINGS.DATE') , code :'DATE'},
        { value: $t('SETTINGS.NUMBER') , code :'NUMBER'},
        { value: $t('SETTINGS.TELEPHONE') , code :'TELEPHONE'}
      ]
    };
  },
  methods: {
    fetchSettings() {
      this.settings = this.settingService.getSetting(); 
    },
    openAddSettingDialog() {
      this.$refs.dialogRef.addNew();
    },
    openEditSettingDialog(setting) {
      this.$refs.dialogRef.updateOne(setting);
    },
    handleAddSetting(newSetting) {
      if (!newSetting.name) return;
      this.settings[newSetting.name] = {
        value: newSetting.value,
        inputType: newSetting.type
      };
      console.log(this.settings[newSetting.name]);
      this.$refs.dialogRef.hide();
      notificationService.success($t('SETTINGS.SUCCES'));
    },
    handleUpdateSetting({ data, id }) {
      console.log('Setting updated:', id, data);
    },
    capitalizeFirstLetter(str) {
      if (!str) return '';
      return str.charAt(0).toUpperCase() + str.slice(1);
    }
  },
  created() {
    this.fetchSettings();
    console.log('settings ', this.settings);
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
