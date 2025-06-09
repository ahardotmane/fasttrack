import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import roles from './demoData/roles.json';

export default class RoleService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getRoles(){
    try {
      const data = roles;
      return data;
    } catch (error) {
      console.error('Error loading roles:', error);
      return [];
    }
  };
}