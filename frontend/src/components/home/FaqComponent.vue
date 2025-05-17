<template>
        <div class="home-faq d-flex">
            <div class="home-faq-container d-flex">
                <div class="home-faq-left">
                    <div class="home-title" style="text-align: left;">Frequently <br/>Asked Questions</div>
                    <div class="home-description" style="text-align: left;margin-bottom:15px;">Can't find the answer you are looking for?</div>
                    <router-link to="/" style="height: 40px">
                        <outlined-btn type="primary" class="faq-btn">
                            Support
                            <v-icon class="faq-home-arrow">mdi mdi-chevron-double-right</v-icon>
                        </outlined-btn>
                    </router-link>
                </div>
                <div class="home-faq-right">
                    <el-collapse  accordion>
                        <el-collapse-item class="faq-home-collapse" v-for="(data, index) in faq" :key="`faq${index}`" :name="index" :title="data.question">
                            <div v-html="data.answer" />
                        </el-collapse-item>
                    </el-collapse>
                </div>
            </div>
        </div>
</template>

<script setup>
    import {ref} from 'vue';
    import faqDatq from '@/globalvars/home/faq';

    const faq = ref(faqDatq);
</script>

<style>
.home-faq {
    background: #f9faff;
    border-top: 1px solid #EEEEEE;
    border-bottom: 1px solid #EEEEEE;
    padding: 30px 20px;
}
.home-faq-container {
    max-width: 900px;
    margin: auto;
    gap: 20px;
    flex: 1;
}
.home-faq-left {
    width: 50%;
    max-width: 300px;
    padding-top: 10px;
}
.home-faq .el-collapse {
    border: none;
}
.home-faq-right {
    flex: 1;
    margin-left: 20px;
}
.faq-home-collapse {
    margin: 10px 0;
    background: #fff;
    border-radius: 10px;
    padding: 0px 10px;
    border: 1px solid #E0E0E0;
}
.faq-home-collapse button, .faq-home-collapse .el-collapse-item__content,.faq-home-collapse .el-collapse-item__wrap {
    background: transparent;
    border: none;
}
.faq-home-collapse > button {
    font-size: 16px;
    padding-left: 5px;
    font-weight: 600;
    color: black !important;
}
.faq-home-collapse .el-collapse-item__content {
    border-top: 1px solid #E0E0E0 !important;
    padding-top: 5px;
}
@media screen and (max-width: 750px) {
    .home-faq-container {
        flex-direction: column;
    }
    .home-faq-left {
        width: 100%;
        max-width: 100%;
        flex: 1;
        display: flex;
        flex-direction: column;
        align-items: center;
    }
    .home-faq-left br {
        display: none;
    }
}
</style>