import CommentsService from '@/services/business/CommentsService'
import axios from 'axios'

export default {
  data() {
    return {
      commentService: new CommentsService(this, axios),
      comments: {}
    }
  },
  methods: {
    addCommentHandlerV2(key, newData,comments) {
      if (!comments[key]) comments[key] = []
      comments[key].unshift(newData)
    },
    addCommentHandler(key, newData) {
      if (!this.comments[key]) this.comments[key] = []
      this.comments[key].unshift(newData)
    },
    addCommentReplyHandler(key, commentId, newData) {
      if (!this.comments[key]) return
      let el = this.comments[key].filter((e) => e.id === commentId)
      if (el?.length > 0) {
        el = el[0]
        if (!el?.replies) el['replies'] = []
        el['replies'].unshift(newData)
      }
    },
    getCommentData(data){
      if(!data||data?.trim()==='') return "";
      return data;
    }
  }
}
