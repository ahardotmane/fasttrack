<template>
    <footer class="d-flex flex-aligned">
        <div class="d-flex flex-aligned" style="gap: 10px;">
            <router-link to="/support">
                <div>Support</div>
            </router-link>
            <router-link to="/privacy-policy">
                <div>Privacy Policy</div>
            </router-link>
        </div>
        <div class="copy-right">
            © {{ year }} Copyright <a href="https://www.vml.com/" target="_blank">VML</a>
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