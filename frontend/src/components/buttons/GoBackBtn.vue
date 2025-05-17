<template lang="">
    <div class="go-back pointer" @click="$router.push({ name: routeName })">
        <v-icon class="fz-22">{{icon?icon:'mdi-arrow-left-bold'}}</v-icon>
        <span>{{text}}</span>
    </div>
</template>
<script>
export default {
    props: ["routeName", "text","icon"]
}
</script>
<style lang="css" scoped>
.go-back {
    background: linear-gradient(rgb(var(--v-theme-primary)) 0 0) var(--p, 0) / var(--p, 0) no-repeat;
    transition: .6s, background-position 0s;
    width: fit-content;
    border-radius: 20px;
    padding: 10px;
}

.go-back:hover {
    --p: 100%;
    color: #fff;
}
</style>