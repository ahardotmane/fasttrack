<template lang="">
    <v-dialog width="100%" v-model="zoomerVisibleVideo" transition="dialog-bottom-transition">
      <div class="close-btn-zoomer-video pointer" @click="zoomerVisibleVideo=false;">
        <v-icon class="white fz-40">mdi-close</v-icon>
      </div>
        <video controls="controls" class="zoomer-video mx-auto">
          <source :src="zoomerDataVideo" type="video/mp4"/>
          <source :src="zoomerDataVideo" type="video/ogg"/>
        </video>
    </v-dialog>
</template>
<script>
export default {
}
</script>
<style lang="css" scoped>
    .zoomer-video{
      width: fit-content;
      object-fit: cover;
      max-height: 700px;
    }
    .close-btn-zoomer-video{
      position:absolute;
      top:5px;
      right:5px;
    }
</style>