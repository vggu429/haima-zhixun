// 管理端需要的全局类型

/**
 * 角色码：与后端对齐
 * BUILDER 课程建设者 / MANAGER 院级管理者 / ADMIN 系统管理员
 */
export type RoleCode = 'BUILDER' | 'MANAGER' | 'ADMIN'

// 用户资料：顶栏显示的名字就来自这里
export interface UserProfile {
  name: string
}

// 菜单项：标题 + 跳转地址 + 可选图标 + 可选二级菜单
export interface MenuItem {
  title: string
  path: string
  icon?: string
  children?: MenuItem[]
}
