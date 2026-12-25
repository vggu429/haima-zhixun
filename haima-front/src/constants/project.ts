// 项目相关枚举字典：码值与后端实体 / 枚举对齐，界面展示统一从这里取

/** 项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 本校公开 / DISABLED 已禁用 */
export const PROJECT_STATUS = {
  DRAFT: 'DRAFT',
  REVIEW: 'REVIEW',
  REJECT: 'REJECT',
  APPROVED: 'APPROVED',
  DISABLED: 'DISABLED',
} as const

export type ProjectStatus = (typeof PROJECT_STATUS)[keyof typeof PROJECT_STATUS]

export const PROJECT_STATUS_TEXT: Record<ProjectStatus, string> = {
  DRAFT: '建设中',
  REVIEW: '待审核',
  REJECT: '审核不通过',
  APPROVED: '本校公开',
  DISABLED: '已禁用',
}

/** 状态标签颜色（Naive UI tag type） */
export const PROJECT_STATUS_TYPE: Record<ProjectStatus, 'default' | 'warning' | 'error' | 'success'> = {
  DRAFT: 'default',
  REVIEW: 'warning',
  REJECT: 'error',
  APPROVED: 'success',
  DISABLED: 'error',
}

/** 实训方式（手册“项目类型”同口径：个人 / 团队）：PERSONAL 个人 / TEAM 团队 */
export const PRACTICE_MODE = {
  PERSONAL: 'PERSONAL',
  TEAM: 'TEAM',
} as const

export const PRACTICE_MODE_TEXT: Record<string, string> = {
  PERSONAL: '个人',
  TEAM: '团队',
}

export const PRACTICE_MODE_OPTIONS = [
  { label: '个人', value: PRACTICE_MODE.PERSONAL },
  { label: '团队', value: PRACTICE_MODE.TEAM },
]

/** 实训环境：NONE 无环境 / CODE_EDITOR 代码编辑器 / DEVOPS 全流程 */
export const PRACTICE_ENV = {
  NONE: 'NONE',
  CODE_EDITOR: 'CODE_EDITOR',
  DEVOPS: 'DEVOPS',
} as const

export const PRACTICE_ENV_TEXT: Record<string, string> = {
  NONE: '无环境',
  CODE_EDITOR: '代码编辑器',
  DEVOPS: '全流程',
}

export const PRACTICE_ENV_OPTIONS = [
  { label: '无环境', value: PRACTICE_ENV.NONE },
  { label: '代码编辑器', value: PRACTICE_ENV.CODE_EDITOR },
  { label: '全流程', value: PRACTICE_ENV.DEVOPS },
]

/** 公开范围：ALL 全域公开（跨校） / SCHOOL 本校公开 */
export const PUBLIC_SCOPE = {
  ALL: 'ALL',
  SCHOOL: 'SCHOOL',
} as const

export const PUBLIC_SCOPE_TEXT: Record<string, string> = {
  ALL: '全域公开',
  SCHOOL: '本校公开',
}

/** 审核记录动作：SUBMIT 提交 / APPROVE 通过 / REJECT 驳回 */
export const AUDIT_ACTION_TEXT: Record<string, string> = {
  SUBMIT: '提交审核',
  APPROVE: '审核通过',
  REJECT: '审核驳回',
}

/** 审核日志结果：APPROVED 通过 / REJECTED 不通过（提交时为空） */
export const AUDIT_RESULT_TEXT: Record<string, string> = {
  APPROVED: '通过',
  REJECTED: '不通过',
}

/** 应用领域快捷选项（后端 fieldCategory 等值；后续可改为字典下发） */
export const FIELD_CATEGORY_OPTIONS = [
  '建筑设计',
  '财务',
  '医疗',
  '艺术学',
  '电子与信息',
  '教育与体育',
  '医药卫生',
  '土木建筑',
  '新闻传播',
  '资源环境与安全',
  '生物与化工',
  '能源动力与材料',
  '公共管理与服务',
]

/** 角色中文展示 */
export const ROLE_TEXT: Record<string, string> = {
  BUILDER: '课程建设者',
  MANAGER: '院级管理者',
  ADMIN: '系统管理员',
}

/** 阶段任务状态：DONE 已完成 / DOING 进行中 / TODO 待开始 / REJECT 已驳回 */
export const PHASE_STATUS_TEXT: Record<string, string> = {
  DONE: '已完成',
  DOING: '进行中',
  TODO: '待开始',
  REJECT: '已驳回',
}

/** 阶段任务状态标签颜色 */
export const PHASE_STATUS_TYPE: Record<string, 'success' | 'warning' | 'default' | 'error'> = {
  DONE: 'success',
  DOING: 'warning',
  TODO: 'default',
  REJECT: 'error',
}

/** 系统封面预设：id 标识，css 为渐变背景，供新建表单 / 卡片 / 详情统一复用 */
export const COVER_PRESETS = [
  { id: 'blue', label: '蓝色', css: 'linear-gradient(135deg, #7aa7ff 0%, #4f7df0 100%)' },
  { id: 'pink', label: '粉色', css: 'linear-gradient(135deg, #ff9ec6 0%, #f4568f 100%)' },
  { id: 'cyan', label: '青色', css: 'linear-gradient(135deg, #6fd8e0 0%, #2fc4c9 100%)' },
  { id: 'orange', label: '橙色', css: 'linear-gradient(135deg, #ffb87a 0%, #f58a3d 100%)' },
] as const

/** 未选择封面时的默认系统封面（蓝色） */
export const DEFAULT_COVER = COVER_PRESETS[0].css

/** 封面是否为上传图片地址（预设色块是 css 渐变串，不走图片预览） */
export function isUploadedCover(url?: string): boolean {
  return Boolean(url && (url.startsWith('/uploads') || url.startsWith('http')))
}

/** 字符串稳定哈希（djb2），用于为未选封面的存量项目分散配色 */
function stableHash(str: string): number {
  let h = 5381
  for (let i = 0; i < str.length; i++) {
    h = (h << 5) + h + str.charCodeAt(i)
    h |= 0
  }
  return Math.abs(h)
}

/**
 * 解析封面背景：
 * - 上传图片地址返回空串（由 NImage 渲染）；
 * - 显式选择过的预设渐变原样返回；
 * - 未选择封面的存量项目：按 seed（项目 id / 名称）哈希分散到四套系统渐变，避免清一色蓝色；
 * - 无 seed（新建表单）时回退到默认蓝色渐变。
 */
export function resolveCoverBackground(cover?: string, seed?: string): string {
  if (isUploadedCover(cover)) return ''
  if (cover && cover.startsWith('linear-gradient')) return cover
  if (seed) return COVER_PRESETS[stableHash(seed) % COVER_PRESETS.length].css
  return DEFAULT_COVER
}
