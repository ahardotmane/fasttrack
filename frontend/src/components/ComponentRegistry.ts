import PrimaryBtn from '@/components/buttons/PrimaryBtn.vue';
import CancelBtn from '@/components/buttons/CancelBtn.vue';
import ResetBtn from '@/components/buttons/ResetBtn.vue';
import NormalBtn from '@/components/buttons/NormalBtn.vue';
import ExpandedBtn from '@/components/buttons/ExpandedBtn.vue';
import DownloadBtn from '@/components/buttons/DownloadBtn.vue';
import WarningBtn from '@/components/buttons/WarningBtn.vue';
import SaveBtn from '@/components/buttons/SaveBtn.vue';
import CommentBtn from '@/components/buttons/CommentBtn.vue';
import GoBackBtn from '@/components/buttons/GoBackBtn.vue';
import PrimaryIconBtn from '@/components/buttons/icons/PrimaryIconBtn.vue';
import WarningIconBtn from '@/components/buttons/icons/WarningIconBtn.vue';
import SaveIconBtn from '@/components/buttons/icons/SaveIconBtn.vue';
import CancelIconBtn from '@/components/buttons/icons/CancelIconBtn.vue';
import DownloadIconBtn from '@/components/buttons/icons/DownloadIconBtn.vue';
import GlobalIcon from '@/components/buttons/icons/GlobalIcon.vue';
import BlankIconBtn from '@/components/buttons/icons/BlankIconBtn.vue';
import OutlinedPrimaryIconBtn from '@/components/buttons/icons/outlined/OutlinedPrimaryIconBtn.vue';
import OutlinedPurpleBtn from '@/components/buttons/icons/outlined/OutlinedPurpleBtn.vue';
import ActiveBtn from '@/components/buttons/ActiveBtn.vue';
import ResetPasswordBtn from './buttons/ResetPasswordBtn.vue';

import LoaderOverlay from '@/components/loaders/LoaderOverlay.vue';
import WarningError from '@/components/warning/WarningError.vue';

import Icons from '@/components/icons';
import ImageZoom from "@/components/common/ImageZoom.vue";
import VideoZoom from "@/components/common/VideoZoom.vue";
import PaginationComponent from '@/components/app/table/PaginationComponent.vue';

import OutlinedBtn from '@/components/buttons/OutlinedBtn.vue';
import HeaderComponent from '@/components/app/layouts/HeaderComponent.vue';
import FooterComponent from '@/components/app/layouts/FooterComponent.vue';
import PageDark from '@/components/app/templates/PageDark.vue';
import HomeWithImageElement from "@/components/home/HomeWithImageElement.vue";

const components:any[]=[
    ...Icons,
    {
        name:'OutlinedPrimaryIconBtn',
        component:OutlinedPrimaryIconBtn
    },
    {
        name:'OutlinedPurpleBtn',
        component:OutlinedPurpleBtn
    },
    {
        name:'PrimaryIconBtn',
        component:PrimaryIconBtn
    },
    {
        name:'WarningIconBtn',
        component:WarningIconBtn
    },
    {
        name:'DownloadIconBtn',
        component:DownloadIconBtn
    },
    {
        name:'GoBackBtn',
        component:GoBackBtn
    },
    {
        name:'GlobalIconBtn',
        component:GlobalIcon
    },
    {
        name:'SaveIconBtn',
        component:SaveIconBtn
    },
    {
        name:'BlankIconBtn',
        component:BlankIconBtn
    },
    {
        name:'CancelIconBtn',
        component:CancelIconBtn
    },
    {
        name:"PrimaryBtn",
        component:PrimaryBtn
    },
    {
        name:"CancelBtn",
        component:CancelBtn
    },
    {
        name:"ResetBtn",
        component:ResetBtn
    },
    {
        name:"NormalBtn",
        component:NormalBtn
    },
    {
        name:"ExpandedBtn",
        component:ExpandedBtn
    },
    {
        name:"DownloadBtn",
        component:DownloadBtn
    },
    {
        name:"WarningBtn",
        component:WarningBtn
    },
    {
        name:"SaveBtn",
        component:SaveBtn
    },
    {
        name:"CommentBtn",
        component:CommentBtn
    },
    {
        name:"LoaderOverlay",
        component:LoaderOverlay
    },
    {
        name:"WarningError",
        component:WarningError
    },
    {
        name:'ct-image-zoom',
        component:ImageZoom
    },
    {
        name:'ct-video-zoom',
        component:VideoZoom
    },
    {
        name:'OutlinedBtn',
        component:OutlinedBtn
    },
    {
        name:'HeaderComponent',
        component:HeaderComponent
    },
    {
        name:'FooterComponent',
        component:FooterComponent
    },
    {
        name:'PageDark',
        component:PageDark
    },
    {
        name:'HomeWithImageElement',
        component:HomeWithImageElement
    },
    {
        name:'PaginationComponent',
        component:PaginationComponent
    },
    {
        name:"ActiveBtn",
        component:ActiveBtn
    },
    {
        name:"ResetPasswordBtn",
        component:ResetPasswordBtn
    }
];

export default components;
