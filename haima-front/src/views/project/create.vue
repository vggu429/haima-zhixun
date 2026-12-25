<!-- 新增项目资源：三步表单（项目基础信息 → 上传项目资料 → 新增阶段以及任务） -->
<script setup lang="ts">
import { computed, onMounted, reactive, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import {
  NButton,
  NInput,
  NSelect,
  NInputNumber,
  NRadioGroup,
  NRadio,
  NGrid,
  NGi,
  NEmpty,
  NAlert,
  NImage,
  useMessage,
} from 'naive-ui'
import {
  getCourseList,
  getProjectById,
  saveProject,
  type CourseOption,
  type ProjectFile,
  type PhaseTask,
} from '@/api/project'
import { uploadFile } from '@/api/file'
import type { AssistantFill } from '@/api/assistant'
import { getPhaseTemplates, type PhaseTemplate } from '@/api/scoring'
import {
  COVER_PRESETS,
  DEFAULT_COVER,
  isUploadedCover,
  resolveCoverBackground,
  FIELD_CATEGORY_OPTIONS,
} from '@/constants/project'
import AssistantPanel from '@/components/project/AssistantPanel.vue'

const route = useRoute()
const router = useRouter()
const message = useMessage()

// AI 助手面板：默认展开，可通过把手折叠，收起后表单铺满整页
const assistantOpen = ref(true)

// 助手场景随步骤切换：步骤①基础信息 / 步骤②资料说明 / 步骤③阶段任务
const assistantScene = computed(() => (step.value === 1 ? 'FILE' : step.value === 2 ? 'PHASE' : 'BASIC'))

// ===== 步骤 =====
const steps = [
  { key: 'info', label: '新增项目基础信息', icon: '✎' },
  { key: 'material', label: '上传项目资料', icon: '↥' },
  { key: 'phase', label: '新增阶段以及任务', icon: '≡' },
]
const step = ref(0)

// ===== 表单模型 =====
const form = reactive({
  projectTitle: '',
  fieldCategory: '',
  practiceMode: 'PERSONAL',
  practiceHours: null as number | null,
  courseIds: [] as string[],
  techTags: [] as string[],
  coverImage: DEFAULT_COVER as string,
  projectIntro: '',
  introVideo: '',
  teamNames: [] as string[],
  practiceEnv: 'NONE',
  // 公开范围默认本校公开，与后端新增兜底一致；审核通过后按所选范围分发
  publicScope: 'SCHOOL',
})

// 应用领域选项（后端等值字典，value 与 label 同源）
const fieldOptions = FIELD_CATEGORY_OPTIONS.map((v) => ({ label: v, value: v }))

// 应用技术演示选项（后续可改为字典下发）
const TECH_OPTIONS = [
  'Java',
  'Spring Boot',
  'Vue 3',
  'TypeScript',
  'JavaScript',
  'MySQL',
  'Redis',
  'Docker',
  'DevOps',
  '数据建模',
  'UI 设计',
  '算法建模',
  '微服务',
  'Web 前端',
  '数据库',
  'Python',
  '微信小程序',
  'AI 智能体',
  'LangChain/Dify',
  'ECharts',
  'Node.js',
].map((v) => ({ label: v, value: v }))

// AI 输出的同义词 / 别名归一到选项 value，避免近义词被回填过滤
const TECH_TAG_ALIASES: Array<{ value: string; aliases: string[] }> = [
  { value: 'Spring Boot', aliases: ['springboot'] },
  { value: 'Vue 3', aliases: ['vue3', 'vue'] },
  { value: 'Web 前端', aliases: ['web前端', 'web 前端', '前端开发', '前端'] },
  { value: 'MySQL', aliases: ['mysql'] },
  { value: '数据库', aliases: ['数据库', 'db'] },
  { value: 'AI 智能体', aliases: ['ai智能体', '人工智能', '大模型', 'ai'] },
  { value: 'LangChain/Dify', aliases: ['langchain', 'dify', 'langchain/dify'] },
  { value: '微信小程序', aliases: ['小程序'] },
  { value: 'ECharts', aliases: ['echarts', '图表'] },
]

/** 把 AI 给的单个技术词归一到下拉选项；命不中返回 null */
function normalizeTechTag(tag: string): string | null {
  const t = tag.toLowerCase().trim()
  const tagValues = TECH_OPTIONS.map((o) => o.value)
  const alias = TECH_TAG_ALIASES.find((a) => a.aliases.some((x) => t.includes(x) || x.includes(t)))
  if (alias) return alias.value
  return tagValues.find((v) => v.toLowerCase() === t || v.toLowerCase().includes(t) || t.includes(v.toLowerCase())) ?? null
}

// 教学团队演示选项（后续接组织 / 用户接口）
const TEAM_OPTIONS = [
  '资源建设者8',
  '资源建设者1',
  '资源建设者2',
  '指导教师A',
  '指导教师B',
].map((v) => ({ label: v, value: v }))

// 实训环境卡片：与后端枚举 NONE / CODE_EDITOR / DEVOPS 对齐
const ENV_CARDS = [
  { value: 'NONE', title: '无环境', desc: '适用于线下类型实践' },
  { value: 'CODE_EDITOR', title: '代码编辑器', desc: '在线代码编辑与调试' },
  { value: 'DEVOPS', title: 'Devops全流程', desc: '研发、构建、部署全流程实践' },
]

// 涉及课程下拉
const courseOptions = ref<CourseOption[]>([])
/** 课程列表加载失败标记：数据库 / 网络不通时提示，避免被误认为没有可选课程 */
const courseLoadError = ref(false)

// ===== 步骤②：项目资料附件 =====
const files = ref<ProjectFile[]>([])
const fileInput = ref<HTMLInputElement | null>(null)
const uploading = ref(false)
/** 标记正在替换的资料 id；为空表示新增一条资料 */
const replaceId = ref<string | null>(null)

function pickFile(id?: string) {
  replaceId.value = id ?? null
  fileInput.value?.click()
}

async function onFileChange(e: Event) {
  const input = e.target as HTMLInputElement
  const picked = input.files?.[0]
  input.value = ''
  if (!picked) return
  uploading.value = true
  try {
    const res = await uploadFile(picked)
    const payload = {
      id: res.id || `file_${Date.now()}`,
      fileName: res.fileName || picked.name,
      fileUrl: res.fileUrl,
      fileSize: res.fileSize ?? picked.size,
      fileType: res.fileType || 'FILE',
      fileExtension: res.fileExtension,
      sortOrder: files.value.length,
    }
    if (replaceId.value) {
      // 重新上传：替换原资料，保留原说明
      files.value = files.value.map((f) =>
        f.id === replaceId.value ? { ...f, ...payload, fileDescription: f.fileDescription } : f,
      )
      message.success('资料已重新上传')
    } else {
      files.value.push(payload)
      message.success('资料已上传')
    }
  } catch (err) {
    message.error((err as Error)?.message || '资料上传失败')
  } finally {
    uploading.value = false
    replaceId.value = null
  }
}

function removeFile(id: string) {
  files.value = files.value.filter((f) => f.id !== id)
}

function openFile(url?: string) {
  if (url) window.open(url, '_blank')
}

function formatSize(size?: number) {
  if (!size && size !== 0) return '—'
  if (size < 1024) return `${size} B`
  if (size < 1024 * 1024) return `${(size / 1024).toFixed(1)} KB`
  return `${(size / 1024 / 1024).toFixed(1)} MB`
}

// ===== 步骤①：封面图 / 说明视频真实上传 =====
const coverInput = ref<HTMLInputElement | null>(null)
const videoInput = ref<HTMLInputElement | null>(null)
const coverUploading = ref(false)
const videoUploading = ref(false)

function pickCover() {
  coverInput.value?.click()
}

function pickVideo() {
  videoInput.value?.click()
}

async function onCoverChange(e: Event) {
  const input = e.target as HTMLInputElement
  const picked = input.files?.[0]
  input.value = ''
  if (!picked) return
  coverUploading.value = true
  try {
    const res = await uploadFile(picked, 'IMAGE')
    form.coverImage = res.fileUrl
    message.success('封面已上传')
  } catch (err) {
    message.error((err as Error)?.message || '封面上传失败')
  } finally {
    coverUploading.value = false
  }
}

async function onVideoChange(e: Event) {
  const input = e.target as HTMLInputElement
  const picked = input.files?.[0]
  input.value = ''
  if (!picked) return
  videoUploading.value = true
  try {
    const res = await uploadFile(picked, 'VIDEO')
    form.introVideo = res.fileUrl
    message.success('说明视频已上传')
  } catch (err) {
    message.error((err as Error)?.message || '视频上传失败')
  } finally {
    videoUploading.value = false
  }
}

/** 资料类型判断：图片 / 视频 / 普通附件 */
function fileKind(file: ProjectFile): 'IMAGE' | 'VIDEO' | 'FILE' {
  if (file.fileType === 'IMAGE' || file.fileType === 'VIDEO') return file.fileType
  const ext = (file.fileExtension || '').toLowerCase()
  if (['png', 'jpg', 'jpeg', 'gif', 'webp'].includes(ext)) return 'IMAGE'
  if (['mp4', 'mov', 'avi', 'webm'].includes(ext)) return 'VIDEO'
  return 'FILE'
}

// ===== 步骤③：阶段任务树 =====
const TASK_TYPE_OPTIONS = ['需求', '设计', '开发', '测试', '文档', '答辩'].map((v) => ({ label: v, value: v }))
/** 任务类型 → 候选角色（角色下拉随任务类型联动） */
const TYPE_ROLE_MAP: Record<string, string[]> = {
  需求: ['产品经理'],
  设计: ['架构师', 'UI设计师'],
  开发: ['开发工程师'],
  测试: ['测试工程师'],
  文档: ['文档工程师'],
  答辩: ['汇报人'],
}
/** 当前任务类型对应的候选角色选项 */
function roleOptionsFor(taskType?: string) {
  const roles = (taskType && TYPE_ROLE_MAP[taskType]) || []
  return roles.map((v) => ({ label: v, value: v }))
}
/** 切换任务类型：原角色不属于新类型候选时清空，避免留下无效角色 */
function onTaskTypeChange(taskType: string) {
  if (!selectedNode.value) return
  const node = selectedNode.value.node
  const candidates = TYPE_ROLE_MAP[taskType] || []
  if (node.role && !candidates.includes(node.role)) node.role = ''
}

/** 任务类型近义词 → 标准类型（兜底 AI 回填 / 历史数据口径） */
const TASK_TYPE_ALIASES: Record<string, string> = {
  调研: '需求', 需求分析: '需求', 选题: '需求',
  架构: '设计', UI: '设计',
  编码: '开发', 实现: '开发', 实操: '开发',
  验收: '测试', 说明书: '文档', 汇报: '答辩',
}
const STANDARD_TYPES = TASK_TYPE_OPTIONS.map((o) => o.value)
/** 归一任务类型：命中标准口径保留，近义词映射，否则原样返回 */
function normalizeTaskType(v?: string): string {
  const key = (v || '').trim()
  if (!key) return ''
  if (STANDARD_TYPES.includes(key)) return key
  return TASK_TYPE_ALIASES[key] || key
}

/** 角色近义词 → 标准角色（兜底 AI 回填 / 历史数据口径） */
const ROLE_ALIASES: Record<string, string[]> = {
  产品经理: ['产品', '需求'],
  开发工程师: ['开发', '程序员'],
  测试工程师: ['测试'],
  文档工程师: ['文档'],
  汇报人: ['答辩人'],
}
function normalizeRole(v?: string): string {
  const key = (v || '').trim()
  if (!key) return ''
  for (const [std, aliases] of Object.entries(ROLE_ALIASES)) {
    if (std === key || aliases.includes(key)) return std
  }
  return key
}
const SKILL_POINT_OPTIONS = [
  '需求分析',
  '系统设计',
  '编码实现',
  '测试验收',
  '文档撰写',
  '团队协作',
  '问题排查',
  '方案答辩',
].map((v) => ({ label: v, value: v }))
const phases = ref<PhaseTask[]>([])
const selectedId = ref('')
/** 评分指标配置下发的默认阶段模板（接口为空时回退本地兜底三段式） */
const templatePhases = ref<PhaseTemplate[]>([])

/** 技能点逗号串 → 标签数组 */
function skillPointTags(node: PhaseTask): string[] {
  return (node.skillPoints || '').split(',').map((s) => s.trim()).filter(Boolean)
}

/** 标签数组 → 逗号串回写节点 */
function setSkillPoints(node: PhaseTask, arr: string[]) {
  node.skillPoints = (arr || []).join(',')
}

/** NSelect 标签变更回调：判空后回写当前选中任务 */
function onSkillPointsChange(arr: string[]) {
  if (!selectedNode.value) return
  setSkillPoints(selectedNode.value.node, arr)
}

function genId(prefix: string) {
  return `${prefix}_${Date.now()}_${Math.random().toString(36).slice(2, 7)}`
}

function addPhase() {
  const node: PhaseTask = {
    id: genId('phase'),
    level: 1,
    name: '新阶段',
    status: 'TODO',
    studyHours: undefined,
    phaseDescription: '',
    children: [],
  }
  phases.value.push(node)
  selectedId.value = node.id
}

function addTask(phase: PhaseTask) {
  const task: PhaseTask = {
    id: genId('task'),
    parentId: phase.id,
    level: 2,
    name: '新任务',
    status: 'TODO',
    taskDescription: '',
    taskType: '',
    role: '',
    skillPoints: '',
  }
  phase.children = phase.children ?? []
  phase.children.push(task)
  selectedId.value = task.id
}

function removePhase(id: string) {
  phases.value = phases.value.filter((p) => p.id !== id)
  if (selectedId.value === id) selectedId.value = ''
}

function removeTask(phase: PhaseTask, taskId: string) {
  phase.children = (phase.children ?? []).filter((t) => t.id !== taskId)
  if (selectedId.value === taskId) selectedId.value = ''
}

/** 阶段模板条目：阶段名 / 学时 / 讲解 / 任务（本地兜底结构） */
interface FallbackTemplate {
  name: string
  hours: number
  description: string
  task: { name: string; taskType: string; role: string; skillPoints: string; description: string }
}

/**
 * 默认阶段任务模板（兜底）。
 * 手册默认阶段应来源于「配置管理-评分指标」按学院团队/个人配置；指标接口未接入前，
 * 按实训方式（个人 / 团队）给出标准三段式模板，可在步骤③继续增删改。
 */
function buildDefaultPhases(mode: string): PhaseTask[] {
  const personal: FallbackTemplate[] = [
    {
      name: '选题与需求分析',
      hours: 2,
      description: '确定项目选题，调研背景与目标，梳理需求要点。',
      task: { name: '完成选题与需求调研', taskType: '需求', role: '产品经理', skillPoints: '需求分析,文档撰写', description: '提交选题说明与需求清单。' },
    },
    {
      name: '设计与实现',
      hours: 6,
      description: '完成方案设计并落地编码实现。',
      task: { name: '完成方案设计与编码实现', taskType: '开发', role: '开发工程师', skillPoints: '系统设计,编码实现', description: '按设计方案完成核心功能开发。' },
    },
    {
      name: '测试与验收',
      hours: 3,
      description: '验证功能可用性，整理成果与文档。',
      task: { name: '完成测试验证与成果整理', taskType: '测试', role: '测试工程师', skillPoints: '测试验收,文档撰写', description: '提交测试结果与项目成果材料。' },
    },
  ]
  const team: FallbackTemplate[] = [
    {
      name: '需求与任务分工',
      hours: 2,
      description: '拆解项目需求，明确成员角色与分工。',
      task: { name: '拆解需求并明确成员分工', taskType: '需求', role: '产品经理', skillPoints: '需求分析,团队协作', description: '输出任务分工表与角色职责。' },
    },
    {
      name: '设计与协作开发',
      hours: 6,
      description: '按分工完成方案设计与协作开发。',
      task: { name: '按分工完成设计与开发', taskType: '开发', role: '开发工程师', skillPoints: '系统设计,编码实现', description: '协同完成模块设计与功能实现。' },
    },
    {
      name: '测试与项目交付',
      hours: 3,
      description: '联调测试，汇总成果并完成交付。',
      task: { name: '联调测试并整理交付成果', taskType: '测试', role: '测试工程师', skillPoints: '测试验收,文档撰写', description: '提交测试报告与交付成果包。' },
    },
  ]
  const source = mode === 'TEAM' ? team : personal
  return source.map((tpl) => {
    const phaseId = genId('phase')
    const task: PhaseTask = {
      id: genId('task'),
      parentId: phaseId,
      level: 2,
      name: tpl.task.name,
      status: 'TODO',
      taskDescription: tpl.task.description,
      taskType: tpl.task.taskType,
      role: tpl.task.role,
      skillPoints: tpl.task.skillPoints,
    }
    return {
      id: phaseId,
      level: 1,
      name: tpl.name,
      status: 'TODO',
      studyHours: tpl.hours,
      phaseDescription: tpl.description,
      children: [task],
    }
  })
}

/** 评分指标模板 → 阶段任务树 */
function phasesFromTemplates(templates: PhaseTemplate[]): PhaseTask[] {
  return templates.map((tpl) => {
    const phaseId = genId('phase')
    const task = tpl.task
    const taskNode: PhaseTask | undefined = task
      ? {
          id: genId('task'),
          parentId: phaseId,
          level: 2,
          name: task.name,
          status: 'TODO',
          taskDescription: task.taskDescription,
          taskType: normalizeTaskType(task.taskType),
          role: normalizeRole(task.role),
          skillPoints: task.skillPoints,
        }
      : undefined
    return {
      id: phaseId,
      level: 1,
      name: tpl.name,
      status: 'TODO',
      studyHours: tpl.studyHours,
      phaseDescription: tpl.phaseDescription,
      children: taskNode ? [taskNode] : [],
    }
  })
}

/** 拉取评分指标默认阶段模板；接口不可用时置空，由本地兜底模板接管 */
async function loadTemplates(mode: string) {
  try {
    templatePhases.value = await getPhaseTemplates(mode)
  } catch (e) {
    templatePhases.value = []
    console.error('[getPhaseTemplates]', e)
  }
}

/** 新建项目且阶段为空时，按所选实训方式预置默认模板；编辑回显已有数据不覆盖 */
function ensureDefaultPhases() {
  if (editId.value || phases.value.length) return
  const fromApi = templatePhases.value.length ? phasesFromTemplates(templatePhases.value) : []
  phases.value = fromApi.length ? fromApi : buildDefaultPhases(form.practiceMode || 'PERSONAL')
}

/** AI 助手回填基础信息建议：仅补全空字段，不覆盖用户已填内容；下拉类字段需匹配现有选项 */
function onAssistantFill(fill: AssistantFill) {
  if (fill.projectTitle && !form.projectTitle.trim()) {
    form.projectTitle = fill.projectTitle
  }
  if (fill.projectIntro && !form.projectIntro.trim()) {
    form.projectIntro = fill.projectIntro
  }
  // 应用领域：匹配现有字典选项后回填
  if (fill.fieldCategory && !form.fieldCategory) {
    const raw = fill.fieldCategory
    const opt = fieldOptions.find(o => o.value === raw || o.label === raw
      || o.label.includes(raw) || raw.includes(o.label))
    if (opt) form.fieldCategory = opt.value
  }
  // 实训方式：后端已归一 PERSONAL / TEAM；仅在智能体判定为团队时覆盖默认的个人
  if (fill.practiceMode === 'TEAM') {
    form.practiceMode = 'TEAM'
  } else if (fill.practiceMode === 'PERSONAL' && form.practiceMode !== 'TEAM') {
    form.practiceMode = 'PERSONAL'
  }
  // 实训时长（学时）
  if (fill.practiceHours && !form.practiceHours) {
    form.practiceHours = Number(fill.practiceHours) || null
  }
  // 应用技术标签：拆分后经别名归一，仅保留选项内已有标签
  if (fill.techTags && !form.techTags.length) {
    const tags = fill.techTags.split(/[,，、]/).map(t => t.trim()).filter(Boolean)
    const matched = [...new Set(tags.map(normalizeTechTag).filter((v): v is string => !!v))]
    if (matched.length) form.techTags = matched
  }
  // 涉及课程：按课程名匹配下拉 ID
  if (fill.courseSummary && !form.courseIds.length) {
    const names = fill.courseSummary.split(/[,，、]/).map(t => t.trim()).filter(Boolean)
    const ids = courseOptions.value
      .filter(c => names.some(n => c.courseName && (c.courseName.includes(n) || n.includes(c.courseName))))
      .map(c => c.id)
    if (ids.length) form.courseIds = ids
  }
  // 实训环境：匹配环境卡片枚举
  if (fill.practiceEnv) {
    const env = ENV_CARDS.find(e => e.value === fill.practiceEnv)
    if (env && form.practiceEnv === 'NONE') form.practiceEnv = env.value
  }
  // 教学团队：拆分后匹配演示选项
  if (fill.teamName && !form.teamNames.length) {
    const names = fill.teamName.split(/[,，、]/).map(t => t.trim()).filter(Boolean)
    const matched = TEAM_OPTIONS.map(o => o.value).filter(v => names.some(n => n === v || n.includes(v)))
    if (matched.length) form.teamNames = matched
  }
  // 资料说明：回填到最新一条资料；尚无资料时提示先上传
  if (fill.fileDescription) {
    const target = files.value[files.value.length - 1]
    if (target) {
      target.fileDescription = fill.fileDescription
    } else {
      message.info('请先在步骤②上传项目资料，助手再生成文件说明')
    }
  }
  // 阶段任务建议：仅新建且阶段为空时回填，避免覆盖已编排内容
  if (fill.phases?.length && !editId.value && !phases.value.length) {
    phases.value = phasesFromFills(fill.phases)
  }
}

/** 助手阶段建议 → 阶段任务树 */
function phasesFromFills(phases: NonNullable<AssistantFill['phases']>): PhaseTask[] {
  return phases.map((tpl) => {
    const phaseId = genId('phase')
    const task = tpl.task
    const taskNode: PhaseTask | undefined = task
      ? {
          id: genId('task'),
          parentId: phaseId,
          level: 2,
          name: task.name,
          status: 'TODO',
          taskDescription: task.taskDescription,
          taskType: normalizeTaskType(task.taskType),
          role: normalizeRole(task.role),
          skillPoints: task.skillPoints,
        }
      : undefined
    return {
      id: phaseId,
      level: 1,
      name: tpl.name,
      status: 'TODO',
      studyHours: tpl.studyHours,
      phaseDescription: tpl.phaseDescription,
      children: taskNode ? [taskNode] : [],
    }
  })
}

/** 在树中查找选中节点（阶段或任务）及其父阶段 */
const selectedNode = computed<{ node: PhaseTask; parent?: PhaseTask } | null>(() => {
  if (!selectedId.value) return null
  for (const phase of phases.value) {
    if (phase.id === selectedId.value) return { node: phase }
    const task = (phase.children ?? []).find((t) => t.id === selectedId.value)
    if (task) return { node: task, parent: phase }
  }
  return null
})

const selectedIsPhase = computed(() => selectedNode.value?.node.level === 1)

// ===== 编辑回填（路由 ?id=） =====
const editId = computed(() => String(route.query.id ?? ''))
// 审核不通过理由：编辑页显著展示，修改后可再次提交
const rejectRemark = ref('')

async function bootstrap() {
  try {
    courseOptions.value = await getCourseList()
    courseLoadError.value = false
  } catch (e) {
    courseOptions.value = []
    courseLoadError.value = true
    console.error('[getCourseList]', e)
  }
  await loadTemplates(form.practiceMode)
  if (!editId.value) return
  try {
    const d = await getProjectById(editId.value)
    form.projectTitle = d.projectTitle ?? ''
    form.fieldCategory = d.fieldCategory ?? ''
    form.practiceMode = d.practiceMode ?? 'PERSONAL'
    form.practiceHours = d.practiceHours ?? null
    form.courseIds = d.courseSummaryIds ? d.courseSummaryIds.split(',').filter(Boolean) : []
    form.techTags = d.techTags ? d.techTags.split(',').filter(Boolean) : []
    form.coverImage = d.coverImage || DEFAULT_COVER
    form.projectIntro = d.projectIntro ?? ''
    form.introVideo = d.introVideo ?? ''
    form.teamNames = d.teamName ? d.teamName.split(',').filter(Boolean) : []
    form.practiceEnv = d.practiceEnv ?? 'NONE'
    form.publicScope = d.publicScope || 'SCHOOL'
    files.value = d.files ?? []
    phases.value = d.phases ?? []
    rejectRemark.value = d.projectStatus === 'REJECT' ? d.auditRemark ?? '' : ''
    if (phases.value.length) selectedId.value = phases.value[0].id
  } catch (e) {
    console.error('[getProjectById]', e)
  }
}

onMounted(bootstrap)

// 切换个人 / 团队且尚未手工编排阶段时，按新类型重新拉取默认模板
watch(() => form.practiceMode, async (mode) => {
  if (editId.value || phases.value.length) return
  await loadTemplates(mode)
  ensureDefaultPhases()
})

// ===== 校验与流转 =====
function validateStep1(): string {
  if (!form.projectTitle.trim()) return '请输入项目名称'
  if (!form.fieldCategory) return '请选择应用领域'
  if (!form.practiceMode) return '请选择实训方式'
  if (!form.practiceHours || form.practiceHours <= 0) return '请输入实训时长'
  if (!form.projectIntro.trim()) return '请输入项目简介'
  if (!form.teamNames.length) return '请选择教学团队'
  if (!form.practiceEnv) return '请选择实训环境'
  return ''
}

/** 步骤②：项目资料至少上传一份 */
function validateStep2(): string {
  if (!files.value.length) return '请至少上传一份项目资料后再进入下一步'
  return ''
}

function nextStep() {
  if (step.value === 0) {
    const err = validateStep1()
    if (err) {
      message.warning(err)
      return
    }
  } else if (step.value === 1) {
    const err = validateStep2()
    if (err) {
      message.warning(err)
      return
    }
  }
  if (step.value < steps.length - 1) {
    step.value++
    // 进入「任务阶段」步骤前，为新建项目预置默认阶段模板
    if (step.value === 2) ensureDefaultPhases()
  }
}

function goBack() {
  router.back()
}

// ===== 保存 =====
const saving = ref(false)

/** 提交前规整阶段任务树：去掉临时空名节点，补齐层级 */
function normalizePhases(): PhaseTask[] {
  return phases.value
    .filter((p) => p.name?.trim())
    .map((p) => ({
      ...p,
      level: 1,
      children: (p.children ?? [])
        .filter((t) => t.name?.trim())
        .map((t) => ({ ...t, level: 2, parentId: p.id })),
    }))
}

async function finish() {
  const err = validateStep1()
  if (err) {
    message.warning(err)
    return
  }
  const err2 = validateStep2()
  if (err2) {
    message.warning(err2)
    return
  }
  saving.value = true
  try {
    await saveProject({
      id: editId.value || undefined,
      projectTitle: form.projectTitle.trim(),
      fieldCategory: form.fieldCategory || undefined,
      practiceMode: form.practiceMode,
      practiceHours: form.practiceHours ?? undefined,
      courseIds: form.courseIds,
      techTags: form.techTags.join(','),
      coverImage: form.coverImage || DEFAULT_COVER,
      projectIntro: form.projectIntro.trim(),
      introVideo: form.introVideo || undefined,
      teamName: form.teamNames.join(','),
      practiceEnv: form.practiceEnv,
      // 规范化为后端约定枚举，避免回显到历史脏值时直接提交
      publicScope: form.publicScope === 'ALL' ? 'ALL' : 'SCHOOL',
      files: files.value,
      phases: normalizePhases(),
    })
    message.success(editId.value ? '项目已更新' : '项目创建成功')
    router.push('/project/mine')
  } catch (e) {
    message.error((e as Error)?.message || '保存失败')
  } finally {
    saving.value = false
  }
}
</script>

<template>
  <div class="create-layout">
    <div class="create-page main-col">
    <!-- 顶部返回 + 标题 -->
    <div class="page-head">
      <span class="back" @click="goBack">← 返回</span>
      <span class="head-divider">|</span>
      <span class="page-title">新增项目资源</span>
    </div>

    <NAlert v-if="rejectRemark" type="error" title="审核不通过理由" class="reject-alert">
      {{ rejectRemark }}。请根据上述意见修改项目信息，完成后可再次提交审核。
    </NAlert>

    <!-- 步骤条 -->
    <div class="steps">
      <template v-for="(s, i) in steps" :key="s.key">
        <div class="step" :class="{ active: step === i, done: step > i }">
          <span class="step-icon">{{ s.icon }}</span>
          <span class="step-label">{{ s.label }}</span>
        </div>
        <span v-if="i < steps.length - 1" class="step-arrow">›</span>
      </template>
    </div>

    <!-- 步骤①：项目信息 -->
    <section v-show="step === 0" class="form-card">
      <NGrid :cols="2" :x-gap="36" :y-gap="22">
        <NGi>
          <div class="field">
            <label class="field-label">项目名称 <em class="req">*</em></label>
            <NInput
              v-model:value="form.projectTitle"
              maxlength="64"
              show-count
              placeholder="请输入"
            />
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">应用领域 <em class="req">*</em></label>
            <NSelect
              v-model:value="form.fieldCategory"
              filterable
              :options="fieldOptions"
              placeholder="请选择"
            />
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">实训方式 <em class="req">*</em></label>
            <NRadioGroup v-model:value="form.practiceMode" class="mode-group">
              <NRadio value="PERSONAL">个人</NRadio>
              <NRadio value="TEAM">团队</NRadio>
            </NRadioGroup>
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">实训时长 <em class="req">*</em></label>
            <div class="hours-row">
              <NInputNumber v-model:value="form.practiceHours" :min="0" placeholder="请输入" />
              <span class="hours-unit">学时</span>
            </div>
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">涉及课程</label>
            <NSelect
              v-model:value="form.courseIds"
              multiple
              filterable
              :options="courseOptions"
              label-field="courseName"
              value-field="id"
              placeholder="请输入课程名称检索"
            />
            <p v-if="courseLoadError" class="field-error">课程列表加载失败，请检查网络 / 数据库连接后刷新页面重试</p>
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">应用技术</label>
            <NSelect
              v-model:value="form.techTags"
              multiple
              :options="TECH_OPTIONS"
              placeholder="请选择"
            />
          </div>
        </NGi>

        <NGi :span="2">
          <div class="field">
            <label class="field-label">项目封面</label>
            <div class="cover-row">
              <div class="upload-box cover-upload" @click="pickCover">
                <NImage v-if="isUploadedCover(form.coverImage)" :src="form.coverImage" class="cover-preview" object-fit="cover" />
                <div
                  v-else
                  class="cover-preset-preview"
                  :style="{ background: resolveCoverBackground(form.coverImage) }"
                >
                  <span class="upload-icon">⬆</span>
                  <span class="upload-text">{{ coverUploading ? '上传中…' : '点击上传封面图片' }}</span>
                </div>
                <input ref="coverInput" type="file" accept="image/*" hidden @change="onCoverChange" />
              </div>
              <div class="cover-side">
                <p class="cover-tip">
                  作为封面图片，支持 jpg、jpeg、png、gif 图片格式，像素大小建议 640*360，
                  可以在以下图片中选择，也可以自行上传。如不上传，默认使用系统图片。
                </p>
                <div class="cover-presets">
                  <div
                    v-for="cover in COVER_PRESETS"
                    :key="cover.id"
                    class="preset"
                    :class="{ active: form.coverImage === cover.css }"
                    :style="{ background: cover.css }"
                    @click="form.coverImage = cover.css"
                  />
                </div>
              </div>
            </div>
          </div>
        </NGi>

        <NGi :span="2">
          <div class="field">
            <label class="field-label">项目简介 <em class="req">*</em></label>
            <div class="intro-row">
              <div class="upload-box video-box" @click="pickVideo">
                <video v-if="isUploadedCover(form.introVideo)" :src="form.introVideo" class="video-preview" controls />
                <template v-else>
                  <span class="upload-icon">🎬</span>
                  <span class="upload-text">{{ videoUploading ? '上传中…' : '点击上传说明视频' }}</span>
                  <span class="upload-text">视频说明项目的实训方式和内容</span>
                </template>
                <input ref="videoInput" type="file" accept="video/*" hidden @change="onVideoChange" />
              </div>
              <NInput
                v-model:value="form.projectIntro"
                type="textarea"
                :rows="6"
                :maxlength="500"
                show-count
                placeholder="请输入"
              />
            </div>
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">教学团队 <em class="req">*</em></label>
            <NSelect
              v-model:value="form.teamNames"
              multiple
              tag
              :options="TEAM_OPTIONS"
              placeholder="请选择"
            />
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">实训环境 <em class="req">*</em></label>
            <div class="env-list">
              <div
                v-for="env in ENV_CARDS"
                :key="env.value"
                class="env-card"
                :class="{ active: form.practiceEnv === env.value }"
                @click="form.practiceEnv = env.value"
              >
                <div v-if="form.practiceEnv === env.value" class="env-check">✓ 已选择</div>
                <div class="env-title">{{ env.title }}</div>
                <div class="env-desc">{{ env.desc }}</div>
              </div>
            </div>
          </div>
        </NGi>

        <NGi>
          <div class="field">
            <label class="field-label">公开范围 <em class="req">*</em></label>
            <div class="env-list">
              <div
                class="env-card"
                :class="{ active: form.publicScope === 'SCHOOL' }"
                @click="form.publicScope = 'SCHOOL'"
              >
                <div v-if="form.publicScope === 'SCHOOL'" class="env-check">✓ 已选择</div>
                <div class="env-title">本校公开</div>
                <div class="env-desc">审核通过后仅在本校项目广场展示</div>
              </div>
              <div
                class="env-card"
                :class="{ active: form.publicScope === 'ALL' }"
                @click="form.publicScope = 'ALL'"
              >
                <div v-if="form.publicScope === 'ALL'" class="env-check">✓ 已选择</div>
                <div class="env-title">全域公开</div>
                <div class="env-desc">审核通过后可在全域项目广场跨校展示</div>
              </div>
            </div>
            <span class="material-tip">提交审核前可修改；审核通过后将按所选范围在对应广场分发。</span>
          </div>
        </NGi>
      </NGrid>
    </section>

    <!-- 步骤②：上传项目资料 -->
    <section v-show="step === 1" class="plain-card">
      <div class="material-toolbar">
        <NButton type="primary" :loading="uploading" @click="pickFile()">新增资料</NButton>
        <input ref="fileInput" type="file" hidden @change="onFileChange" />
        <span class="material-tip">支持 .pdf / .docx / .xlsx / .txt / 图片 / 视频等项目资料</span>
      </div>

      <div v-if="files.length" class="file-list">
        <div v-for="file in files" :key="file.id" class="file-card">
          <div class="file-meta">
            <NImage
              v-if="fileKind(file) === 'IMAGE'"
              :src="file.fileUrl"
              class="file-thumb"
              object-fit="cover"
            />
            <div v-else class="file-thumb file-thumb--icon">
              {{ fileKind(file) === 'VIDEO' ? '🎬' : '📄' }}
            </div>
            <div class="file-info">
              <span class="file-name">{{ file.fileName }}</span>
              <span v-if="file.fileDescription" class="file-desc">{{ file.fileDescription }}</span>
              <span class="file-size">{{ formatSize(file.fileSize) }}</span>
            </div>
          </div>
          <div class="file-actions">
            <NButton v-if="fileKind(file) === 'VIDEO'" size="small" text @click="openFile(file.fileUrl)">播放</NButton>
            <NButton size="small" text @click="openFile(file.fileUrl)">下载</NButton>
            <NButton size="small" text @click="pickFile(file.id)">重新上传</NButton>
            <NButton size="small" text type="error" @click="removeFile(file.id)">删除</NButton>
          </div>
        </div>
      </div>
      <div v-else class="empty-wrap">
        <NEmpty description="暂无项目资料，点击「新增资料」上传" />
      </div>
    </section>

    <!-- 步骤③：新增阶段以及任务 -->
    <section v-show="step === 2" class="plain-card">
      <div class="phase-panel">
        <div class="phase-side">
          <div class="phase-side-head">
            <span class="phase-panel-title">阶段 / 成果物</span>
            <NButton size="small" type="primary" @click="addPhase">新增阶段</NButton>
          </div>
          <div class="phase-tree">
            <div v-for="phase in phases" :key="phase.id" class="phase-node">
              <div
                class="phase-row"
                :class="{ active: selectedId === phase.id }"
                @click="selectedId = phase.id"
              >
                <span class="node-name">{{ phase.name }}</span>
                <span class="node-hours">{{ phase.studyHours ? phase.studyHours + ' 学时' : '' }}</span>
                <span class="node-op" @click.stop="addTask(phase)">+ 任务</span>
                <span class="node-op danger" @click.stop="removePhase(phase.id)">删除</span>
              </div>
              <div v-for="task in phase.children ?? []" :key="task.id" class="task-node">
                <div
                  class="task-row"
                  :class="{ active: selectedId === task.id }"
                  @click="selectedId = task.id"
                >
                  <span class="node-name">· {{ task.name }}</span>
                  <span class="node-op danger" @click.stop="removeTask(phase, task.id)">删除</span>
                </div>
              </div>
            </div>
            <NEmpty v-if="!phases.length" description="无数据，点击「新增阶段」" />
          </div>
        </div>

        <div class="phase-editor">
          <template v-if="selectedNode">
            <!-- 阶段信息 -->
            <template v-if="selectedIsPhase">
              <div class="field">
                <label class="field-label">阶段名称 <em class="req">*</em></label>
                <NInput v-model:value="selectedNode.node.name" placeholder="请输入阶段名称" />
              </div>
              <div class="field">
                <label class="field-label">建议时长 <em class="req">*</em></label>
                <div class="hours-row">
                  <NInputNumber v-model:value="selectedNode.node.studyHours" :min="0" placeholder="请输入" />
                  <span class="hours-unit">学时</span>
                </div>
              </div>
              <div class="field">
                <label class="field-label">阶段讲解 <em class="req">*</em></label>
                <NInput
                  v-model:value="selectedNode.node.deliverable"
                  type="textarea"
                  :rows="3"
                  placeholder="本阶段的讲解要点、引导思路与注意事项"
                />
              </div>
              <div class="field">
                <label class="field-label">阶段描述 <em class="req">*</em></label>
                <NInput
                  v-model:value="selectedNode.node.phaseDescription"
                  type="textarea"
                  :rows="4"
                  placeholder="介绍本阶段目标、任务安排与交付要求"
                />
              </div>
            </template>

            <!-- 任务信息 -->
            <template v-else>
              <div class="field">
                <label class="field-label">
                  任务名称 <em class="req">*</em>
                  <span class="field-count">{{ (selectedNode.node.name || '').length }}/16</span>
                </label>
                <NInput
                  v-model:value="selectedNode.node.name"
                  :maxlength="16"
                  show-count
                  placeholder="请输入任务名称"
                />
              </div>
              <div class="field">
                <label class="field-label">
                  任务描述 <em class="req">*</em>
                  <span class="field-count">{{ (selectedNode.node.taskDescription || '').length }}/200</span>
                </label>
                <NInput
                  v-model:value="selectedNode.node.taskDescription"
                  type="textarea"
                  :rows="3"
                  :maxlength="200"
                  show-count
                  placeholder="描述任务背景、步骤与验收标准"
                />
              </div>
              <NGrid :cols="2" :x-gap="20" :y-gap="16">
                <NGi>
                  <div class="field">
                    <label class="field-label">任务类型 <em class="req">*</em></label>
                    <NSelect
                      v-model:value="selectedNode.node.taskType"
                      :options="TASK_TYPE_OPTIONS"
                      placeholder="请选择"
                      @update:value="onTaskTypeChange"
                    />
                  </div>
                </NGi>
                <NGi>
                  <div class="field">
                    <label class="field-label">角色 <em class="req">*</em></label>
                    <NSelect
                      v-model:value="selectedNode.node.role"
                      :options="roleOptionsFor(selectedNode.node.taskType)"
                      placeholder="请选择角色"
                      clearable
                    />
                  </div>
                </NGi>
              </NGrid>
              <div class="field">
                <label class="field-label">能力技能点 <em class="req">*</em></label>
                <NSelect
                  :value="skillPointTags(selectedNode.node)"
                  multiple
                  tag
                  :options="SKILL_POINT_OPTIONS"
                  placeholder="输入技能点后回车添加"
                  @update:value="onSkillPointsChange"
                />
              </div>
              <div class="field">
                <label class="field-label">成果物模板地址</label>
                <NInput v-model:value="selectedNode.node.resultTemplateUrl" placeholder="模板文件 URL（选填）" />
              </div>
            </template>
          </template>
          <NEmpty v-else description="在左侧选择阶段或任务进行编辑" />
        </div>
      </div>
    </section>

    <!-- 底部操作 -->
    <div class="footer">
      <NButton @click="goBack">取消</NButton>
      <NButton v-if="step > 0" @click="step--">上一步</NButton>
      <NButton v-if="step < steps.length - 1" type="primary" @click="nextStep">下一步</NButton>
      <NButton v-if="step === steps.length - 1" type="primary" :loading="saving" @click="finish">
        完成
      </NButton>
    </div>
    </div>

    <!-- 折叠把手：展开时收起助手，收起时展开助手 -->
    <button
      class="collapse-tab"
      :class="{ open: assistantOpen }"
      @click="assistantOpen = !assistantOpen"
    >
      <span class="tab-arrow">{{ assistantOpen ? '‹' : '›' }}</span>
    </button>

    <!-- 右侧 AI 助手面板（折叠后不渲染，表单铺满） -->
    <AssistantPanel v-if="assistantOpen" :scene="assistantScene" @fill="onAssistantFill" />
  </div>
</template>

<style scoped>
.create-layout {
  display: flex;
  align-items: stretch;
  gap: 0;
}
.main-col {
  flex: 1;
  min-width: 0;
}

/* 折叠把手：悬浮在主区与助手面板之间的竖条 */
.collapse-tab {
  flex-shrink: 0;
  width: 18px;
  align-self: center;
  margin: 0 -2px;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  background: #fff;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.08);
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 14px 0;
  z-index: 10;
}
.tab-arrow {
  font-size: 13px;
  color: #6b7280;
  line-height: 1;
}
.collapse-tab:hover .tab-arrow {
  color: #2563eb;
}

.create-page {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.page-head {
  display: flex;
  align-items: center;
  gap: 12px;
}
.back {
  cursor: pointer;
  color: #374151;
  font-size: 14px;
}
.back:hover {
  color: #2563eb;
}
.head-divider {
  color: #d1d5db;
}
.page-title {
  font-size: 18px;
  font-weight: 600;
  color: #1f2937;
}

/* 步骤条 */
.steps {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
}
.step {
  display: flex;
  align-items: center;
  gap: 6px;
  color: #6b7280;
}
.step.active {
  color: #2563eb;
  font-weight: 600;
}
.step.done {
  color: #9ca3af;
}
.step-icon {
  font-size: 15px;
}
.step-label {
  font-size: 14px;
}
.step-arrow {
  color: #9ca3af;
  font-size: 18px;
  margin: 0 6px;
}

/* 表单卡片 */
.form-card,
.plain-card {
  background: #fff;
  border: 1px solid #eef2f7;
  border-radius: 12px;
  padding: 24px;
}
.field {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.field-label {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 14px;
  color: #374151;
}
.field-count {
  margin-left: auto;
  font-size: 12px;
  color: #94a3b8;
  font-weight: normal;
}
.req {
  color: #ef4444;
  font-style: normal;
}
.field-error {
  margin: 6px 0 0;
  font-size: 12px;
  color: #ef4444;
}

.mode-group {
  display: flex;
  gap: 24px;
}

.hours-row {
  display: flex;
  align-items: center;
  gap: 10px;
}
.hours-row :deep(.n-input-number) {
  width: 180px;
}
.hours-unit {
  font-size: 14px;
  color: #6b7280;
}

/* 封面 */
.cover-row,
.intro-row {
  display: flex;
  gap: 24px;
  align-items: flex-start;
}
.upload-box {
  width: 260px;
  min-height: 120px;
  border: 1px dashed #cbd5e1;
  border-radius: 10px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 10px;
  color: #64748b;
  padding: 16px;
  text-align: center;
}
.upload-icon {
  font-size: 22px;
}
.upload-text {
  font-size: 13px;
  line-height: 1.5;
}
.cover-side {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 14px;
}
.cover-tip {
  margin: 0;
  font-size: 13px;
  color: #6b7280;
  line-height: 1.6;
}
.cover-presets {
  display: flex;
  gap: 14px;
}
.preset {
  width: 120px;
  height: 76px;
  border-radius: 10px;
  cursor: pointer;
  border: 2px solid transparent;
  transition: border-color 0.2s;
}
.preset.active {
  border-color: #2563eb;
}
.cover-upload {
  cursor: pointer;
  overflow: hidden;
}
.cover-preview {
  width: 100%;
  height: 100%;
  border-radius: 8px;
}
.cover-preset-preview {
  width: 100%;
  height: 100%;
  min-height: 120px;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 10px;
  color: #fff;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.18);
}
.video-preview {
  width: 100%;
  max-height: 120px;
  border-radius: 8px;
}
.video-box {
  cursor: pointer;
}

.intro-row :deep(.n-textarea) {
  flex: 1;
}

/* 实训环境 */
.env-list {
  display: flex;
  gap: 14px;
}
.env-card {
  position: relative;
  flex: 1;
  min-height: 96px;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  padding: 16px;
  cursor: pointer;
  display: flex;
  flex-direction: column;
  gap: 6px;
  background: #f8fafc;
  transition: border-color 0.2s, background 0.2s;
}
.env-card.active {
  border-color: #2563eb;
  background: #eff6ff;
}
.env-check {
  position: absolute;
  top: 10px;
  right: 10px;
  font-size: 12px;
  color: #2563eb;
  font-weight: 600;
}
.env-title {
  font-size: 15px;
  font-weight: 600;
  color: #1f2937;
}
.env-desc {
  font-size: 12px;
  color: #6b7280;
}

/* 步骤②资料 */
.material-toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 16px;
}
.material-tip {
  font-size: 13px;
  color: #6b7280;
}
.file-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.file-card {
  display: flex;
  align-items: center;
  justify-content: space-between;
  border: 1px solid #eef2f7;
  border-radius: 10px;
  padding: 12px 16px;
}
.file-meta {
  display: flex;
  align-items: center;
  gap: 10px;
}
.file-thumb {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  flex-shrink: 0;
  background: #f1f5f9;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  overflow: hidden;
}
.file-info {
  display: flex;
  flex-direction: column;
  gap: 2px;
  min-width: 0;
}
.file-desc {
  font-size: 12px;
  color: #6b7280;
  line-height: 1.5;
}
.file-name {
  font-size: 14px;
  color: #1f2937;
}
.file-size {
  font-size: 12px;
  color: #9ca3af;
}
.file-actions {
  display: flex;
  gap: 6px;
}

/* 步骤③阶段 */
.phase-panel {
  display: flex;
  gap: 20px;
  min-height: 320px;
}
.phase-side {
  width: 300px;
  flex-shrink: 0;
  border-right: 1px solid #eef2f7;
  padding-right: 16px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}
.phase-side-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.phase-panel-title {
  font-size: 14px;
  font-weight: 600;
  color: #374151;
}
.phase-tree {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.phase-node,
.task-node {
  display: flex;
  flex-direction: column;
  gap: 4px;
}
.phase-row,
.task-row {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 10px;
  border-radius: 8px;
  cursor: pointer;
}
.phase-row.active,
.task-row.active {
  background: #eff6ff;
}
.node-name {
  flex: 1;
  font-size: 13px;
  color: #1f2937;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.node-hours {
  font-size: 12px;
  color: #9ca3af;
}
.node-op {
  font-size: 12px;
  color: #2563eb;
  cursor: pointer;
}
.node-op.danger {
  color: #ef4444;
}
.task-node {
  padding-left: 18px;
}
.phase-editor {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

/* 空状态 */
.empty-wrap {
  display: flex;
  justify-content: center;
  padding: 40px 0;
}

/* 底部操作 */
.footer {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 12px;
}
</style>
