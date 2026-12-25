// src/composables/useChart.ts —— 第 3 章 1.3：把图表的四件事收进一个函数
import { onBeforeUnmount, onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import type { EChartsOption } from 'echarts'

export function useChart() {
  const el = ref<HTMLDivElement | null>(null)

  // 模板里用 :ref="setEl" 绑定。
  // 不能写 ref="el"（字符串 ref 不算"读取"变量，noUnusedLocals 会报 TS6133），
  // 也不能写 :ref="el"（模板会把 ref 自动解包成 DOM 元素，类型对不上 VNodeRef）。
  // 函数 ref 两头都躲开。
  function setEl(value: unknown) {
    el.value = (value as HTMLDivElement | null) ?? null
    // 容器在 v-if 下、数据先到容器后出现：容器挂载后用缓存配置补画
    if (el.value && lastOption) {
      ensureChart()
      chart?.setOption(lastOption, true)
    }
  }
  // 用普通变量而不是 ref：图表实例是个重对象，没有模板要消费它，包进 ref 只是白白加开销
  let chart: echarts.ECharts | null = null
  // 记住上一次的配置：容器尺寸变化后重绘要用它（ECharts 的 resize 不会自动重放 option）
  let lastOption: EChartsOption | null = null

  function handleResize() {
    chart?.resize()
  }

  // 容器绑定后按需初始化；容器在 v-if 下、挂载时尚未出现时，由 setOption 兜底补 init
  function ensureChart() {
    if (!chart && el.value) {
      chart = echarts.init(el.value)
      window.addEventListener('resize', handleResize)
    }
  }

  onMounted(() => {
    ensureChart()
    // 有缓存数据的话，挂载前就 setOption 过，这里补画一次
    if (chart && lastOption) chart.setOption(lastOption)
  })

  // 数据回来后调用：只更新配置，绝不重新 init（否则同一容器上会出现第二个实例，图会叠影）
  function setOption(option: EChartsOption) {
    lastOption = option
    ensureChart()
    chart?.setOption(option, true) // true = 不与旧配置合并，避免上一次的 series 残留
  }

  onBeforeUnmount(() => {
    window.removeEventListener('resize', handleResize)
    chart?.dispose()
    chart = null
  })

  return { el, setEl, setOption }
}