<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script setup>
// 全局样式导入
import '@/styles/global.scss'
</script>

<style scoped>
#app {
  min-height: 100vh;
  background-color: #f5f5f5;
}
</style>