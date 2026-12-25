<!-- 审核详情：项目信息 / 项目资料 / 任务阶段 三步页签；审核操作弹窗；审核历史弹窗 -->
<script setup lang="ts">
import { computed, h, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import {
  NButton,
  NTag,
  NSpin,
  NEmpty,
  NAlert,
  NRadioGroup,
  NRadio,
  NInput,
  NSpace,
  NImage,
  NModal,
  NDataTable,
  useMessage,
} from 'naive-ui'
import {
  getProjectById,
  getAuditLogPage,
  auditProject,
  type ProjectResource,
  type AuditLogItem,
  type PhaseTaskStatus,
} from '@/api/project'
import {
  PROJECT_STATUS_TEXT,
  PROJECT_STATUS_TYPE,
  PRACTICE_MODE_TEXT,
  PRACTICE_ENV_TEXT,
  AUDIT_RESULT_TEXT,
  PHASE_STATUS_TEXT,
  PHASE_STATUS_TYPE,
  isUploadedCover,
  resolveCoverBackground,
} from '@/constants/project'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const message = useMessage()
const user = useUserStore()

const id = computed(() => String(route.params.id ?? ''))

const detail = ref<ProjectResource | null>(null)
const history = ref<AuditLogItem[]>([])
const loading = ref(false)
const historyLoading = ref(false)
const errorMsg = ref('')

const activeTab = ref('info')

// ===== 审核弹窗 =====
const auditVisible = ref(false)
const auditResult = ref<'APPROVE' | 'REJECT' | null>(null)
const auditComment = ref('')
const submitting = ref(false)

// ===== 审核历史弹窗 =====
const historyVisible = ref(false)

const statusText = computed(() =>
  detail.value?.projectStatus
    ? PROJECT_STATUS_TEXT[detail.value.projectStatus as keyof typeof PROJECT_STATUS_TEXT] ?? detail.value.projectStatus
    : '',
)

const statusType = computed(() =>
  detail.value?.projectStatus
    ? PROJECT_STATUS_TYPE[detail.value.projectStatus as keyof typeof PROJECT_STATUS_TYPE] ?? 'default'
    : 'default',
)

// 仅待审核状态允许执行审核操作
const canAudit = computed(() => detail.value?.projectStatus === 'REVIEW')

const courseList = computed(() => {
  const courses = detail.value?.courses ?? []
  if (courses.length) return courses.map((c) => c.courseName || c.courseCode || c.id)
  return (detail.value?.courseSummary ?? '')
    .split(',')
    .map((t) => t.trim())
    .filter(Boolean)
})

/** 技能标签（应用技术） */
const techTagList = computed(() =>
  (detail.value?.techTags || '').split(',').map((t) => t.trim()).filter(Boolean),
)

/** 团队人数：团队项目按教学团队人数，个人项目为 1 */
const memberCount = computed(() => {
  const names = (detail.value?.teamName || '').split(',').map((t) => t.trim()).filter(Boolean)
  return detail.value?.practiceMode === 'TEAM' ? Math.max(names.length, 1) : 1
})

// ===== 三步步骤条：项目信息 / 项目资料 / 任务阶段 =====
const stepKeys = ['info', 'material', 'phase']
const stepLabels: Record<string, string> = { info: '项目信息', material: '项目资料', phase: '任务阶段' }
const stepIndex = computed(() => Math.max(0, stepKeys.indexOf(activeTab.value)))
function goStep(key: string) {
  activeTab.value = key
}
function prevStep() {
  if (stepIndex.value > 0) activeTab.value = stepKeys[stepIndex.value - 1]
}
function nextStep() {
  if (stepIndex.value < stepKeys.length - 1) activeTab.value = stepKeys[stepIndex.value + 1]
}

// ===== 阶段任务树（优先后端真实 phases；未返回时按项目状态派生演示结构） =====
const PHASE_TEMPLATE: Array<{ id: string; name: string; children: Array<{ id: string; name: string }> }> = [
  {
    id: 'p1',
    name: '需求与选题',
    children: [
      { id: 'p1-1', name: '需求分析与选题立项' },
      { id: 'p1-2', name: '团队分工与实施计划' },
    ],
  },
  {
    id: 'p2',
    name: '设计与实现',
    children: [
      { id: 'p2-1', name: '方案设计与技术选型' },
      { id: 'p2-2', name: '功能开发与联调' },
    ],
  },
  {
    id: 'p3',
    name: '测试与验收',
    children: [
      { id: 'p3-1', name: '自测与优化' },
      { id: 'p3-2', name: '成果整理与提交' },
    ],
  },
]

function phaseStatusMap(status?: string): Record<string, PhaseTaskStatus> {
  switch (status) {
    case 'APPROVED':
      return { p1: 'DONE', p2: 'DONE', p3: 'DONE' }
    case 'REVIEW':
      return { p1: 'DONE', p2: 'DOING', p3: 'TODO' }
    case 'REJECT':
      return { p1: 'DONE', p2: 'REJECT', p3: 'TODO' }
    default:
      return { p1: 'DOING', p2: 'TODO', p3: 'TODO' }
  }
}

const phaseTree = computed(() => {
  const backendPhases = detail.value?.phases ?? []
  if (backendPhases.length) {
    return backendPhases.map((phase) => ({
      key: phase.id,
      label: phase.name,
      status: phase.status,
      children: (phase.children ?? []).map((child) => ({
        key: child.id,
        label: child.name,
        status: child.status,
      })),
    }))
  }
  const map = phaseStatusMap(detail.value?.projectStatus)
  return PHASE_TEMPLATE.map((phase) => {
    const phaseStatus = map[phase.id]
    return {
      key: phase.id,
      label: phase.name,
      status: phaseStatus,
      children: phase.children.map((child) => ({
        key: child.id,
        label: child.name,
        status: phaseStatus,
      })),
    }
  })
})

/** 附件文件（封面 / 视频已在资料页单独预览，这里只展示独立附件） */
const attachmentFiles = computed(() => (detail.value?.files ?? []).filter((f) => f.fileType === 'FILE'))

function openUrl(url?: string) {
  if (url) window.open(url, '_blank')
}

/** 审核人展示兜底：未取到认证姓名时显示当前登录人，再兜底院级管理者 */
function operatorName(log: AuditLogItem): string {
  return log.operatorName?.trim() || user.profile?.name?.trim() || '院级管理者'
}

function historyStatus(log: AuditLogItem) {
  if (log.auditResult === 'APPROVED') return { text: AUDIT_RESULT_TEXT.APPROVED ?? '通过', type: 'success' as const }
  if (log.auditResult === 'REJECTED') return { text: AUDIT_RESULT_TEXT.REJECTED ?? '不通过', type: 'error' as const }
  return { text: '发起审核', type: 'default' as const }
}

const historyColumns = [
  { title: '审核人', key: 'operatorName', width: 160, render: (row: AuditLogItem) => operatorName(row) },
  { title: '审核时间', key: 'createdDate', width: 180, render: (row: AuditLogItem) => row.createdDate ?? '—' },
  {
    title: '状态',
    key: 'auditResult',
    width: 120,
    render: (row: AuditLogItem) => {
      const s = historyStatus(row)
      return h(NTag, { type: s.type, size: 'small' }, { default: () => s.text })
    },
  },
  { title: '审核意见', key: 'auditComment', ellipsis: { tooltip: true }, render: (row: AuditLogItem) => row.auditComment || '—' },
]

async function loadDetail() {
  if (!id.value) {
    errorMsg.value = '缺少项目 ID'
    return
  }
  loading.value = true
  errorMsg.value = ''
  try {
    detail.value = await getProjectById(id.value)
  } catch (e) {
    errorMsg.value = e instanceof Error ? e.message : '项目详情加载失败'
    console.error('[getProjectById]', e)
  } finally {
    loading.value = false
  }
}

async function loadHistory() {
  historyLoading.value = true
  try {
    const res = await getAuditLogPage({ projectId: id.value, page: 1, pageSize: 50 })
    history.value = res.data
  } catch (e) {
    console.error('[getAuditLogPage]', e)
  } finally {
    historyLoading.value = false
  }
}

function openAudit() {
  auditResult.value = null
  auditComment.value = ''
  auditVisible.value = true
}

async function submitAudit() {
  if (!auditResult.value) {
    message.warning('请选择审核结果')
    return
  }
  if (auditResult.value === 'REJECT' && !auditComment.value.trim()) {
    message.warning('审核不通过时，请填写不通过原因')
    return
  }
  submitting.value = true
  try {
    await auditProject({
      id: id.value,
      auditResult: auditResult.value,
      auditComment: auditComment.value.trim() || undefined,
    })
    message.success('审核完成')
    auditVisible.value = false
    await Promise.all([loadDetail(), loadHistory()])
  } catch (e) {
    message.error(e instanceof Error ? e.message : '审核提交失败')
  } finally {
    submitting.value = false
  }
}

function openHistory() {
  historyVisible.value = true
}

onMounted(async () => {
  await loadDetail()
  await loadHistory()
})
</script>

<template>
  <NSpin :show="loading">
    <div v-if="errorMsg" class="state-block">
      <NEmpty :description="errorMsg" />
      <NSpace>
        <NButton size="small" @click="router.back()">返回</NButton>
        <NButton size="small" type="primary" @click="loadDetail">重试</NButton>
      </NSpace>
    </div>

    <div v-else-if="detail" class="audit-detail">
      <div class="head">
        <NButton size="small" @click="router.back()">← 返回列表</NButton>
        <NSpace align="center">
          <span class="title">{{ detail.projectTitle }}</span>
          <NTag v-if="statusText" :type="statusType" size="small">{{ statusText }}</NTag>
        </NSpace>
      </div>

      <NAlert
        v-if="detail.projectStatus === 'REJECT' && detail.auditRemark"
        type="error"
        title="审核不通过原因"
      >
        {{ detail.auditRemark }}
      </NAlert>

      <!-- 步骤条：项目信息 / 项目资料 / 任务阶段 -->
      <div class="step-bar">
        <template v-for="(key, idx) in stepKeys" :key="key">
          <div class="step-item" :class="{ active: activeTab === key, done: idx < stepIndex }" @click="goStep(key)">
            <span class="step-no">{{ idx + 1 }}</span>
            <span class="step-name">{{ stepLabels[key] }}</span>
          </div>
          <span v-if="idx < stepKeys.length - 1" class="step-arrow">›</span>
        </template>
      </div>

      <!-- 项目信息（只读） -->
      <div v-show="activeTab === 'info'" class="info-body">
        <div class="info-top">
          <div class="cover" :style="{ background: resolveCoverBackground(detail.coverImage, detail.id || detail.projectTitle) }">
            <NImage
              v-if="isUploadedCover(detail.coverImage)"
              :src="detail.coverImage"
              class="cover-img"
              object-fit="cover"
            />
          </div>
          <div class="info-grid">
            <div class="info-item">
              <span class="info-label">项目名称</span>
              <span class="info-value">{{ detail.projectTitle || '—' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">应用领域</span>
              <span class="info-value">{{ detail.fieldCategory ?? '—' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">实训方式</span>
              <span class="info-value">{{ PRACTICE_MODE_TEXT[detail.practiceMode ?? ''] ?? '—' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">实训时长</span>
              <span class="info-value">{{ detail.practiceHours != null ? detail.practiceHours + ' 学时' : '—' }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">推荐人数(组)</span>
              <span class="info-value">{{ memberCount }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">涉及课程</span>
              <span class="info-value">{{ courseList.length ? courseList.join('、') : '—' }}</span>
            </div>
          </div>
        </div>
        <div class="info-item block">
          <span class="info-label">技能标签</span>
          <div class="tag-row">
            <NTag v-for="t in techTagList" :key="t" size="small" class="tech-tag">{{ t }}</NTag>
            <span v-if="!techTagList.length" class="info-value">—</span>
          </div>
        </div>
        <div class="info-item block">
          <span class="info-label">项目简介</span>
          <p class="intro">{{ detail.projectIntro || '—' }}</p>
        </div>
        <div class="info-item block">
          <span class="info-label">实训环境</span>
          <div class="env-card">{{ PRACTICE_ENV_TEXT[detail.practiceEnv ?? ''] ?? '—' }}</div>
        </div>
      </div>

      <!-- 项目资料（只读） -->
      <div v-show="activeTab === 'material'" class="material-body">
        <div class="cover cover-lg" :style="{ background: resolveCoverBackground(detail.coverImage, detail.id || detail.projectTitle) }">
          <NImage
            v-if="isUploadedCover(detail.coverImage)"
            :src="detail.coverImage"
            class="cover-img"
            object-fit="cover"
          />
        </div>
        <NSpace v-if="detail.introVideo" align="center">
          <NButton size="small" @click="openUrl(detail.introVideo)">查看说明视频</NButton>
          <span class="muted">{{ detail.introVideo }}</span>
        </NSpace>
        <div v-if="attachmentFiles.length" class="file-list">
          <NSpace v-for="file in attachmentFiles" :key="file.id" align="center">
            <span class="file-name">{{ file.fileName }}</span>
            <NButton size="small" @click="openUrl(file.fileUrl)">下载</NButton>
          </NSpace>
        </div>
        <NEmpty
          v-if="!detail.coverImage && !detail.introVideo && !attachmentFiles.length"
          description="暂未上传项目资料"
        />
      </div>

      <!-- 任务阶段（只读） -->
      <div v-show="activeTab === 'phase'" class="phase-body">
        <div v-for="phase in phaseTree" :key="phase.key" class="phase">
          <div class="phase-head">
            <span class="phase-name">{{ phase.label }}</span>
            <NTag size="small" :type="PHASE_STATUS_TYPE[phase.status] ?? 'default'">
              {{ PHASE_STATUS_TEXT[phase.status] ?? phase.status }}
            </NTag>
          </div>
          <div class="phase-children">
            <div v-for="child in phase.children" :key="child.key" class="child">
              <span class="child-dot" />
              <span class="child-name">{{ child.label }}</span>
              <NTag size="small" :type="PHASE_STATUS_TYPE[child.status] ?? 'default'">
                {{ PHASE_STATUS_TEXT[child.status] ?? child.status }}
              </NTag>
            </div>
          </div>
        </div>
        <NEmpty v-if="!phaseTree.length" description="暂无阶段任务" />
      </div>

      <!-- 底部操作 -->
      <div class="footer-actions">
        <NSpace align="center">
          <NButton @click="openHistory">审核记录</NButton>
          <NButton :disabled="stepIndex === 0" @click="prevStep">上一页</NButton>
          <NButton v-if="stepIndex < stepKeys.length - 1" type="primary" @click="nextStep">下一页</NButton>
          <NButton v-if="canAudit" type="primary" @click="openAudit">审 核</NButton>
          <NAlert v-else type="info" :title="`当前状态为「${statusText}」，不可重复审核`" />
        </NSpace>
      </div>
    </div>

    <!-- 审核弹窗 -->
    <NModal v-model:show="auditVisible" title="项目审核" preset="card" style="max-width: 520px">
      <NRadioGroup v-model:value="auditResult" class="result-group">
        <NRadio value="APPROVE">审核通过</NRadio>
        <NRadio value="REJECT">审核不通过</NRadio>
      </NRadioGroup>
      <NInput
        v-if="auditResult === 'REJECT'"
        v-model:value="auditComment"
        type="textarea"
        :rows="4"
        :maxlength="500"
        show-count
        class="comment-input"
        placeholder="请填写不通过原因（必填，500 字以内）"
      />
      <template #footer>
        <NSpace justify="end">
          <NButton @click="auditVisible = false">取 消</NButton>
          <NButton type="primary" :loading="submitting" @click="submitAudit">提交审核</NButton>
        </NSpace>
      </template>
    </NModal>

    <!-- 审核历史弹窗 -->
    <NModal
      v-model:show="historyVisible"
      :title="`审核历史${detail?.projectTitle ? ' - ' + detail.projectTitle : ''}`"
      preset="card"
      style="max-width: 760px"
    >
      <NSpin :show="historyLoading">
        <NDataTable
          :columns="historyColumns"
          :data="history"
          :row-key="(row) => row.id"
          :bordered="false"
        />
        <NEmpty v-if="!historyLoading && !history.length" description="暂无审核记录" />
      </NSpin>
    </NModal>
  </NSpin>
</template>

<style scoped>
.audit-detail {
  display: flex;
  flex-direction: column;
  gap: 16px;
}
.head {
  display: flex;
  align-items: center;
  gap: 16px;
}
.title {
  font-size: 20px;
  font-weight: 600;
  color: #1f2937;
}
.material-body,
.phase-body {
  display: flex;
  flex-direction: column;
  gap: 12px;
  padding: 8px 0;
}
.cover {
  min-height: 140px;
  max-height: 220px;
  border-radius: 8px;
  overflow: hidden;
}
.cover-img {
  width: 100%;
  height: 100%;
}
.cover-lg {
  width: 100%;
  max-width: 360px;
}
/* 步骤条 */
.step-bar {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 4px 0 8px;
}
.step-item {
  display: flex;
  align-items: center;
  gap: 6px;
  color: #94a3b8;
  font-size: 14px;
  cursor: pointer;
}
.step-item.active {
  color: #2563eb;
  font-weight: 600;
}
.step-item.done {
  color: #16a34a;
}
.step-no {
  width: 20px;
  height: 20px;
  border-radius: 50%;
  background: #e2e8f0;
  color: #64748b;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
}
.step-item.active .step-no {
  background: #2563eb;
  color: #fff;
}
.step-arrow {
  color: #cbd5e1;
}
/* 信息页 */
.info-body {
  display: flex;
  flex-direction: column;
  gap: 16px;
  padding: 8px 0;
}
.info-top {
  display: flex;
  gap: 20px;
}
.info-top .cover {
  width: 220px;
  min-height: 140px;
  flex-shrink: 0;
}
.info-grid {
  flex: 1;
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 14px 24px;
}
.info-item {
  display: flex;
  flex-direction: column;
  gap: 4px;
}
.info-label {
  font-size: 13px;
  color: #6b7280;
}
.info-value {
  font-size: 14px;
  color: #1f2937;
}
.tag-row {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}
.intro {
  margin: 0;
  font-size: 14px;
  color: #1f2937;
  line-height: 1.7;
  white-space: pre-wrap;
}
.env-card {
  display: inline-flex;
  padding: 10px 16px;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  background: #f8fafc;
  color: #374151;
  font-size: 14px;
}
.phase {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.phase-head {
  display: flex;
  align-items: center;
  gap: 8px;
}
.phase-name {
  font-weight: 600;
  color: #1f2937;
}
.phase-children {
  display: flex;
  flex-direction: column;
  gap: 6px;
  padding-left: 18px;
}
.child {
  display: flex;
  align-items: center;
  gap: 8px;
}
.child-dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #94a3b8;
}
.child-name {
  font-size: 13px;
  color: #4b5563;
}
.file-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.file-name {
  font-size: 13px;
  color: #1f2937;
}
.footer-actions {
  display: flex;
  justify-content: flex-end;
}
.result-group {
  display: flex;
  gap: 24px;
  margin-bottom: 16px;
}
.comment-input {
  margin-top: 4px;
}
.muted {
  color: #9ca3af;
  font-size: 13px;
}
.state-block {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  padding: 40px 0;
}
</style>
