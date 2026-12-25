/**
 * AI 项目助手会话接口
 * 后端控制器：/api/assistant/chat（转发 Dify chatflow，未配置时后端返回规则兜底）
 * 文档解析：/api/assistant/parseDoc（docx / xlsx / txt 抽取纯文本）
 * 页面层通过本模块调用，不直接耦合 Dify。
 */
import service from './request'

export interface AssistantMessage {
  role: 'user' | 'assistant'
  content: string
}

/** 会话请求入参，与后端 AssistantChatReq 对齐 */
export interface AssistantChatReq {
  /** 用户输入 */
  message: string
  /** 上传文档解析出的纯文本 */
  docText?: string
  /** 场景：BASIC 基础信息 / FILE 资料说明 / PHASE 阶段任务 */
  scene?: string
  /** Dify 文件库 upload_file_id（parseDoc 阶段上传后回传，聊天时走 files 通道） */
  difyFileId?: string
  /** 上一轮已抽取 / 已确认的结构化建议，本轮抽不到的字段沿用 */
  prevFill?: AssistantFill
  /** 历史消息（预留，会话记忆模式下使用） */
  history?: AssistantMessage[]
}

/** 任务回填建议 */
export interface TaskFill {
  name: string
  taskType?: string
  role?: string
  skillPoints?: string
  taskDescription?: string
}

/** 阶段回填建议 */
export interface PhaseFill {
  name: string
  studyHours?: number
  phaseDescription?: string
  task?: TaskFill
}

/** 助手回填的结构化建议 */
export interface AssistantFill {
  projectTitle?: string
  projectIntro?: string
  /** 应用领域 */
  fieldCategory?: string
  /** 实训方式：PERSONAL / TEAM */
  practiceMode?: 'PERSONAL' | 'TEAM' | string
  /** 实训时长（学时） */
  practiceHours?: number | null
  /** 技能标签 / 应用技术（逗号分隔串） */
  techTags?: string
  /** 涉及课程名称 */
  courseSummary?: string
  /** 实训环境：NONE / CODE_EDITOR / DEVOPS */
  practiceEnv?: string
  /** 教学团队 */
  teamName?: string
  /** 资料说明（FILE 场景） */
  fileDescription?: string
  /** 阶段任务建议（PHASE 场景） */
  phases?: PhaseFill[]
}

/** 发送会话消息，取回助手回复与可选回填建议 */
export function sendAssistantMessage(data: AssistantChatReq) {
  // Dify 推理大文档可能较慢，单独放宽到 60s，避免全局 15s 超时提前断开
  return service.post<never, { reply: string; fill?: AssistantFill }>('/api/assistant/chat', data, {
    timeout: 60000,
  })
}

/** 文档解析结果 */
export interface DocParseResult {
  fileName?: string
  docText: string
  /** Dify 文件库 upload_file_id，聊天时通过 files 通道引用 */
  difyFileId?: string
  unsupported?: boolean
}

/** 上传文档解析为纯文本（docx / xlsx / pdf / txt） */
export function parseAssistantDoc(file: File) {
  const form = new FormData()
  form.append('file', file)
  return service.post<never, DocParseResult>('/api/assistant/parseDoc', form, {
    headers: { 'Content-Type': 'multipart/form-data' },
    timeout: 60000,
  })
}
