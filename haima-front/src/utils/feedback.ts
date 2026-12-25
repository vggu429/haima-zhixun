// src/utils/feedback.ts
// 第 2 章 1.8：给「非组件环境」用的全局提示
// useMessage() 只能在组件里调用；request.ts 是拦截器，跑在组件树外面，
// 所以这里用 createDiscreteApi 独立渲染一套 message / dialog
import { createDiscreteApi } from 'naive-ui'

const { message, dialog } = createDiscreteApi(['message', 'dialog'])

export { message, dialog }