<!-- 课程建设者首页：欢迎条 + 实战/模拟页签 + 待办事项 + 项目流程 -->
<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import {
  NButton,
  NSelect,
  NSpin,
  NEmpty,
  NModal,
  NSpace,
  NTag,
  useMessage,
} from 'naive-ui'
import { getTodoPage, type TodoItem } from '@/api/dashboard'
import {
  getMyProjectPage,
  submitProjectAudit,
  removeProject,
  type ProjectResource,
} from '@/api/project'
import { PROJECT_STATUS_TEXT, PROJECT_STATUS_TYPE } from '@/constants/project'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const message = useMessage()
const user = useUserStore()

// ===== 页签：实战项目 / 模拟项目 =====
type TabKey = 'practice' | 'mock'
interface TabItem {
  key: TabKey
  label: string
  badge?: number
}
const activeTab = ref<TabKey>('practice')

const tabs = computed<TabItem[]>(() => [
  { key: 'practice', label: '实战项目' },
  { key: 'mock', label: '模拟项目', badge: mineTotal.value },
])

// 学年学期（后端暂未下发，先展示当前学期占位）
const term = ref('2026-2027 年度 第一学期')
const termOptions = [{ label: '2026-2027 年度 第一学期', value: '2026-2027-1' }]

// ===== 实战项目待办（看板待办接口） =====
const todos = ref<TodoItem[]>([])
const todoLoading = ref(false)

async function loadTodos() {
  todoLoading.value = true
  try {
    const res = await getTodoPage({ page: 1, size: 10 })
    todos.value = res.data
  } catch (e) {
    message.error('实战项目待办加载失败')
    console.error('[getTodoPage]', e)
  } finally {
    todoLoading.value = false
  }
}

// ===== 模拟项目待办（我的项目） =====
const mine = ref<ProjectResource[]>([])
const mineLoading = ref(false)
const mineTotal = ref(0)

async function loadMine() {
  mineLoading.value = true
  try {
    const res = await getMyProjectPage({ page: 1, pageSize: 20 })
    mine.value = res.data
    mineTotal.value = Number(res.totalNumber)
  } catch (e) {
    message.error('模拟项目待办加载失败')
    console.error('[getMyProjectPage]', e)
  } finally {
    mineLoading.value = false
  }
}

// ===== 项目流程步骤 =====
interface FlowStep {
  name: string
  active: boolean
  count?: number
  countLabel?: string
}

/** 实战项目流程：建设者参与的阶段置蓝，审核 / 实施阶段置灰 */
const PRACTICE_FLOW: FlowStep[] = [
  { name: '项目申请', active: true, count: 0, countLabel: '项目申请' },
  { name: '项目设计', active: true, count: 0, countLabel: '项目设计' },
  { name: '院级审核', active: false },
  { name: '校级审核', active: false },
  { name: '项目安排', active: false },
  { name: '项目实施', active: false },
  { name: '结项初审', active: false },
  { name: '结项复审', active: false },
  { name: '已结项', active: true, count: 0, countLabel: '已结项' },
]

/** 模拟项目流程：资源建设阶段计数取我的项目总数 */
const MOCK_FLOW = computed<FlowStep[]>(() => [
  { name: '资源建设', active: true, count: mineTotal.value, countLabel: '建设中' },
  { name: '教学安排', active: false },
  { name: '项目教学', active: false },
  { name: '项目结项', active: false },
  { name: '任务归档', active: false },
])

const activeFlow = computed<FlowStep[]>(() =>
  activeTab.value === 'practice' ? PRACTICE_FLOW : MOCK_FLOW.value,
)

// ===== 模拟项目操作 =====
function goEdit(project: ProjectResource) {
  router.push(`/project/create?id=${project.id}`)
}

// 删除确认
const deleteVisible = ref(false)
const deleting = ref(false)
const pendingDelete = ref<ProjectResource | null>(null)

function askDelete(project: ProjectResource) {
  pendingDelete.value = project
  deleteVisible.value = true
}

async function confirmDelete() {
  if (!pendingDelete.value) return
  deleting.value = true
  try {
    await removeProject(pendingDelete.value.id)
    message.success('项目已删除')
    deleteVisible.value = false
    pendingDelete.value = null
    loadMine()
  } catch (e) {
    message.error((e as Error)?.message || '删除失败')
  } finally {
    deleting.value = false
  }
}

// 提交审核确认
const submitVisible = ref(false)
const submitting = ref(false)
const pendingSubmit = ref<ProjectResource | null>(null)

function askSubmit(project: ProjectResource) {
  pendingSubmit.value = project
  submitVisible.value = true
}

async function confirmSubmit() {
  if (!pendingSubmit.value) return
  submitting.value = true
  try {
    await submitProjectAudit({ id: pendingSubmit.value.id })
    message.success('已提交审核')
    submitVisible.value = false
    pendingSubmit.value = null
    loadMine()
  } catch (e) {
    message.error((e as Error)?.message || '提交审核失败')
  } finally {
    submitting.value = false
  }
}

function statusText(p: ProjectResource) {
  return PROJECT_STATUS_TEXT[p.projectStatus as keyof typeof PROJECT_STATUS_TEXT] ?? p.projectStatus ?? '—'
}

function statusType(p: ProjectResource) {
  return (
    PROJECT_STATUS_TYPE[p.projectStatus as keyof typeof PROJECT_STATUS_TYPE] ?? 'default'
  )
}

onMounted(() => {
  loadTodos()
  loadMine()
})
</script>

<template>
  <div class="builder-dashboard">
    <!-- 欢迎横幅 -->
    <section class="welcome-banner">
      <div class="welcome-left">
        <div class="avatar">{{ user.profile?.name?.slice(0, 1) || 'U' }}</div>
        <div class="welcome-text">
          <div class="welcome-title">欢迎回来，{{ user.profile?.name || '同学' }}</div>
        </div>
      </div>
      <div class="welcome-right">
        <span class="role-tag">当前角色：{{ user.roleName }}</span>
        <span class="divider">|</span>
        <NSelect v-model:value="term" :options="termOptions" size="small" style="width: 220px" />
      </div>
    </section>

    <!-- 实战 / 模拟 页签 -->
    <section class="panel tab-panel">
      <div class="tab-pill">
        <button
          v-for="tab in tabs"
          :key="tab.key"
          class="tab-item"
          :class="{ active: activeTab === tab.key }"
          @click="activeTab = tab.key"
        >
          {{ tab.label }}
          <span v-if="tab.badge" class="tab-badge">{{ tab.badge }}</span>
        </button>
      </div>
    </section>

    <!-- 待办事项 -->
    <section class="panel">
      <div class="panel-head">
        <span class="panel-title bell-title">🔔 待办事项</span>
      </div>

      <NSpin :show="todoLoading || mineLoading">
        <!-- 实战项目 -->
        <template v-if="activeTab === 'practice'">
          <table v-if="todos.length" class="todo-table">
            <thead>
              <tr>
                <th>项目名称</th>
                <th>当前阶段</th>
                <th>负责人/申请人</th>
                <th>更新时间</th>
                <th class="col-op">操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in todos" :key="item.id">
                <td class="cell-title">{{ item.title }}</td>
                <td>{{ item.categoryName || '—' }}</td>
                <td>{{ item.submitter || '—' }}</td>
                <td>{{ item.createdAt || '—' }}</td>
                <td class="col-op">—</td>
              </tr>
            </tbody>
          </table>
          <NEmpty v-else description="暂无待办事项" class="todo-empty" />
        </template>

        <!-- 模拟项目 -->
        <template v-else>
          <table v-if="mine.length" class="todo-table">
            <thead>
              <tr>
                <th>项目名称</th>
                <th>项目状态</th>
                <th>创建人</th>
                <th>创建时间</th>
                <th class="col-op">操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="p in mine" :key="p.id">
                <td class="cell-title">{{ p.projectTitle }}</td>
                <td>
                  <NTag :type="statusType(p)" size="small">{{ statusText(p) }}</NTag>
                </td>
                <td>{{ p.creatorName || '—' }}</td>
                <td>{{ p.createdDate || '—' }}</td>
                <td class="col-op actions">
                  <NButton size="small" type="primary" text @click="goEdit(p)">编辑</NButton>
                  <NButton size="small" type="error" text @click="askDelete(p)">删除</NButton>
                  <NButton size="small" type="primary" text @click="askSubmit(p)">提交审核</NButton>
                </td>
              </tr>
            </tbody>
          </table>
          <NEmpty v-else description="暂无待办事项" class="todo-empty" />
        </template>
      </NSpin>
    </section>

    <!-- 项目流程 -->
    <section class="panel">
      <div class="panel-head">
        <span class="panel-title">{{ activeTab === 'practice' ? '实战项目流程' : '模拟项目流程' }}</span>
      </div>
      <div class="flow-track">
        <template v-for="(step, i) in activeFlow" :key="step.name">
          <div class="flow-step" :class="{ active: step.active }">
            <div class="flow-check" :class="{ active: step.active }">✓</div>
            <div class="flow-name">{{ step.name }}</div>
            <div v-if="step.countLabel" class="flow-count">{{ step.countLabel }} {{ step.count }}个</div>
          </div>
          <span v-if="i < activeFlow.length - 1" class="flow-arrow">›</span>
        </template>
      </div>
    </section>

    <!-- 删除确认 -->
    <NModal v-model:show="deleteVisible" title="删除项目" preset="card" style="max-width: 420px">
      <div>确认删除项目「{{ pendingDelete?.projectTitle }}」吗？删除后不可恢复。</div>
      <template #footer>
        <NSpace justify="end">
          <NButton @click="deleteVisible = false">取消</NButton>
          <NButton type="error" :loading="deleting" @click="confirmDelete">确认删除</NButton>
        </NSpace>
      </template>
    </NModal>

    <!-- 提交审核确认 -->
    <NModal v-model:show="submitVisible" title="提交审核" preset="card" style="max-width: 420px">
      <div class="confirm-text">
        提交前请确认项目基础信息、项目资料与任务阶段均已填写完整。项目「{{ pendingSubmit?.projectTitle }}」提交后将进入院级管理者审核流程。
      </div>
      <template #footer>
        <NSpace justify="end">
          <NButton @click="submitVisible = false">再检查一下</NButton>
          <NButton type="primary" :loading="submitting" @click="confirmSubmit">确认提交审核</NButton>
        </NSpace>
      </template>
    </NModal>
  </div>
</template>

<style scoped>
.builder-dashboard {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

/* 欢迎横幅 */
.welcome-banner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 20px 24px;
  border-radius: 14px;
  background: linear-gradient(135deg, #eaf2ff 0%, #f1f7ff 60%, #f7f3ff 100%);
  border: 1px solid #e8eefb;
}
.welcome-left {
  display: flex;
  align-items: center;
  gap: 14px;
}
.avatar {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  background: linear-gradient(135deg, #7aa7ff 0%, #4f7df0 100%);
  color: #fff;
  font-size: 20px;
  font-weight: 600;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}
.welcome-title {
  font-size: 18px;
  font-weight: 600;
  color: #1f2937;
}
.welcome-right {
  display: flex;
  align-items: center;
  gap: 12px;
}
.role-tag {
  font-size: 13px;
  color: #374151;
}
.divider {
  color: #d1d5db;
}

/* 通用面板 */
.panel {
  background: #fff;
  border: 1px solid #eef2f7;
  border-radius: 14px;
  padding: 20px 24px;
}
.panel-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 16px;
}
.panel-title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2937;
}

/* 页签胶囊 */
.tab-panel {
  padding: 12px 16px;
}
.tab-pill {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  background: #f1f5f9;
  border-radius: 999px;
  padding: 4px;
}
.tab-item {
  border: none;
  background: transparent;
  border-radius: 999px;
  padding: 8px 24px;
  font-size: 14px;
  color: #475569;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 6px;
}
.tab-item.active {
  background: #2563eb;
  color: #fff;
  font-weight: 600;
}
.tab-badge {
  background: #ef4444;
  color: #fff;
  border-radius: 999px;
  min-width: 18px;
  height: 18px;
  font-size: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 5px;
}

/* 待办表格 */
.todo-table {
  width: 100%;
  border-collapse: collapse;
}
.todo-table th {
  text-align: left;
  font-size: 13px;
  font-weight: 500;
  color: #6b7280;
  padding: 12px 14px;
}
.todo-table td {
  font-size: 13px;
  color: #1f2937;
  padding: 14px;
  border-top: 1px solid #f1f5f9;
}
.cell-title {
  font-weight: 500;
}
.col-op {
  width: 180px;
  text-align: left;
}
.actions {
  display: flex;
  align-items: center;
  gap: 6px;
}
.todo-empty {
  padding: 32px 0;
}

/* 流程步骤 */
.flow-track {
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
  gap: 10px;
  overflow-x: auto;
  padding-bottom: 4px;
}
.flow-step {
  flex-shrink: 0;
  width: 116px;
  border: 1px solid #eef2f7;
  border-radius: 12px;
  background: #f8fafc;
  padding: 16px 12px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}
.flow-step.active {
  background: #fff;
  border: 1.5px solid #2563eb;
}
.flow-check {
  width: 34px;
  height: 34px;
  border-radius: 50%;
  background: #e5e7eb;
  color: #9ca3af;
  font-size: 15px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.flow-check.active {
  background: #dbeafe;
  color: #2563eb;
}
.flow-name {
  font-size: 13px;
  color: #9ca3af;
  text-align: center;
}
.flow-step.active .flow-name {
  color: #1f2937;
  font-weight: 600;
}
.flow-count {
  font-size: 12px;
  color: #2563eb;
  background: #dbeafe;
  border-radius: 8px;
  padding: 2px 10px;
}
.flow-arrow {
  flex-shrink: 0;
  color: #cbd5e1;
  font-size: 20px;
  margin-top: 28px;
}

.confirm-text {
  font-size: 14px;
  color: #374151;
  line-height: 1.7;
}
</style>
