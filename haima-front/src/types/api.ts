/**
 * 统一响应契约（以后端 common-core 的 OutVo / ResultPage 为准）
 *
 * 后端 OutVo<T>：code / msg / success / data
 * 后端 ResultPage<T>：page / pageSize / pageCount / totalNumber / data
 * 前端所有分支只认 code，不看 HTTP 状态码——HTTP 200 也可能业务失败。
 */

/** 业务码：后端基础码为 SUCCESS / ERROR，令牌与权限码由网关 / UAA 下发，这里放宽为 string */
export type BizCode =
  | 'SUCCESS'
  | 'ERROR'
  | 'PARAM_ERROR'
  | 'NO_PERMISSION'
  | 'TOKEN_EXPIRED'
  | 'REFRESH_TOKEN_ERROR'
  | 'LOGIN_OTHER_PLACES'
  | 'SYSTEM_ERROR'
  | (string & {})

export interface OutVo<T = unknown> {
  code: BizCode
  /** 响应消息（后端字段名是 msg，不是 message） */
  msg: string
  /** 成功标识：code 非 SUCCESS 时后端置为 false */
  success: boolean
  data: T
}

/** 后端分页结果，字段名与 ResultPage 对齐 */
export interface ResultPage<T> {
  /** 当前页 */
  page: number
  /** 每页条数 */
  pageSize: number
  /** 总页数 */
  pageCount: number
  /** 总条数 */
  totalNumber: number
  /** 当前页记录 */
  data: T[]
}

/** 自定义错误：把 code 和消息带到页面 catch 里 */
export class BizError extends Error {
  code: string

  constructor(vo: OutVo) {
    super(vo.msg)
    this.name = 'BizError'
    this.code = vo.code
  }
}
