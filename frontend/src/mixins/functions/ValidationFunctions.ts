export default {
    methods:{
        checkEmpty(str){
            return !(str?.trim()?.length>0);
        },
        checkEmail(email){
            return !!(email || '').match(/@/);
        },
        checkPasswordStrength(value) {
            return /^(?=.*\d).{8,}$/.test(value);
        }
    }
}