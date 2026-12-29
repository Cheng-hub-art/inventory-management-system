import { fileURLToPath, URL } from 'node:url'

import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import vueDevTools from 'vite-plugin-vue-devtools'
import path from 'path'

// https://vite.dev/config/
export default defineConfig({
  // 核心：Tomcat 必须配置 base: './' （相对路径，否则页面空白）
  base: './',
  plugins: [
    vue(),
    vueDevTools(),
  ],
  // 核心：强制输出到根目录 dist
  build: {
    outDir: path.resolve(__dirname, 'dist'), // 绝对路径，强制生成在这里
    emptyOutDir: true,
    // 关键：关掉这个，就能正常生成 dist
    rollupOptions: {
      logLevel: 'warn',
      // 关闭 Rollup 写入优化，解决 Windows 不生成文件
      output: {
        manualChunks: undefined
      }
    },
  },
  server: {
    port: 8080,
    host: 'localhost', // 解决 use --host to expose问题
    hmr: true, // 热更新
    open: true, // 自动打开浏览器
    cors: true     // 允许跨域
    // 前端代理配置
    // proxy: {
    //   '/api': {
    //     // target: 'http://localhost:8089/',	//接口地址
    //     // 使用EasyMock地址
    //     target: 'https://mock.mengxuegu.com/mock/67dd0f4db3f51e45c0f7c458/template',
    //     changeOrigin: true,
    //     rewrite: (path) => path.replace(/^\/api/, '')
    //   }
    // }
  },

  resolve: {
    alias: {
      //'@': fileURLToPath(new URL('./src', import.meta.url))
      '@': path.resolve(__dirname, 'src')
    },
  },
  define: {
    'process.env': {
      'BASE_API_IMG': 'http://localhost:8089',
      'BASE_API': 'http://localhost:8089'
    }
  }
})
