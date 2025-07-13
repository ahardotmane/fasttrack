import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import { USERS_PATH } from '@/settings/backend-routes'
import users from './demoData/users.json';

export default class UsersService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getUsers(){
    try {
      const data = users;
      return data;
    } catch (error) {
      console.error('Error loading users:', error);
      return [];
    }
  };

}