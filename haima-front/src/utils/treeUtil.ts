// src/utils/treeUtil.ts —— 第 3 章 4.2：平铺列表 ↔ 树形结构
export interface TreeNode {
  id: number
  parentId: number // 0 表示根节点
  children?: TreeNode[]
}

// ① 平铺 list → 树：两遍遍历 + Map 索引，O(n)
//
// 手册原文这里直接 ({ ...item, children: [] }) 塞进 Map<number, T>，
// 但 T 是调用方传进来的类型，它身上没声明 children，TS 会把刚加上的 children 丢掉，
// 后面 node.children 就报「不存在」。所以这里显式断言一次。
export function listToTree<T extends TreeNode>(list: T[]): T[] {
  const map = new Map<number, T>()
  const roots: T[] = []
  // 第一遍：所有节点按 id 建索引（复制一份，避免改原数据）
  list.forEach((item) => map.set(item.id, { ...item, children: [] } as unknown as T))
  // 第二遍：每个节点找爹，有爹挂到爹的 children，没爹就是根
  list.forEach((item) => {
    const node = map.get(item.id)!
    const parent = map.get(item.parentId)
    if (parent) (parent.children as T[]).push(node)
    else roots.push(node)
  })
  return roots
}

// ② 树 → 平铺（深度优先）
export function treeToList<T extends TreeNode>(tree: T[]): T[] {
  const out: T[] = []
  const walk = (nodes: T[]) => {
    nodes.forEach((node) => {
      const { children, ...rest } = node // 剥掉 children，其余收进 rest
      out.push(rest as unknown as T)
      if (children?.length) walk(children as unknown as T[]) // 有子节点就递归
    })
  }
  walk(tree)
  return out
}

// ③ 按 id 找节点：命中即返回，未命中递归找子树
export function findNode<T extends TreeNode>(tree: T[], id: number): T | null {
  for (const node of tree) {
    if (node.id === id) return node
    if (node.children?.length) {
      const hit = findNode(node.children as unknown as T[], id)
      if (hit) return hit
    }
  }
  return null
}