import { ContextService } from '@/services/ContextService'
import type HttpCallback from '@/utils/HttpCallback'
import blogs from './demoData/blogs.json';

export default class BlogService extends ContextService {
  constructor(app: any) {
    super(app)
  }

  public getBlogs(){
    try {
      const data = blogs;
      return data;
    } catch (error) {
      console.error('Error loading blogs:', error);
      return [];
    }
  };

  public getBlogById(id){
    return blogs.find(blog => blog.id === id);
  }
}