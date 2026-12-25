import { fileURLToPath, URL } from 'node:url'

import vue from '@vitejs/plugin-vue'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      // @ 代表 src 目录，配好后 @/api/request 就等于 src/api/request
      '@': fileURLToPath(new URL('./src', import.meta.url)),
    },
  },
  server: {
    // 联调代理：浏览器同源访问 /api，由 Vite 转发到本机 Train-Core（8101），规避后端未放行 CORS 的跨域问题。
    // 后端 Nacos 部署端口以实训室为准；若走网关，改 target 为网关地址即可。
    proxy: {
      '/api': {
        target: 'http://localhost:8101',
        changeOrigin: true,
      },
      // 本地落盘的封面 / 资料附件，浏览器经 Vite 代理回后端静态目录
      '/uploads': {
        target: 'http://localhost:8101',
        changeOrigin: true,
      },
    },
  },
})