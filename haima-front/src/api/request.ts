/**
 * 第 4 课时：业务码分流（token 单例刷新 / 互踢去重登出 / 完整 switch）
 */
import axios, { type AxiosRequestConfig, type InternalAxiosRequestConfig } from 'axios'
import type { OutVo } from '@/types/api'
import { BizError } from '@/types/api'
import { useUserStore } from '@/stores/user'
import router from '@/router'
// 第 2 章 1.8：组件树外用的提示（不能用 useMessage，那是组件内才有的）
import { message, dialog } from '@/utils/feedback'

const service = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL,
  timeout: 15000,
})

// ============ 请求拦截器 ============
service.interceptors.request.use((config: InternalAxiosRequestConfig) => {
  const user = useUserStore()

  // 后端鉴权头（与 common-core RequestHeaderConstants 对齐）：
  // accessToken 令牌、userType 用户归属(BUSER/CUSER)、saasId 租户、platformCode 平台编码
  if (user.token) {
    config.headers.accessToken = user.token
    // 注意：联调阶段不发 Authorization: Bearer 头。
    // 后端 OAuth2 资源服务器一旦收到 Bearer 头就会校验 JWT 签名，
    // mock 令牌解析失败会直接 401；接真实认证中心后再按网关口径恢复 Bearer 透传。
  }
  config.headers.userType = 'BUSER'
  config.headers.saasId = user.tenantId || '1'
  config.headers.platformCode = 'TRAIN'

  const debugCode = localStorage.getItem('MOCK_CODE')
  if (import.meta.env.DEV && debugCode) {
    config.params = { ...config.params, mockCode: debugCode }
  }

  return config
})

// ============================================================
// 4.2 token 过期的单例刷新
//
// refreshing 和 logoutLock 必须定义在【模块顶层】。
// 写进函数里就成了局部变量，单例和锁全部失效——这是本节最大的坑。
// ============================================================
let refreshing: Promise<string> | null = null // 模块级：全工程一份
let logoutLock = false // 模块级锁

function refreshToken(): Promise<string> {
  if (!refreshing) {
    // 用裸 axios，避免刷新请求再过拦截器造成死循环
    refreshing = axios
      .post<OutVo<{ token: string }>>(
        `${import.meta.env.VITE_API_BASE_URL}/auth/refresh`,
        { refreshToken: localStorage.getItem('refreshToken') },
      )
      .then((r) => {
        const token = r.data.data.token
        useUserStore().setToken(token)
        return token
      })
      .finally(() => {
        // 成败都要释放，否则下次无法再刷新（这个 finally 漏了就是"只能刷新一次"）
        refreshing = null
      })
  }
  return refreshing
}

async function refreshAndRetry(config: AxiosRequestConfig) {
  try {
    const token = await refreshToken()
    return await service.request({
      ...config, // 原样重放：地址、参数、方法不变
      headers: { ...config.headers, Authorization: `Bearer ${token}` },
    })
  } catch {
    // 刷新失败：清登录态，不再重试（这就是手册说的"返回 REFRESH_TOKEN_ERROR"）
    forceLogout('REFRESH_TOKEN_ERROR')
    throw new BizError({
      code: 'REFRESH_TOKEN_ERROR',
      msg: '登录已失效，请重新登录',
      success: false,
      data: null,
    })
  }
}

// ============================================================
// 4.3 异地互踢：去重登出
// ============================================================
function forceLogout(code: string) {
  if (logoutLock) return // 并发时只弹一个框
  logoutLock = true

  const user = useUserStore()
  user.reset() // 清 store 与 localStorage
  localStorage.removeItem('refreshToken')

  // 第 2 章 1.8：alert 换成 dialog，改成「点确定再跳」
  dialog.warning({
    title: '提示',
    content:
      code === 'LOGIN_OTHER_PLACES'
        ? '账号已在其他设备登录，请重新登录。'
        : '登录已失效，请重新登录。',
    positiveText: '去登录',
    closable: false,
    maskClosable: false,
    onPositiveClick: () => {
      logoutLock = false // 手动解锁，否则第一次互踢后就再也弹不出来了
      router.replace({
        path: '/login',
        query: { redirect: router.currentRoute.value.fullPath },
      })
    },
    // 兜底：万一用户按 ESC 关掉弹窗，锁也要解开，不然提示永久失效
    onClose: () => {
      logoutLock = false
    },
  })
}

/**
 * 无权限（403 / NO_PERMISSION）：清除本地凭证并跳转登录页。
 * 与异地互踢不同，这里不弹确认框，直接回登录态。
 */
function handleForbidden() {
  const user = useUserStore()
  user.reset()
  localStorage.removeItem('refreshToken')
  router.replace({
    path: '/login',
    query: { redirect: router.currentRoute.value.fullPath },
  })
}

// ============================================================
// 4.4 完整 switch
// ============================================================
service.interceptors.response.use(
  async (res): Promise<any> => {
    const vo = res.data as OutVo

    switch (vo.code) {
      case 'SUCCESS':
        return vo.data // 拆壳

      case 'TOKEN_EXPIRED':
        // 无感刷新后重放原请求，用户看不到这一步
        return refreshAndRetry(res.config)

      case 'REFRESH_TOKEN_ERROR':
      case 'LOGIN_OTHER_PLACES':
        forceLogout(vo.code)
        return Promise.reject(new BizError(vo))

      case 'NO_PERMISSION':
        // 无权限：清除本地凭证并回到登录页（检查点 1.3.2 口径）
        handleForbidden()
        return Promise.reject(new BizError(vo))

      default:
        // 参数错误等：弹提示，方便对着后端日志查；静默请求（如登录兜底）不弹全局错误
        if (!(res.config as any)?.silent) {
          message.error(vo.msg || '请求失败，请稍后重试')
        }
        return Promise.reject(new BizError(vo))
    }
  },
  (error) => {
    const status = error.response?.status as number | undefined
    const vo = error.response?.data as OutVo | undefined
    const code = vo?.code

    // 412：异地登录互踢（后端也可能通过业务码 LOGIN_OTHER_PLACES 返回）
    if (code === 'LOGIN_OTHER_PLACES' || status === 412) {
      forceLogout('LOGIN_OTHER_PLACES')
      return Promise.reject(
        new BizError(vo ?? { code: 'LOGIN_OTHER_PLACES', msg: '账号已在其他设备登录', success: false, data: null }),
      )
    }

    // 401：令牌缺失 / 失效，清登录态回登录页
    if (status === 401) {
      forceLogout('REFRESH_TOKEN_ERROR')
      return Promise.reject(
        new BizError(vo ?? { code: 'REFRESH_TOKEN_ERROR', msg: '登录已失效，请重新登录', success: false, data: null }),
      )
    }

    // 403 / 业务无权限：清凭证并回登录页（检查点 1.3.2 口径）
    if (code === 'NO_PERMISSION' || status === 403) {
      handleForbidden()
      return Promise.reject(
        new BizError(vo ?? { code: 'NO_PERMISSION', msg: '无权限访问该资源', success: false, data: null }),
      )
    }

    if (!(error.config as any)?.silent) {
      message.error('网络异常，请稍后重试')
      console.error('网络异常', error)
    }
    return Promise.reject(error)
  },
)

export default service