<script setup lang="ts">
    import { ref } from 'vue';
    import SimpleSideBarLink from './SimpleSideBarLink.vue';

    const props = defineProps({link: Object, active: Boolean,validate: Function});
    const isOpen = ref(false);
    const defaultHieght = ref(35 * props.link.children?.filter(e=>props.validate(e))?.length);
</script>
<template>
    <div class="side-bar-link-parent">
        <div class="side-bar-link-parent-element d-flex flex-aligned" :class="{'open': isOpen, 'active': active}"  @click="isOpen = !isOpen">
            <component v-if="link.svg" :is="link.svg" class="side-bar-icon"/>
            <v-icon v-else class="side-bar-icon">{{ link.icon }}</v-icon>
            <el-tooltip :disabled="!link?.tooltip" :content="link?.tooltip" placement="right" effect="dark" :show-after="100">
                <div class="side-bar-title">{{ link.title }}</div>
            </el-tooltip>
            <div class="side-bar-link-parent-left-btn">
                <v-icon icon="mdi mdi-chevron-left"></v-icon>
            </div>
        </div>
        <div class="side-bar-link-childrens" :style="{'height': (isOpen ? `${defaultHieght}px` : 0)}">
            <template v-for="(children, key) in link.children" :key="`link-children-${key}}`">
                <SimpleSideBarLink v-if="props.validate(children)"  class="side-bar-link-children" :link="children"/>
            </template>
        </div>
    </div>
</template>
<style>
    .side-bar-link-parent-left-btn {
        margin-left: auto;
        margin-right: 3px;
    }
    .side-bar-link-title {
        flex: 1;
    }
    .side-bar-link-parent-element, .side-bar-link {
        width: 265px;
        gap: 2px;
        margin: 5px 12.5px;
        height: 45px;
        padding: 5px 14px;
        border-radius: 8px;
        padding-right: 3px;
        cursor: pointer;
        color: var(--sd-color-1);
        margin-top: 7px;
        overflow: hidden;
        position: relative;
        transition: background-color .3s cubic-bezier(0.4, 0, 1, 1), color .3s cubic-bezier(0.6, -0.28, 0.74, 0.05), width .6s ease;
        padding-left: 20px;
    }
    .side-bar-link-parent-element:hover, .side-bar-link:hover, .side-bar-link-parent-element.open {
        background: #e8e8e8;
        box-shadow: 0 0 3px #0000004f;
        color: var(--sd-color-2);
    }
    .side-bar-link-parent-element.active, .side-bar-link.active, a.router-link-active.side-bar-link {
        background: var(--fs-primary-color);
        color: #fff;
        box-shadow: 0 0 3px #0000004f;
    }
    .side-bar-icon {
        width: 26px !important;
        height: 26px !important;
        font-size: 24px!important;
        margin-right: 5px!important;
        min-width: 26px!important;
    }
    .side-bar-link-parent a.side-bar-link {
        margin: 0;
        background: transparent !important;
        height: 35px;
        border-radius: 0;
        margin-left: 40px !important;
        border-left: 1.6px solid;
        width: calc(100% - 40px);
        transition: width .6s ease, border-width .1s ease .1s, color .4s ease;
    }
    .side-bar-link-parent  .side-bar-link:hover{
         box-shadow: none;
    }
    .side-bar-link-parent .side-bar-link.active,  .side-bar-link-parent .side-bar-link.router-link-active{
        color: var(--fs-primary-color);
        box-shadow: none;
    }
    .side-bar-title {
        font-weight: 600;
        height: 100%;
        display: flex;
        align-items: center;
        white-space: nowrap;
    }
    .side-bar-link-childrens {
        overflow: hidden;
        transition: height .75s ease-in-out, margin-left .4s ease;
    }
    .open .side-bar-link-parent-left-btn {
        rotate: -90deg;
    }
    .side-bar-title, .side-bar-link-parent-left-btn {
        transition: opacity .6s ease-in, opacity .6s ease-in, rotate .5s ease;
        transition-delay: .2s;
    }

    .closed .side-bar-title, .closed .side-bar-link-parent-left-btn {
        opacity: 0;
        transition: opacity .15s ease-out;
        transition-delay: 0s;
    }

    @media (max-width: 768px) {
        .closed .side-bar-title, .closed .side-bar-link-parent-left-btn {
            opacity: 1;
            transition: opacity .15s ease-out;
            transition-delay: 0s;
        }
    }

    .closed .side-bar-link-parent-element, .closed .side-bar-link, .closed a.side-bar-link {
        width: 64.5px;
    }
    .closed .side-bar-link-childrens {
        margin-left: -27.5px;
    }
    .closed .side-bar-link-parent a.side-bar-link {
        border: 0;
    }
</style>