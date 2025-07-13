import { createRouter, createWebHistory } from 'vue-router'
import PageNotFound from '@/views/errors/PageNotFound.vue';
import AccessDenied from '@/views/errors/AccessDenied.vue';
import ApplicationDown from '@/views/errors/ApplicationDown.vue';
import RequestRequired from '@/views/errors/RequestRequired.vue';
import Login from '@/views/Login.vue';
import Base from '@/views/Base.vue';

import { useTitle } from "@/stores/title";
import { useLoaderOverlay } from "@/stores/overlay";
import { useAuth } from '@/stores/auth';
import Review from '@/views/internal/review/Review.vue';
import User from '@/views/internal/users/User.vue';
import Role from '@/views/internal/roles/Role.vue';
import Home from '@/views/Home.vue';
import ServicesDetails from '@/views/ServicesDetails.vue';
import CustomerQuestions from '@/views/CustomerQuestions.vue';
import Locations from '@/views/Locations.vue';
import SessionService from '@/services/common/SessionService';
import Blogs from '@/views/Blogs.vue';
import BlogDetails from '@/views/BlogDetails.vue';
import {$t } from "@/plugins/i18n"
import Booking from '@/views/internal/booking/Booking.vue';
import Setting from '@/views/internal/settings/Setting.vue';


const router = baseUrl => {
  const router = createRouter({
     //history: createWebHistory(import.meta.env.BASE_URL),
     history: createWebHistory(baseUrl.value),
    routes: [
      {
        path: '/dashboard',
        name: 'base',
        component: Base,
        meta: { requiresAuth: false },
        children: [
          {
            path: '/reviews',
            name:$t('REVIEWS.NAME'),
            component: Review,
            meta: {
              title: $t('REVIEWS.TITLE'),
              roles: (roles)=>!roles.legal
            },
          },
          {
            path: '/users',
            name:$t('USER.TITLE'),
            component: User,
            meta: {
              title: $t ('USER.TITLE'),
              roles: (roles)=>!roles.legal
            },
          },
          {
            path: '/roles',
            name:$t('ROLE.TITLE'),
            component: Role,
            meta: {
              title: $t ('ROLE.TITLE'),
              roles: (roles)=>!roles.legal
            },
          },
          {
            path: '/bookings',
            name:$t('BOOKING.TITLE'),
            component: Booking,
            meta: {
              title: $t ('BOOKING.TITLE'),
              roles: (roles)=>!roles.legal
            },
          },
          {
            path: '/settings',
            name:$t('SETTINGS.TITLE'),
            component: Setting,
            meta: {
              title: $t ('SETTINGS.TITLE'),
              roles: (roles)=>!roles.legal
            },
          }
        ]
      },
      {
        path: '/',
        name: 'Home',
        component: Home,
        children:[  
        ]
      },
      {
        path: '/airport-services',
        name: 'Airport Services',
        component: ServicesDetails,
      },
      {
        path: '/blogs',
        name: 'Blogs',
        component: Blogs,
        children:[
          
        ]
      },
      {
        path: '/blogs/:id',
        name: 'Blog Details',
        component: BlogDetails,
      },
      {
        path: '/customer-questions',
        name: 'Customer Questions',
        component: CustomerQuestions,
      },
      {
        path: '/locations',
        name: 'Locations',
        component: Locations,
      },
      {
        path: '/login',
        name: 'Login',
        component: Login,
        meta: { preventAuth: true }
      },
      {
        path: '/server-down',
        name: 'ApplicationDown',
        component: ApplicationDown,
        meta: { requiresAuth: false }
      },
      {
        path: '/access-denied',
        name: 'AccessDenied',
        component: AccessDenied,
        meta: { requiresAuth: true }
      },
      {
        path: '/access-required',
        name: 'RequestRequired',
        component: RequestRequired,
        meta: { requiresAuth: false }
      },
      {
        path: '/:catchAll(.*)',
        name: 'error',
        component: PageNotFound
      }
    ]
  });

  router.beforeEach((to, from, next) => {
    const isAuthenticated:Boolean = SessionService.isAuthenticated();
    if (to.meta.preventAuth && isAuthenticated) {
      next('/dashboard');
      return;
    }
    if (to.meta.requiresAuth && !isAuthenticated) {
      const authStore = useAuth();
      if(authStore)
        authStore.setRedirection(to.fullPath);
      next('/login');
      return;
    }
    next();
  });


  router.afterEach((to, from, failure) => {
    const store = useTitle();
    const overlay = useLoaderOverlay();
    let title = to?.meta?.title;
    store.setTitle(title?title:"");
    overlay.clearOverlay();
  });

  return router
}

export default router
