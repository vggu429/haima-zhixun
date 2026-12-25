// src/stores/app.ts —— 第 3 章 3.2：字典缓存 store
import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getDictItems, type DictItem } from '@/api/dict'

export const useAppStore = defineStore('app', () => {
  // 缓存：key 是字典类型，value 是该项列表
  const dictMap = ref<Record<string, DictItem[]>>({})

  // 正在飞行的请求：手册只做了「结果缓存」，没做「请求去重」。
  // 两个组件同时 loadDict('category') 时，dictMap 都还是空的，
  // 结果就是并发发两次 /dict/items —— 缓存只挡住了后一次、挡不住同时来的。
  // 这里用一个 pending 表把同一个 type 的并发请求合成一个 Promise。
  const pending = new Map<string, Promise<DictItem[]>>()

  async function loadDict(type: string) {
    // 缓存命中直接返回（这个 return 手册专门提醒别漏）
    if (dictMap.value[type]) return dictMap.value[type]

    if (!pending.has(type)) {
      const task = getDictItems(type)
        .then((items) => {
          dictMap.value[type] = items
          return items
        })
        .finally(() => pending.delete(type)) // 成败都要撤，否则失败后再也发不出去
      pending.set(type, task)
    }
    return pending.get(type)!
  }

  // 转成 Naive UI 下拉框要的 options 形态
  function optionsOf(type: string) {
    return (dictMap.value[type] ?? []).map((d) => ({ label: d.label, value: d.code }))
  }

  // 课后任务 3：字典被改过之后，缓存必须失效，否则所有下拉框还显示旧选项。
  // delete 走的是 Proxy 的 deleteProperty，Vue 3 能侦测到，别用赋 undefined 代替
  async function reloadDict(type: string) {
    delete dictMap.value[type]
    return loadDict(type)
  }

  return { dictMap, loadDict, optionsOf, reloadDict }
})