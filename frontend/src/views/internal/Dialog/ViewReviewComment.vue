<template>
    <Dialog v-model:visible="showDialog" :style="{ width: '70vw' }" 
    :breakpoints="{ '1199px': '75vw', '575px': '90vw' }" 
    :header="$t('REVIEWS.COMMENT')" :modal="true" @after-hide="afterHide">
        <div class="container my-5">
            <p>
                {{ comment }}
            </p>
        </div>
    </Dialog>
</template>

<script>
import { $t } from '@primevue/themes';

    export default {
        data() {
            return {
                showDialog: false,
                comment: ''
            };
        },
        methods: {
            consultComment(data){
                this.comment = data;
                this.showDialog = true;
            },
            hide(){
                this.afterHide();
                this.showDialog = false;
            },
            afterHide(){
                this.comment = '';
            }
        }
    }
</script>


<style lang="css">
    
</style>