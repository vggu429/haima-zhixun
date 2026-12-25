// src/api/dict.ts —— 第 3 章 3.2：字典接口
import service from './request'
import { listToTree } from '@/utils/treeUtil'

export interface DictItem {
  id: number
  type: string // 字典类型：category / method / ...
  code: string // 存库用的代码
  label: string // 界面显示的文案
  parentId?: number // 分类字典有父子关系，第 4 课时会用到
}

export function getDictItems(type: string) {
  return service.get<never, DictItem[]>('/api/dict/items', { params: { type } })
}

// 课后任务 3：新增一条字典项
export interface CreateDictForm {
  type: string
  code: string
  label: string
  parentId?: number
}

export function createDictItem(data: CreateDictForm) {
  return service.post<never, boolean>('/api/dict/items', data)
}

// 第 4 课时 4.3：字典项 → n-cascader 的选项树
// 手册这里 value 用的是 node.code，然后页面里 Number(categoryId) 传给后端 ——
// 但 code 是 'COURSEWARE' 这种字符串，Number('COURSEWARE') 是 NaN，
// 后端收到的 categoryId 就成了 NaN。筛选用的是 id，所以 value 必须给 id。
type DictNode = { id: number; parentId: number; name: string; code: string; children?: DictNode[] }

export function toCascaderOptions(items: DictItem[]) {
  type Opt = { label: string; value: number; children?: Opt[] }

  // 显式写 listToTree<DictNode>，让 children 进入 T 的类型
  // （手册用 as 断言硬压泛型，根因就是这个 T 里没有 children）
  const tree = listToTree<DictNode>(
    items.map((d) => ({
      id: d.id,
      parentId: d.parentId ?? 0,
      name: d.label,
      code: d.code,
    })),
  )

  // 递归：TreeNode → cascader option
  const convert = (nodes: DictNode[]): Opt[] =>
    nodes.map((n) => ({
      label: n.name,
      value: n.id,
      // 空 children 必须转成 undefined。留 [] 的话 n-cascader 会当成"还有下级但没内容"，
      // 显示一个点不开的箭头
      children: n.children?.length ? convert(n.children) : undefined,
    }))

  return convert(tree)
}