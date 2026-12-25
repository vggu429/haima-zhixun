/// <reference types="vite/client" />

// 给自定义环境变量加类型，这样 import.meta.env.VITE_API_BASE_URL 是 string 而不是 any
interface ImportMetaEnv {
  readonly VITE_API_BASE_URL: string
}