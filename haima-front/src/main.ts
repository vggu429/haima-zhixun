import { createApp } from 'vue'
import './styles/tokens.css'
import './style.css'
import { createPinia } from 'pinia'
import naive from 'naive-ui' // 新增：导入整个组件库
import App from './App.vue'
import router from '@/router'

// 顺序：先 createPinia，再 router（守卫里要用 store）
const pinia = createPinia()
// 新增 .use(naive)：全量注册，之后模板里直接写 <n-button>，不用每页 import
createApp(App).use(pinia).use(router).use(naive).mount('#app')