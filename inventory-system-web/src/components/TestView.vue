<script>
import {useCounterStore} from '@/stores/counter.js'
const useCounter = useCounterStore()
</script>
<template>
  <div class="about">
    <h1>This is an test page</h1>
    <el-button type="primary" @click="useCounter.increment">计数</el-button>
    <p>{{useCounter.count}}</p>
  </div>
</template>
<style scoped>
</style>
