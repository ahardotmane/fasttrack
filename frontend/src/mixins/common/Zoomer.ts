import { mapActions, mapWritableState } from "pinia";
import { useZoomer } from "@/stores/zoomer";

export default{
    computed: {
        ...mapWritableState(useZoomer,['flexibleMode','zoomerData','zoomerVisible','zoomerDataVideo','zoomerVisibleVideo'])
    },
    methods: {
        ...mapActions(useZoomer,['setZoomerData','setZoomerVisibility','setZoomerDataVideo','setZoomerVisibilityVideo']),
        hideZoom(){
            this.setZoomerVisibility(false);
        },
        hideVideoZoom(){
            this.setZoomerVisibilityVideo(false);
        },
        showVideoZoom(){
            this.setZoomerVisibilityVideo(true);
        },
        showZoom(){
            this.setZoomerVisibility(true);
        },
        showZoomVideo(src){
            this.setZoomerDataVideo(src);
            this.showVideoZoom();
        },
        enableFlexibleMode(){
            this.flexibleMode = true;
        },
        showZoomImage(src){
            this.setZoomerData(src);
            this.showZoom();
        },
        showZoomImageWithComment(src,title,comment,callback){
            this.setZoomerData([{
                title: title,
                src: src,
                comment:comment,
                callback:callback
            }]);
            this.showZoom();
        },
        showZoomImageWithTitle(src,title){
            this.setZoomerData([{
                title: title,
                src: src
            }]);
            this.showZoom();
        },
        showZoomImages(images){
            this.setZoomerData(images);
            this.showZoom();
        },
        showZoomImagesCustom(data){
            this.setZoomerData(data);
            this.showZoom();
        }
    },
}