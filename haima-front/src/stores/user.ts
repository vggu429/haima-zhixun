import { ref, computed } from 'vue'
import { defineStore } from 'pinia'
import type { RoleCode, UserProfile, MenuItem } from '@/types'
import { MENU_MAP } from '@/constants/menu'
import { ROLE_TEXT } from '@/constants/project'
import { BizError } from '@/types/api'
import { loginApi } from '@/api/auth'

/** localStorage 里的角色码做一次兜底映射，避免脏值落到 MENU_MAP 取到 undefined */
const ROLE_FALLBACK: Record<string, RoleCode> = {
  BUILDER: 'BUILDER',
  MANAGER: 'MANAGER',
  ADMIN: 'ADMIN',
  // 前次课旧码兼容
  COLLEGE_ADMIN: 'MANAGER',
}

function parseRole(raw: string | null): RoleCode {
  return ROLE_FALLBACK[raw ?? ''] ?? 'BUILDER'
}

/** 把后端 / 白名单下发的角色码列表清洗为合法 RoleCode 数组 */
function parseRoles(raw: string[] | null | undefined): RoleCode[] {
  if (!raw?.length) return []
  return raw.map((r) => ROLE_FALLBACK[r ?? '']).filter((r): r is RoleCode => Boolean(r))
}

/**
 * 演示账号白名单（账号 → 密码 / 角色候选）。
 * 真实环境由后端认证中心统一鉴权，此处先在前端做账号密码校验，避免任意账号直接登录。
 * roles 为该账号具备的角色；多于一个时登录后弹出角色选择。
 */
const ACCOUNT_WHITELIST: Record<string, { password: string; roles: RoleCode[] }> = {
  admin: { password: '123456', roles: ['ADMIN'] },
  edu: { password: '123456', roles: ['MANAGER'] },
  builder01: { password: '123456', roles: ['BUILDER'] },
}

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') ?? '')
  const tenantId = ref(localStorage.getItem('tenantId') ?? '1')

  // 用户资料：刷新后从 localStorage 恢复，顶栏靠它显示"当前登录人是谁"
  const profile = ref<UserProfile>({
    name: localStorage.getItem('userName') ?? '',
  })

  const role = ref<RoleCode>(parseRole(localStorage.getItem('role')))

  // 该账号具备的全部角色：多于一个时登录后弹出选择；菜单仍按当前 role 派生
  const availableRoles = ref<RoleCode[]>(parseRoles(localStorage.getItem('availableRoles')?.split(',') ?? null))

  // 菜单是角色的"派生数据"：不单独存，role 一变就自动重算
  const menus = computed<MenuItem[]>(() => MENU_MAP[role.value] ?? [])

  /** 当前角色中文名，顶栏展示用 */
  const roleName = computed(() => ROLE_TEXT[role.value] ?? '')

  function setToken(t: string) {
    token.value = t
    localStorage.setItem('token', t) // 存一份到浏览器，刷新不丢
  }

  /** 持久化角色候选与当前角色 */
  function persistRoles(roles: RoleCode[], current: RoleCode) {
    availableRoles.value = roles
    role.value = current
    localStorage.setItem('availableRoles', roles.join(','))
    localStorage.setItem('role', current)
  }

  /**
   * 登录：优先调用后端认证端点，成功后保存令牌、角色、用户名；
   * 认证服务未就绪（报错 / 无令牌）时回退白名单演示兜底，方便演示三类菜单。
   * 账号不在白名单或密码不匹配时抛错，不落登录态，由页面提示。
   */
  async function login(form: { username: string; password: string }) {
    const account = form.username.trim()

    // 1. 优先提交后端认证
    try {
      const res = await loginApi({ username: account, password: form.password })
      if (res?.token) {
        profile.value = { name: res.userName || account }
        const roles = parseRoles(res.roles)
        const current = roles.length ? roles[0] : parseRole(res.role)
        token.value = res.token
        persistRoles(roles.length ? roles : [current], current)
        localStorage.setItem('token', token.value)
        localStorage.setItem('userName', profile.value.name)
        return
      }
    } catch (e) {
      // 认证服务未接入 / 不可达：落到白名单演示兜底，拦截器已弹过网络提示
      console.warn('[login] 后端认证未就绪，回退演示账号：', e)
    }

    // 2. 白名单演示兜底
    const matched = ACCOUNT_WHITELIST[account]
    if (!matched || matched.password !== form.password) {
      throw new BizError({
        code: 'LOGIN_FAILED',
        msg: '账号或密码错误，请使用演示账号登录',
        success: false,
        data: null,
      })
    }

    profile.value = { name: account }
    token.value = 'mock-token-' + Date.now()
    persistRoles(matched.roles, matched.roles[0])
    localStorage.setItem('token', token.value)
    localStorage.setItem('userName', account)
  }

  /** 选择 / 切换角色：更新当前角色并落本地缓存，菜单随之重算 */
  function switchRole(r: RoleCode) {
    role.value = r
    localStorage.setItem('role', r)
  }

  function reset() {
    token.value = ''
    profile.value = { name: '' }
    role.value = 'BUILDER'
    availableRoles.value = []
    localStorage.removeItem('token')
    localStorage.removeItem('refreshToken')
    localStorage.removeItem('userName')
    localStorage.removeItem('role')
    localStorage.removeItem('availableRoles')
  }

  return { token, tenantId, profile, role, roleName, menus, availableRoles, setToken, login, switchRole, reset }
})
