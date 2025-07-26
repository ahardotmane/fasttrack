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
    position: relative;
    background-color: var(--fs-lux-color); /* Your solid base color */
    color: #fff; 
    border-radius: 20px;
    padding: 10px;
    width: fit-content;
    cursor: pointer;
    overflow: hidden;
    transition: color 0.3s ease;
}

.go-back::before {
    content: "";
    position: absolute;
    inset: 0;
    background: rgb(var(--v-theme-primary));
    transform: scaleX(0);
    transform-origin: left;
    transition: transform 0.4s ease-in-out;
    z-index: 0;
}

.go-back:hover::before {
    transform: scaleX(1);
}

.go-back > * {
    position: relative;
    z-index: 1;
}
</style>