<template >
    <div class="d-flex flex-center flex-column gap-15 h-80vh">
        <div class="svg-server-down-container">
            <img src="@/assets/img/access-required.png" class="svg-server-down"/>
        </div>
        <h5 class="text-center">
            You don't have access to our application, you need to request access by contacting us.
        </h5>
        <router-link to="/support?demo=1">
            <PrimaryBtn>
                <v-icon>mdi-security</v-icon>
                 <span>Get Access</span>
            </PrimaryBtn>
        </router-link>
    </div>
</template>
<script>
export default {
    
}
</script>
<style lang="css" scoped>
    .svg-server-down-container{
        max-width:50%;
        display: flex;
    }
    .svg-server-down{
        max-width:100%;
        max-height:100%;
    }
    .server-down-text {
        font-size: 2em;
        opacity: 0;
        animation: fadeIn 3s forwards;
    }

    @keyframes fadeIn {
        0% {
            opacity: 0;
        }
        100% {
            opacity: 1;
        }
    }
    </style>