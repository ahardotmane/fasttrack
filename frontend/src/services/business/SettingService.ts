import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'

export default class SettingService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getRoles(){
    try {
      const data = settings;
      return data;
    } catch (error) {
      console.error('Error loading roles:', error);
      return [];
    }
  };
}