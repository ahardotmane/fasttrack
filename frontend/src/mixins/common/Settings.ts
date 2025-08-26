import { useSettings } from "@/stores/settings";
import { mapActions, mapState } from "pinia";
import SettingService from '@/services/business/SettingService';

export default {
    data() {
        return {
            settingService: new SettingService(this),
        }
    },
    computed: {
      ...mapState(useSettings, ['settings'])  
    },
    methods: {
        ...mapActions(useSettings, ['setSettings']),
        loadSettings() {
            if(this.settings!=null) return;
            this.settingService.getPublicSettings({
                onSuccess: (data) => {
                    this.setSettings(data);
                },
                onError: (error) => {
                    
                },
                beforeSend:()=>{},
                onComplete:()=>{}
            });
        },
        openWhatsApp() {
            const message = encodeURIComponent(this.$t('CONTACT.WHATSAPP_MESSAGE'));
            const phoneNumber = this.settings?.whatsapp;
            // Clean phone number for WhatsApp (remove special characters)
            const cleanPhone = phoneNumber.replace(/[^\d]/g, '');
            window.open(`https://wa.me/${cleanPhone}?text=${message}`, '_blank');
        },
        makePhoneCall() {
            const phoneNumber = this.settings?.phone;
            const cleanPhone = phoneNumber.replace(/[^\d+]/g, '');
            window.open(`tel:${cleanPhone}`, '_self');
        },
        sendEmail() {
            const email = this.settings?.email;
            window.open(`mailto:${email}`, '_self');
        }
    }
};