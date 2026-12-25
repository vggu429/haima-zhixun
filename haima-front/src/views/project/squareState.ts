/**
 * 项目广场列表的共享状态（模块级单例）
 * 从详情页返回时组件会重新挂载，这里把筛选条件、页码、每页条数保存在模块作用域，
 * 重新进入即可恢复上次的搜索与分页状态（3.4.2 状态保留）。
 */
import { reactive, ref } from 'vue'

export interface SquareFilters {
  /** 项目名称（模糊） */
  projectTitle: string
  /** 创建人姓名（模糊） */
  creatorName: string
  /** 应用领域多选 */
  fieldCategory: string[]
  /** 实训方式多选 */
  practiceMode: string[]
  /** 实训环境多选 */
  practiceEnv: string[]
  /** 公开范围：self 本校 / global 全域 */
  scope: 'self' | 'global'
  /** 学时下限（含，空表示不限） */
  hoursMin: number | null
  /** 学时上限（含，空表示不限） */
  hoursMax: number | null
  /** 排序：latest 最新发布 / cite 引用最多 */
  sortBy: 'latest' | 'cite'
}

const filters = reactive<SquareFilters>({
  projectTitle: '',
  creatorName: '',
  fieldCategory: [],
  practiceMode: [],
  practiceEnv: [],
  scope: 'self',
  hoursMin: null,
  hoursMax: null,
  sortBy: 'latest',
})

const page = ref(1)
const pageSize = ref(12)

/** 重置筛选与分页（点「重置」时调用） */
export function resetSquareState() {
  filters.projectTitle = ''
  filters.creatorName = ''
  filters.fieldCategory = []
  filters.practiceMode = []
  filters.practiceEnv = []
  filters.scope = 'self'
  filters.hoursMin = null
  filters.hoursMax = null
  filters.sortBy = 'latest'
  page.value = 1
  pageSize.value = 12
}

export function useSquareState() {
  return { filters, page, pageSize }
}
