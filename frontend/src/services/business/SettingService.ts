import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import settings from './demoData/settings.json'

export default class SettingService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getSetting(){
    try {
      const data = settings;
      return data;
    } catch (error) {
      console.error('Error loading roles:', error);
      return [];
    }
  };
}