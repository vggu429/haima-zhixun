// 项目资源 / 审核记录的类型定义，字段与后端 DTO 对齐

/** 涉及课程（详情回显） */
export interface CourseRef {
  id: string
  courseCode?: string
  courseName?: string
}

/** 项目资源 DTO（个人项目 / 项目广场 / 待审核共用） */
export interface ProjectResource {
  id: string
  /** 项目名称 */
  projectTitle: string
  /** 应用领域 */
  fieldCategory?: string
  /** 实训方式：PERSONAL 个人 / TEAM 团队 */
  practiceMode?: string
  /** 实训时长（学时） */
  practiceHours?: number
  /** 涉及课程名称（逗号分隔，冗余） */
  courseSummary?: string
  /** 涉及课程 ID（逗号分隔） */
  courseSummaryIds?: string
  /** 应用技术 / 技能标签（逗号分隔） */
  techTags?: string
  /** 封面图片 URL */
  coverImage?: string
  /** 项目简介 */
  projectIntro?: string
  /** 说明视频 URL */
  introVideo?: string
  /** 教学团队 */
  teamName?: string
  /** 实训环境：NONE / CODE_EDITOR / DEVOPS */
  practiceEnv?: string
  /** 公开范围：ALL 全域公开 / SCHOOL 本校公开 */
  publicScope?: string
  /** 项目状态：DRAFT / REVIEW / REJECT / APPROVED */
  projectStatus?: string
  /** 提交审核次数 */
  submitTimes?: number
  /** 引用次数（广场卡片展示，后端未下发时按 0 兜底） */
  citeCount?: number
  auditUserId?: string
  auditUserName?: string
  auditTime?: string
  /** 审核意见 / 不通过原因 */
  auditRemark?: string
  orgName?: string
  orgCode?: string
  saasId?: number
  platformCode?: string
  creatorId?: number
  creatorName?: string
  status?: string
  delFlag?: string
  createdBy?: string
  createdDate?: string
  lastModifiedBy?: string
  lastModifiedDate?: string
  /** 涉及课程列表（详情回显） */
  courses?: CourseRef[]
  /** 阶段任务树（阶段 → 子任务，本期按项目状态派生演示结构） */
  phases?: PhaseTask[]
  /** 项目附件（资料文件） */
  files?: ProjectFile[]
}

/** 阶段任务完成状态：DONE 已完成 / DOING 进行中 / TODO 待开始 / REJECT 已驳回 */
export type PhaseTaskStatus = 'DONE' | 'DOING' | 'TODO' | 'REJECT'

/** 阶段任务树节点（两层：阶段 → 子任务） */
export interface PhaseTask {
  id: string
  parentId?: string
  /** 层级：1 阶段 / 2 任务 */
  level?: number
  sortOrder?: number
  name: string
  status: PhaseTaskStatus
  // ===== 阶段字段 =====
  /** 建议学时（阶段） */
  studyHours?: number
  /** 阶段讲解（阶段） */
  deliverable?: string
  /** 阶段描述（阶段） */
  phaseDescription?: string
  // ===== 任务字段 =====
  /** 任务描述（任务） */
  taskDescription?: string
  /** 任务类型（任务） */
  taskType?: string
  /** 角色（任务） */
  role?: string
  /** 能力技能点（任务） */
  skillPoints?: string
  /** 成果物模板地址（任务） */
  resultTemplateUrl?: string
  children?: PhaseTask[]
}

/** 项目附件（资料文件） */
export interface ProjectFile {
  id: string
  fileName: string
  fileDescription?: string
  fileUrl?: string
  fileSize?: number
  fileType?: string
  /** 文件后缀（不含点号） */
  fileExtension?: string
  sortOrder?: number
}

/** 项目分页查询入参 */
export interface ProjectPageQuery {
  page: number
  pageSize: number
  /** 项目名称（模糊） */
  projectTitle?: string
  /** 应用领域（等值） */
  fieldCategory?: string
  /** 实训方式 */
  practiceMode?: string
  /** 实训环境 */
  practiceEnv?: string
  /** 项目状态 */
  projectStatus?: string
  /** 创建人 ID（精确） */
  creatorId?: number
  /** 创建人姓名（模糊） */
  creatorName?: string
  /** 学时下限（含） */
  hoursMin?: number
  /** 学时上限（含） */
  hoursMax?: number
  /** 公开范围：self 本校 / global 全域 */
  scope?: 'self' | 'global'
  /** 应用领域多选 */
  fieldCategoryList?: string[]
  /** 实训方式多选 */
  practiceModeList?: string[]
  /** 实训环境多选 */
  practiceEnvList?: string[]
  /** 排序方式：latest 最新发布（默认）/ cite 引用最多 */
  sortBy?: 'latest' | 'cite'
}

/** 审核记录 DTO */
export interface AuditLogItem {
  id: string
  projectId: string
  /** 操作标识：SUBMIT / APPROVE / REJECT */
  auditAction?: string
  /** 审核结果：APPROVED / REJECTED（提交时为空） */
  auditResult?: string
  /** 审核意见 / 驳回原因 */
  auditComment?: string
  operatorId?: string
  operatorName?: string
  operatorOrgCode?: string
  orgCode?: string
  saasId?: number
  platformCode?: string
  createdBy?: string
  createdDate?: string
  lastModifiedBy?: string
  lastModifiedDate?: string
}

/** 审核 / 提交审核入参 */
export interface AuditSubmitReq {
  id: string
  /** 审核结果：APPROVE 通过 / REJECT 不通过（提交审核可不传） */
  auditResult?: 'APPROVE' | 'REJECT'
  /** 审核意见 / 不通过原因，最长 500 字 */
  auditComment?: string
}
