import {$t} from "@/plugins/i18n"

export default [
  {
    "title": $t("BLOG.TITLE"),
    "path": "/blogs/management",
    "icons": null,
    "roles": [],
    "svg": 'BlogIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": "Dashboard",
    "path": "/dashboard",
    "icon": "mdi mdi-view-dashboard",
    "excludedRoles": ["legal"],
    "roles": ["customer", "user", "superAdmin", "keepaAdmin", "sales"],
    "svg": 'DashboardIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("SETTINGS.TITLE"),
    "path": "/settings",
    "icons":'',
    "roles": [],
    "svg": 'SettingIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("REVIEWS.TITLE"),
    "path": "/reviews",
    "icons":null,
    "roles": [],
    "svg": 'ReviewIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("USER.TITLE"),
    "path": "/users",
    "icons":null,
    "roles": [],
    "svg": 'UserManagementIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("ROLE.TITLE"),
    "path": "/roles",
    "icons":'',
    "roles": [],
    "svg": 'RoleManagementIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("BOOKING.TITLE"),
    "path": "/bookings",
    "icons":'',
    "roles": [],
    "svg": 'PlaneIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("MARKETING.TITLE_VIEW"),
    "path": "/marketing",
    "icons":'',
    "roles": [],
    "svg": 'MarketingIcon',
    "application": ['CT'],
    "children": []
  }
]
  