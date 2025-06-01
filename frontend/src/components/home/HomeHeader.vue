<template>
  <HeaderComponent class="home-header d-flex">
    
  </HeaderComponent>
  <top-image />
</template>
<style>
header.home-header {
  min-height: 10vh;
  min-height: 10svh;
  flex-direction: column;
}
.home-header-container {
  flex: 1;
  padding: 20px;
  max-width: 1200px;
  margin: auto;
  flex-direction: column;
  align-items: center;
  justify-content: space-around;
}
.home-header-title {
  font-size: 45px;
  font-weight: bold;
  max-width: 800px;
  width: 90%;
  min-width: 300px;
  padding: 20px 0;
  text-align: center;
  font-family: Inter, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu,
    Cantarell, 'Fira Sans', 'Droid Sans', 'Helvetica Neue', sans-serif;
}
span.primary {
  color: #0a47ed;
}
.home-header-description {
  max-width: 750px;
  text-align: center;
  width: 88%;
  min-width: 300px;
  color: #2a2a2a;
  padding: 20px 0;
}
.home-header-btns {
  width: fit-content;
  display: flex;
  gap: 11px;
  padding: 20px;
  margin: auto;
}
.home-btn {
  min-height: 45px;
  width: 150px;
  font-size: 14px !important;
  box-shadow: none !important;
}
</style>
