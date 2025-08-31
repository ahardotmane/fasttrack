<template>
    <footer class="d-flex flex-aligned mt-2">
        <div class="d-flex flex-aligned" style="gap: 10px;">
            <router-link to="/privacy-policy">
                <div>{{$t('NAVIGATION.PRIVACY_POLICY')}}</div>
            </router-link>
            <router-link to="/terms-conditions">
                <div>{{$t('NAVIGATION.TERMS_AND_CONDITIONS')}}</div>
            </router-link>
        </div>
        <div class="copy-right">
            © {{ year }} {{ $t('NAVIGATION.COPYRIGHT') }} <a href="/" target="_blank">Fast Track</a>
        </div>
    </footer>
</template>

<script setup>
    import {ref} from 'vue';

    const year = ref((new Date()).getFullYear());
</script>

<style>
footer {
    background: #00112b;
    color: #fff;
    justify-content: space-around;
    padding: 20px;
}
footer a {
    color: #fff;
}
footer a:hover {
    color: #fff9;
}
</style>