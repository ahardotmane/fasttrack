<template>
    <div class="page-dark">
        <header-component>
            <div class="header-dark">
                <div class="header-dark-container mx-auto">
                    <hr class="pd-light-hr"/>
                    <slot name="header"></slot>
                </div>
            </div>
        </header-component>
        <div class="dark-container">
            <slot name="content"></slot>
        </div>
        <footer-component></footer-component>
    </div>
</template>
<script setup>
  window.scrollTo({
    top: 0,
    behavior: 'smooth'
  });
</script>
<style>
    .page-dark {
        min-height: 100vh;
        display: flex;
        flex-direction: column;
    }
    .page-dark .dark-container {
        flex: 1;
        padding: 15px;
    }
    .page-dark .nb-container {
        background: #00112b;
        color: #fff;
    }
    .page-dark .nav-btn{
        background: var(--fs-primary-color);
        color: #fff!important;
    }
    .page-dark .nav-btn a.nb-link{
        color: #fff;
    }
    .page-dark a.nb-link {
        color: #ffffffd9;
    }
    .page-dark a.nb-link:hover {
        color: #fff;
    }
    .page-dark .nav-logo {
        color: #fff !important;
    }
    .page-dark .header-dark {
        background: #00112b;
        color: #fff;
        font-size: 30px;
        font-weight: 700;
        position: relative;
        padding-top: 30px;
        border-bottom: 1px solid #BDBDBD;
        box-shadow: 0 0 0px 1px #00000030;
    }
    .page-dark hr.pd-light-hr {
        position: absolute;
        top: -5px;
        width: 96%;
        left: 2%;
        height: fit-content;
        color: #fff;
    }
    .page-dark nav.nb-default {
        background: #00112b;
    }
    .page-dark .header-dark-container{
        max-width: 1200px;
        padding: 20px;
        padding-top: 0;
    }
    .page-dark a.router-link-active.nb-link {
      color: #fff;
    }
</style>