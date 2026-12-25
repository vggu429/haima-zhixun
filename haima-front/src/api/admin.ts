/**
 * 系统管理员模块接口预留：用户管理 / 角色管理 / 学院（租户）管理。
 *
 * 本期用户体系仍由后端认证中心统一签发，前端三个管理页先用本地 mock 演示表格与操作骨架；
 * 下方接口路径按后端预留口径登记，待用户/角色/学院表与管理接口落地后，页面直接切换为真实请求即可。
 */
import service from './request'

/** 系统用户（工号登录） */
export interface AdminUser {
  id: string
  /** 工号 */
  username: string
  name: string
  /** 所属学院编码（租户隔离） */
  orgCode: string
  orgName: string
  /** 角色码：BUILDER / MANAGER / ADMIN */
  roleCode: string
  roleName: string
  /** ENABLED 启用 / DISABLED 禁用 */
  status: 'ENABLED' | 'DISABLED'
  createdAt?: string
}

/** 角色 */
export interface AdminRole {
  roleCode: string
  roleName: string
  /** 职责描述 */
  description: string
  /** 关联菜单路径 */
  menus: string[]
  /** 是否内置角色（内置不可删除） */
  builtin: boolean
}

/** 学院 / 租户 */
export interface AdminOrg {
  orgCode: string
  orgName: string
  contact: string
  memberCount: number
  status: 'ENABLED' | 'DISABLED'
}

// ===== 用户管理（预留） =====
export function getAdminUsers(params?: { keyword?: string; orgCode?: string; roleCode?: string }) {
  return service.get<never, AdminUser[]>('/api/admin/users', { params })
}

export function createAdminUser(data: Partial<AdminUser>) {
  return service.post<never, void>('/api/admin/users', data)
}

export function updateAdminUser(id: string, data: Partial<AdminUser>) {
  return service.put<never, void>(`/api/admin/users/${id}`, data)
}

export function deleteAdminUser(id: string) {
  return service.delete<never, void>(`/api/admin/users/${id}`)
}

// ===== 角色管理（预留） =====
export function getAdminRoles() {
  return service.get<never, AdminRole[]>('/api/admin/roles')
}

export function updateAdminRoleMenus(roleCode: string, menus: string[]) {
  return service.put<never, void>(`/api/admin/roles/${roleCode}/menus`, { menus })
}

// ===== 学院（租户）管理（预留） =====
export function getAdminOrgs() {
  return service.get<never, AdminOrg[]>('/api/admin/orgs')
}

export function updateAdminOrg(orgCode: string, data: Partial<AdminOrg>) {
  return service.put<never, void>(`/api/admin/orgs/${orgCode}`, data)
}

// ===== 系统管理员首页概览 =====
/** 概览通用计数项 */
export interface AdminOverviewItem {
  /** 编码（角色码 / 状态码 / 领域名） */
  key: string
  /** 展示名称 */
  name: string
  count: number
}

/** 系统管理员首页概览数据 */
export interface AdminOverview {
  userTotal: number
  userEnabled: number
  userDisabled: number
  roleCount: number
  orgCount: number
  templateCount: number
  projectTotal: number
  roleDistribution: AdminOverviewItem[]
  statusDistribution: AdminOverviewItem[]
  categoryDistribution: AdminOverviewItem[]
}

/** 拉取系统管理员首页概览（全平台统计） */
export function getAdminOverview() {
  return service.get<never, AdminOverview>('/api/admin/overview')
}
