// 菜单权限清单：每个角色一组菜单。单一事实来源——侧栏渲染和路由守卫都跟着它
import type { RoleCode, MenuItem } from '@/types'
import { h } from 'vue'
import { NIcon, type MenuOption } from 'naive-ui'

// 资源建设二级菜单：按角色职责区分（手册角色核心功能模块）
const BUILDER_RESOURCE: MenuItem[] = [
  { title: '个人项目', path: '/project/mine' },
  { title: '项目广场', path: '/project/square' },
]
const MANAGER_RESOURCE: MenuItem[] = [
  { title: '项目广场', path: '/project/square' },
  { title: '个人项目', path: '/project/mine' },
]
const ADMIN_RESOURCE: MenuItem[] = [
  { title: '项目广场', path: '/project/square' },
  { title: '个人项目', path: '/project/mine' },
]

export const MENU_MAP: Record<RoleCode, MenuItem[]> = {
  BUILDER: [
    { title: '首页看板', path: '/dashboard' },
    { title: '资源建设', path: '/resource', children: BUILDER_RESOURCE },
  ],
  MANAGER: [
    { title: '首页看板', path: '/dashboard' },
    { title: '资源建设', path: '/resource', children: MANAGER_RESOURCE },
  ],
  ADMIN: [
    { title: '首页看板', path: '/dashboard' },
    { title: '资源建设', path: '/resource', children: ADMIN_RESOURCE },
    {
      title: '系统管理',
      path: '/admin',
      children: [
        { title: '用户管理', path: '/admin/users' },
        { title: '角色管理', path: '/admin/roles' },
        { title: '学院管理', path: '/admin/orgs' },
        { title: '字典管理', path: '/dict/list' },
      ],
    },
  ],
}

function renderIcon(icon?: string) {
  if (!icon) return undefined
  return () => h(NIcon, null, { default: () => h('span', icon) })
}

// MenuItem[] → n-menu 的 MenuOption[]，递归支持二级菜单
function toOptions(menus: MenuItem[]): MenuOption[] {
  return menus.map((item) => ({
    label: item.title,
    key: item.path,
    icon: renderIcon(item.icon),
    children: item.children?.length ? toOptions(item.children) : undefined,
  }))
}

export function buildMenuOptions(menus: MenuItem[]): MenuOption[] {
  return toOptions(menus)
}
