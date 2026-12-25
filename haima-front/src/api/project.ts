/**
 * 项目资源 / 审核 业务接口层
 * 后端控制器：/api/projectResource、/api/projectAuditLog
 * service 拦截器已统一拆壳，这里的返回类型就是「OutVo.data」的类型。
 */
import service from './request'
import type { ResultPage } from '@/types/api'
import type {
  ProjectResource,
  ProjectPageQuery,
  AuditLogItem,
  AuditSubmitReq,
  CourseRef,
  PhaseTask,
  PhaseTaskStatus,
  ProjectFile,
} from '@/types/project'

/** 保存（新增 / 编辑）入参，字段与后端 ProjectResourceReq 对齐 */
export interface SaveProjectReq {
  id?: string
  projectTitle: string
  fieldCategory?: string
  practiceMode?: string
  practiceHours?: number
  techTags?: string
  coverImage?: string
  projectIntro?: string
  introVideo?: string
  teamName?: string
  practiceEnv?: string
  /** 公开范围：ALL 全域公开 / SCHOOL 本校公开 */
  publicScope?: 'ALL' | 'SCHOOL'
  courseIds?: string[]
  /** 项目资料附件列表 */
  files?: ProjectFile[]
  /** 阶段任务树（阶段 → 任务两层） */
  phases?: PhaseTask[]
}

/** 1. 我的项目分页（后端强制按当前登录人 creatorId 过滤） */
export function getMyProjectPage(params: ProjectPageQuery) {
  return service.get<never, ResultPage<ProjectResource>>('/api/projectResource/myPage', { params })
}

/** 2. 项目详情（含涉及课程 courses） */
export function getProjectById(id: string) {
  return service.get<never, ProjectResource>('/api/projectResource/getById', { params: { id } })
}

/** 3. 新增 / 编辑项目（保存为建设中） */
export function saveProject(data: SaveProjectReq) {
  return service.post<never, ProjectResource>('/api/projectResource/saveOrUpdate', data)
}

/** 4. 提交审核 */
export function submitProjectAudit(data: AuditSubmitReq) {
  return service.post<never, void>('/api/projectResource/submitAudit', data)
}

/** 5. 项目审核记录分页（按项目 ID） */
export function getAuditLogPage(params: { projectId: string; page: number; pageSize: number }) {
  return service.get<never, ResultPage<AuditLogItem>>('/api/projectResource/auditLogPage', { params })
}

/** 6. 项目广场（审核通过 / 本校公开） */
export function getSquarePage(params: ProjectPageQuery) {
  return service.get<never, ResultPage<ProjectResource>>('/api/projectResource/squarePage', { params })
}

/** 7. 待审核列表 */
export function getAuditPage(params: ProjectPageQuery) {
  return service.get<never, ResultPage<ProjectResource>>('/api/projectResource/auditPage', { params })
}

/** 8. 审核操作（通过 / 不通过） */
export function auditProject(data: AuditSubmitReq) {
  return service.post<never, void>('/api/projectResource/audit', data)
}

/** 9. 逻辑删除项目 */
export function removeProject(id: string) {
  return service.post<never, void>('/api/projectResource/remove', { id })
}

/** 10. 复制项目（后端拷贝主表 + 课程 + 附件 + 阶段，生成建设中新项目） */
export function copyProject(id: string, projectTitle?: string) {
  return service.post<never, ProjectResource>('/api/projectResource/copy', { id, projectTitle })
}

/** 11. 禁用已公开项目（下架） */
export function disableProject(id: string) {
  return service.post<never, void>('/api/projectResource/disable', { id })
}

/** 12. 恢复启用已禁用项目 */
export function enableProject(id: string) {
  return service.post<never, void>('/api/projectResource/enable', { id })
}

/** 涉及课程下拉选项（后端 /api/courseInfo/list） */
export interface CourseOption {
  id: string
  courseCode?: string
  courseName?: string
}

/** 10. 涉及课程下拉（条件查询，前端本地过滤） */
export function getCourseList() {
  return service.get<never, CourseOption[]>('/api/courseInfo/list')
}

// 类型重导出，方便页面统一从 @/api/project 引入
export type {
  ProjectResource,
  ProjectPageQuery,
  AuditLogItem,
  AuditSubmitReq,
  CourseRef,
  PhaseTask,
  PhaseTaskStatus,
  ProjectFile,
}
