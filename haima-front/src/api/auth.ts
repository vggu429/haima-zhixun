/**
 * 认证接口：登录端点由网关 / UAA 统一提供。
 * 联调环境就绪后 baseURL 指向真实网关；在认证服务未接入前，store 会回退白名单演示兜底。
 */
import service from './request'

export interface LoginReq {
  username: string
  password: string
}

/** 登录成功返回：令牌 + 角色 + 用户姓名 + 可选的多角色候选 */
export interface LoginResult {
  token: string
  role: string
  userName?: string
  /** 该账号具备的角色列表（多角色时前端弹角色选择） */
  roles?: string[]
}

/** 账号密码登录（端点路径按网关 / UAA 实际口径调整） */
export function loginApi(data: LoginReq) {
  // silent：认证服务未接入（404 / 网络异常）时不弹全局错误，由 store 回退白名单兜底登录
  return service.post<never, LoginResult>('/api/auth/login', data, { silent: true } as never)
}
