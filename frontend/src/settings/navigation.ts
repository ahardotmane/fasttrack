import {$t} from "@/plugins/i18n"

export default [
  {
    "title": "Tool Services",
    "path": "",
    "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
    "svg": 'ToolIcon',
    "application": ['CT'],
    "children": [
      {
        "title": "Keepa Self Service",
        "path": "/tools/keepa",
        "icon": "small-fa-icon fa fa-paper-plane",
        "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
        "svg": 'SelfServiceIcon',
        "application": ['CT'],
        "children": [],
      },
      {
        "title": "Asin Screenshot Service",
        "path": "/tools/asin/screenshot",
        "icon": "small-fa-icon mdi mdi-printer",
        "roles": ["user", "superAdmin"],
        "svg": 'ScreenShootIcon',
        "application": ['CT'],
        "children": []
      },
      {
        "title": "Cross Selling Service",
        "path": "/tools/cross/selling",
        "icon": "small-fa-icon mdi mdi-table-large",
        "roles": ["user", "superAdmin"],
        "svg": 'TableIcon',
        "application": ['CT'],
        "children": []
      },
      {
        "title": "Category Management",
        "path": "/tools/category/management",
        "icon": "small-fa-icon mdi mdi-database",
        "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
        "svg": 'CategoryIcon',
        "application": ['CT'],
        "children": []
      }
    ],
    "icon": "mdi mdi-hammer-wrench"
  },
  {
    "title": "Settings",
    "path": "",
    "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
    "svg": 'CogsIcon1',
    "application": ['CT'],
    "children": [
      {
        "title": "Brands Management",
        "path": "/tools/brands",
        "icon": "small-fa-icon fa-sharp fa-regular fa-copyright",
        "roles": ["user", "superAdmin", "keepaAdmin", "pc"],
        "svg": 'CopyRightIcon',
        "application": ['CT'],
        "children": []
      },
      {
        "title": "Keyword Configuration",
        "path": "/tools/keywords",
        "icon": "small-fa-icon mdi mdi-key-outline",
        "roles": ["user", "superAdmin", "pc"],
        "svg": 'KeyIcon',
        "application": ['CT'],
        "children": []
      },
      {
        "title": "Workflow configuration",
        "path": "/workflows",
        "icon": "small-fa-icon mdi mdi-key-outline",
        "roles": ["superAdmin"],
        "svg": 'SitemapIcon',
        "application": ['CT'],
        "children": []
      }
    ],
    "icon": "mdi mdi-hammer-wrench"
  },
  {
    "title": "Ticketing System",
    "path": "/tickets",
    "icon": "mdi mdi-clipboard-text",
    "excludedRoles": ["legal"],
    "roles": ["customer", "user", "superAdmin", "keepaAdmin", "sales", "listing", "photographer"],
    "svg": 'TicketingIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": $t("message.hello"),
    "path": "/customerboard",
    "icon": "mdi mdi-account-multiple",
    "excludedRoles": ["sales", "legal"],
    "roles": [],
    "svg": 'CustomerIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": "Localization Process",
    "path": "/localisation",
    "icon": "mdi mdi-source-commit-start-next-local",
    "excludedRoles": ["sales"],
    "roles": [],
    "svg":"LocalisationIcon",
    "application": ['CT','LOCALIZATION'],
    "children": []
  },
  {
    "title": "Launch Tracker",
    "path": "/npd-tracker",
    "icon": "small-fa-icon fa-list-ol",
    "excludedRoles": ["sales"],
    "roles": [],
    "svg":"ListOIcon",
    "application": ['CT','LAUNCH_TRACKER'],
    "children": []
  },
  {
    "title": "Launch Lifecycle",
    "path": "/launch/lifecycle",
    "icon": "small-fa-icon fa-list-ol",
    "excludedRoles": ["sales"],
    "roles": [],
    "svg":"LifecycleIcon",
    "application": ['CT','LAUNCH_LIFE_CYCLE'],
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
    "title": "Picture Gallery",
    "path": "/pictures/gallery",
    "icon": "mdi mdi-camera",
    "excludedRoles": ["customer", "legal"],
    "roles": [],
    "svg": 'CameraIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": "PDP Generator",
    "path": "/commerce-studio",
    "icon": "mdi mdi-information-box",
    "roles": ["commerceStudio","superAdmin"],
    "svg": 'CommerceStudioIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": "FAQ",
    "path": "/faq",
    "icon": "mdi mdi-information-box",
    "excludedRoles": ["legal"],
    "roles": [],
    "svg": 'InfoIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": "Server Errors",
    "path": "/server/errors",
    "icon": "mdi mdi-server-network-off",
    "roles": ["superAdmin"],
    "svg": 'ServerErrorIcon',
    "application": ['CT'],
    "children": []
  },
  {
    "title": "Picture Tool",
    "path": "",
    "roles": ["superAdmin"],
    "svg": 'FaCameraRetroComponent',
    "application": ['CT'],
    "children": [
      {
        "title": "Home",
        "path": "/picturetool/home",
        "icon": "small-fa-icon fa-camera",
        "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
        "svg": 'FaHomeComponent',
        "application": ['CT'],
        "children": [],
      },
      {
        "title": "Pictures",
        "path": "/picturetool/pictures",
        "icon": "small-fa-icon fa-camera",
        "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
        "svg": 'FaCameraComponent',
        "application": ['CT'],
        "children": [],
      },
      {
        "title": "Products",
        "path": "/picturetool/products",
        "icon": "small-fa-icon fa-camera",
        "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
        "svg": 'FaProductHuntComponent',
        "application": ['CT'],
        "children": [],
      },
      {
        "title": "Groups",
        "path": "/picturetool/groups",
        "icon": "small-fa-icon fa-camera",
        "roles": ["user", "superAdmin", "keepaAdmin", "sales"],
        "svg": 'FaPictureOComponent',
        "application": ['CT'],
        "children": [],
      },
    ],
    "icon": "mdi mdi-hammer-wrench"
  },
  {
    "title": "Notifications",
    "path": "",
    "roles": [],
    "svg": 'BellRingIcon',
    "application": ['CT'],
    "children": [
      {
        "title": "Tickets Recap",
        "path": "/ticket/notifications/recap",
        "roles": [],
        "svg": 'BoxesPackingIcon',
        "application": ['CT'],
        "children": [],
      },
      {
        "title": "Watching tickets",
        "path": "/ticket/notifications/watching",
        "roles": [],
        "excludedRoles": ["customer","legal"],
        "svg": 'TelescopeIcon',
        "application": ['CT'],
        "children": []
      }
    ]
  },
  {
    "title": "Content Analytics",
    "path": "/reporter/services",
    "icon": "mdi mdi-information-box",
    "roles": ["superAdmin",'SUPERADMIN','ACCESS_ALL_REPORTING','ACCESS_CONTENT_REPORTING','ACCESS_CONTENT_DOUGLAS_REPORTING','ACCESS_CONTENT_BOOTS_REPORTING','ACCESS_CONTENT_LOOKFANTASTIC_REPORTING','ACCESS_CONTENT_SHOPEE_REPORTING','ACCESS_CONTENT_LAZADA_REPORTING','ACCESS_CONTENT_MELI_REPORTING','ACCESS_CONTENT_NOTINO_REPORTING','ACCESS_CONTENT_SHOPAPOTEK_REPORTING','ACCESS_CONTENT_JD_REPORTING','ACCESS_CONTENT_NOON_REPORTING','ACCESS_CONTENT_SKINC_REPORTING','ACCESS_CONTENT_WALMART_REPORTING','ACCESS_BOL_REPORTING','ACCESS_CONTENT_TARGET_REPORTING'],
    "svg": 'ContentAmazonIcon',
    "application": ['CT','CONTENT_ANALYTICS'],
    "children": []
  },
  {
    "title": "Potential Analysis",
    "path": "/reporting/POTENTIAL_ANALYSIS",
    "icon": "mdi mdi-information-box",
    "roles": ["superAdmin",'SUPERADMIN','ACCESS_POTENTIAL_ANALYSIS_REPORTING'],
    "svg": 'PotentialAnalysisIcon',
    "application": ['CT','CONTENT_ANALYTICS'],
    "children": []
  },
  {
    "title": "Shopper SensAi",
    "path": "/reporting/SENT_ANALYSIS",
    "icon": "mdi mdi-information-box",
    "roles": ["superAdmin",'SUPERADMIN','ACCESS_SENT_ANALYSIS_REPORTING'],
    "svg": 'SentAnalysisIcon',
    "application": ['CT','CONTENT_ANALYTICS','SHOPPER_SENSE'],
    "children": [],
    "className": "ai-nav-element"
  },
  {
    "title": "Content Matcher",
    "path": "/reporting/CONTENTINON",
    "icon": "mdi mdi-information-box",
    "roles": ["superAdmin",'SUPERADMIN','ACCESS_CONTENTINON_REPORTING'],
    "svg": 'ContentInOnIcon',
    "application": ['CT','CONTENT_ANALYTICS','CONTENT_MATCHER'],
    "children": []
  }
]
  