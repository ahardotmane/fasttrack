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
import Home from '@/views/public/Home.vue';
import ServicesDetails from '@/views/public/ServicesDetails.vue';
import CustomerQuestions from '@/views/public/CustomerQuestions.vue';
import Privacy from '../views/public/Privacy.vue';
import Terms from '../views/public/Terms.vue';
import Locations from '@/views/public/Locations.vue';
import SessionService from '@/services/common/SessionService';
import Blogs from '@/views/public/Blogs.vue';
import BlogDetails from '@/views/public/BlogDetails.vue';
import {$t } from "@/plugins/i18n"
import Booking from '@/views/internal/booking/Booking.vue';
import Setting from '@/views/internal/settings/Setting.vue';
import TicketsAdmin from '@/views/internal/supportAdmin/TicketsAdmin.vue';
import Blog from '@/views/internal/blog/Blog.vue';
import BlogDetail from '@/views/internal/blog/BlogDetail.vue';
import AddBlog from '@/views/internal/blog/AddBlog.vue';
import SendEmail from '@/views/internal/marketing/SendEmail.vue';
import MyOrders from "@/views/internal/orders/MyOrders.vue";
import OrderDetails from '@/views/internal/orders/OrderDetails.vue';
import Currency from '@/views/internal/currency/Currency.vue';
import BasePublic from '@/views/BasePublic.vue';
import UpdateProfile from '@/views/internal/profile/UpdateProfile.vue';
import Dashboard from '@/views/internal/Dashboard/Dashboard.vue';
import Welcome from '@/views/internal/Welcome.vue';
import SignUp from '@/views/SignUp.vue';
import ResetPassword from '@/views/ResetPassword.vue';
import ReservationPage from '@/views/public/ReservationPage.vue';
import TicketDetail from '@/views/internal/supportAdmin/TicketDetail.vue';
import OpenTicket from '@/views/internal/supportAdmin/OpenTicket.vue';
import Thank from '@/views/public/Thank.vue';

import { hasValue } from '@/utils/CollectionUtils';

const router = baseUrl => {
  const router = createRouter({
     //history: createWebHistory(import.meta.env.BASE_URL),
     history: createWebHistory(baseUrl.value),
    routes: [
      {

        path: '/dashboard',
        name: 'base',
        component: Base,
        meta: { requiresAuth: true },
        children: [
          {
            path: '/statistics',
            name:'Dashboard',
            component: Dashboard,
            meta: {
              title: $t('DASHBOARD.TITLE'),
              roles: (roles)=>hasValue(roles,['VIEW_STATISTICS'])
            },
          },
          {
            path:'/welcome',
            name:'Welcome',
            component: Welcome
          },
          {
            path: '/marketing',
            name:'marketing-send',
            component: SendEmail,
            meta: {
              title: $t('MARKETING.TITLE_VIEW'),
              roles: (roles)=>hasValue(roles,['EMAIL_MARKETING'])
            },
          },
          {
            path: '/blogs/management',
            name:'Blog',
            component: Blog,
            meta: {
              title: $t('BLOG.TITLE'),
              roles: (roles)=>hasValue(roles,['MANAGE_BLOGS'])
            },
          },
          {
            path: '/blogs/management/:id',
            name:'BlogDetail',
            component: BlogDetail,
            meta: {
              title: $t('BLOG.DETAIL'),
              roles: (roles)=>hasValue(roles,['MANAGE_BLOGS'])
            },
          },
          {
            path: '/blog/management',
            name:'AddBlog',
            component: AddBlog,
            meta: {
              title: $t('BLOG.ADD'),
              roles: (roles)=>hasValue(roles,['MANAGE_BLOGS'])
            },
          },
          {
            path: '/reviews',
            name: 'Reviews',
            component: Review,
            meta: {
              title: $t('REVIEWS.TITLE'),
              roles: (roles)=>hasValue(roles,['MANAGE_REVIEWS'])
            },
          },
          {
            path: '/currencies',
            name: 'Currencies',
            component: Currency,
            meta: {
              title: $t('CURRENCY.TITLE'),
              roles: (roles)=>hasValue(roles,['VIEW_CURRENCY_EXCHANGE'])
            },
          },
          {
            path: '/orders',
            name:'MyOrders',
            component: MyOrders,
            meta: {
              title: $t ('ORDERS.TITLE'),
              roles: (roles)=>hasValue(roles,['RESERVE_BOOKING'])
            },
          },
          {
            path: '/orders/:id',
            name: 'OrderDetails',
            component: OrderDetails,
            meta: {
              title: $t('ORDERS.DETAILS'),
              roles: (roles)=>hasValue(roles,['RESERVE_BOOKING'])
            },
          },
          {
            path: '/users',
            name:'Users',
            component: User,
            meta: {
              title: $t ('USER.TITLE'),
              roles: (roles)=>hasValue(roles,['MANAGE_USERS'])
            },
          },
          {
            path: '/roles',
            name: 'Roles',
            component: Role,
            meta: {
              title: $t ('ROLE.TITLE'),
              roles: (roles)=>hasValue(roles,['MANAGE_ROLES'])
            },
          },
          {
            path: '/bookings',
            name: 'Booking',
            component: Booking,
            meta: {
              title: $t ('BOOKING.TITLE'),
              roles: (roles)=>hasValue(roles,['MANAGE_BOOKING'])
            },
          },
          {
            path: '/settings',
            name: 'Settings',
            component: Setting,
            meta: {
              title: $t ('SETTINGS.TITLE'),
              roles: (roles)=>hasValue(roles,['MANAGE_SETTINGS'])
            },
          },
          {
            path: '/profile/update',
            name: 'UpdateProfile',
            component: UpdateProfile,
            meta: {
              title: $t ('PROFILE.TITLE'),
              roles: (roles)=>true
            },
          },
          {
            path: '/tickets/admin',
            name: 'TicketsAdmin',
            component: TicketsAdmin,
            meta: {
              title: $t ('TICKETS.TITLE'),  
              roles: (roles)=>hasValue(roles,['MANAGE_TICKET'])
            },
          },
          {
            path: '/ticket/:id',
            name:'TicketDetail',
            component: TicketDetail,
            meta: {
              title: $t('TICKETS.DETAIL'),
              roles: (roles)=>hasValue(roles,['MANAGE_TICKET','OPEN_TICKET'])
            },
          },
          {
            path: '/tickets',
            name:'OpenTicket',
            component: OpenTicket,
            meta: {
              title: $t('TICKETS.OPEN_TICKET'),
              roles: (roles)=>hasValue(roles,['OPEN_TICKET'])
            },
          }
        ]
      },
      {
        path: '/base-public',
        name: 'base-public',
        component: BasePublic,
        meta: { requiresAuth: false },
        children: [
          {
            path: '/',
            name: 'Home',
            component: Home
          },
          {
            path: '/services/:code?',
            name: 'Services',
            component: ServicesDetails,
          },
          {
            path: '/articles',
            name: 'Blogs',
            component: Blogs
          },
          {
            path: '/terms-conditions',
            name: 'Terms Conditions',
            component: Terms,
          },
          {
            path: '/articles/:id',
            name: 'Blog Details',
            component: BlogDetails,
          },
          {
            path: '/contact-us',
            name: 'Customer Questions',
            component: CustomerQuestions,
          },
          {
            path: '/privacy-policy',
            name: 'Privacy Policy',
            component: Privacy,
          },
          {
            path: '/locations',
            name: 'Locations',
            component: Locations,
          },
          {
            path: '/thank-you',
            name: 'Thank',
            component: Thank
          },
          {
            path:'/book',
            name: "ReservationPage",
            component: ReservationPage
          }
        ]
      },
      {
        path: '/login',
        name: 'Login',
        component: Login,
        meta: { preventAuth: true }
      },
      {
        path: '/reset/password',
        name: 'ResetPassword',
        component: ResetPassword,
        meta: { preventAuth: true }
      },
      {
        path: '/signup',
        name: 'SignUp',
        component: SignUp,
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
    ],
    scrollBehavior(to, from, savedPosition) {
      return { top: 0 }
    }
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
