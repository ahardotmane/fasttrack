<template>
  <div class="w-full mx-auto bg-white">
    <FAQItem
      v-for="(faq, index) in faqs"
      :key="index"
      :title="$t(faq.title)"
      :description="$t(faq.description,{'airportsAsString':airportsAsString,'email':settings?.email,'phone':settings?.phone,'fix':settings?.fix})"
      :initially-expanded="faq.expanded || false"
    />
  </div>
</template>
  
  <script>
import FAQItem from '../common/FAQItem.vue';

export default {
  components: {
    FAQItem
  },
  props:{
    suffix:{
      required:true
    },
    total:{
      required:true
    }
  },
  data() {
    return {
      faqs:[]
    }
  },
  methods: {
    generateData(){
      for(let i=1;i<=this.total;i++){
        this.faqs.push({
          title: `FAQ.Q${this.suffix}${i}`,
          description: `FAQ.A${this.suffix}${i}`,
          expanded: (i==1?true:false)
        })
        console.log(this.$t(`FAQ.A${this.suffix}${i}`))
      }
    }
  },
  created() {
    this.generateData();
  },
  computed: {
    airportsAsString(){
      return this.airportsList?.reduce((a,b)=>a+b.name+"\n","");
    }
  },
}
</script>