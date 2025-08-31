import {$t} from "@/plugins/i18n"

export default [
  {
    "title": $t("DASHBOARD.TITLE"),
    "path": "/statistics",
    "icon": null,
    "roles": ["VIEW_STATISTICS"],
    "svg": 'DashboardIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("BLOG.TITLE"),
    "path": "/blogs/management",
    "icons": null,
    "roles": ["MANAGE_BLOGS"],
    "svg": 'BlogIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("SETTINGS.TITLE"),
    "path": "/settings",
    "icons":'',
    "roles": ['MANAGE_SETTINGS'],
    "svg": 'SettingIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("CURRENCY.TITLE"),
    "path": "/currencies",
    "icons": null,
    "roles": ["VIEW_CURRENCY_EXCHANGE"],
    "svg": 'CurrencyIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("REVIEWS.TITLE"),
    "path": "/reviews",
    "icons":null,
    "roles": ["MANAGE_REVIEWS"],
    "svg": 'ReviewIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("USER.TITLE"),
    "path": "/users",
    "icons":null,
    "roles": ['MANAGE_USERS'],
    "svg": 'UserManagementIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("ROLE.TITLE"),
    "path": "/roles",
    "icons":'',
    "roles": ['MANAGE_ROLES'],
    "svg": 'RoleManagementIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("BOOKING.TITLE"),
    "path": "/bookings",
    "icons":'',
    "roles": ['MANAGE_BOOKING'],
    "svg": 'PlaneIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("ORDERS.TITLE"),
    "path": "/orders",
    "icons": '',
    "roles": ['RESERVE_BOOKING'],
    "svg": 'OrdersIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("MARKETING.TITLE_VIEW"),
    "path": "/marketing",
    "icons":'',
    "roles": ["EMAIL_MARKETING"],
    "svg": 'MarketingIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("TICKETS.TITLE"),
    "path": "/tickets/admin",
    "icons":'',
    "roles": ['MANAGE_TICKET'],
    "svg": 'TicketsIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("TICKETS.OPEN_TICKET"),
    "path": "/tickets",
    "icons":'',
    "roles": ['OPEN_TICKET'],
    "svg": 'OpenTicketIcon',
    "application": ['CT'],
    "children": []
  }
]
  