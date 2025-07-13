import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import access from './demoData/access.json';

export default class AccessService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getAccess(){
    try {
      const data = access;
      return data;
    } catch (error) {
      console.error('Error loading access:', error);
      return [];
    }
  };
}