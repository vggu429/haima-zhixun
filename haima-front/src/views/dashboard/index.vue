<!-- src/views/dashboard/index.vue —— 首页看板：欢迎横幅 + 彩色统计卡 + 状态分布/趋势 + 待办表格 + 项目流程 -->
<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useMessage } from 'naive-ui'
import { useRouter } from 'vue-router'
import {
  getStatusStats,
  getTodoPage,
  getTrend,
  type StatusStat,
  type TodoItem,
  type TrendPoint,
} from '@/api/dashboard'
import { toCascaderOptions } from '@/api/dict'
import { useChart } from '@/composables/useChart'
import { PROJECT_STATUS_TEXT } from '@/constants/project'
import { useAppStore } from '@/stores/app'
import { useUserStore } from '@/stores/user'
import BuilderDashboard from './BuilderDashboard.vue'
import AdminDashboard from './AdminDashboard.vue'

const message = useMessage()
const router = useRouter()
const user = useUserStore()

// 课程建设者 / 系统管理员使用独立看板；院级管理者保留原统计图表看板
const isBuilder = computed(() => user.role === 'BUILDER')
const isAdmin = computed(() => user.role === 'ADMIN')

// 待办「去审核」入口仅院级管理者可见；建设者首页不出现审核操作
const canAudit = computed(() => user.role === 'MANAGER')

const stats = ref<StatusStat[]>([])
const total = ref(0)

// 分类筛选：选项来自字典
const app = useAppStore()
const categoryId = ref<number | null>(null)
const cascaderOptions = computed(() => toCascaderOptions(app.dictMap['category'] ?? []))

// 两张图 = 两次 useChart()，每次独立副本
const { setEl: setBarEl, setOption: setBar } = useChart()
const { setEl: setLineEl, setOption: setLine } = useChart()

// 趋势天数可切换
const days = ref(7)

// 待办列表
const todos = ref<TodoItem[]>([])
const todoTotal = ref(0)
const page = ref(1)
const pageSize = 10
const loading = ref(false)

// 学年学期（后端暂未下发，先展示当前学期占位）
const term = ref('2026-2027 年度 第一学期')
const termOptions = [{ label: '2026-2027 年度 第一学期', value: '2026-2027-1' }]

/** 四张统计卡：沿用真实状态计数，tag/color 仅用于卡片配色 */
const cards = computed(() => {
  const find = (st: string) => stats.value.find((s) => s.status === st)
  return [
    { label: '项目总数', tag: '全部', value: total.value, color: 'orange' },
    { label: '待审核', tag: '待审', value: find('REVIEW')?.count ?? 0, color: 'purple' },
    { label: '已通过', tag: '已通过', value: find('APPROVED')?.count ?? 0, color: 'green' },
    { label: '已驳回', tag: '已驳回', value: find('REJECT')?.count ?? 0, color: 'blue' },
  ]
})

/** 项目流程步骤（静态展示，阶段计数待后端流程接口接入后补充） */
const FLOW_STEPS = [
  '项目申请',
  '项目设计',
  '院级审核',
  '项目安排',
  '项目实施',
  '结项初审',
  '结项复审',
  '已结项',
]

async function loadStats() {
  try {
    stats.value = await getStatusStats()
    total.value = stats.value.reduce((sum, s) => sum + s.count, 0)
  } catch (e) {
    message.error('统计数据加载失败')
    console.error('[getStatusStats]', e)
  }

  setBar({
    tooltip: {},
    grid: { left: 40, right: 20, top: 30, bottom: 30 },
    xAxis: {
      type: 'category',
      data: stats.value.map((s) => PROJECT_STATUS_TEXT[s.status as keyof typeof PROJECT_STATUS_TEXT] ?? s.status),
      axisLabel: { interval: 0, rotate: 20 },
    },
    yAxis: { type: 'value', minInterval: 1 },
    series: [{ type: 'bar', data: stats.value.map((s) => s.count), barWidth: '40%', itemStyle: { borderRadius: [6, 6, 0, 0] } }],
  })
}

async function loadTrend() {
  let trend: TrendPoint[] = []
  try {
    trend = await getTrend(days.value)
  } catch (e) {
    message.error('趋势数据加载失败')
    console.error('[getTrend]', e)
  }

  setLine({
    tooltip: { trigger: 'axis' },
    grid: { left: 40, right: 20, top: 30, bottom: 30 },
    xAxis: { type: 'category', data: trend.map((p) => p.date) },
    yAxis: { type: 'value', minInterval: 1 },
    series: [{ type: 'line', data: trend.map((p) => p.count), smooth: true, areaStyle: {} }],
  })
}

async function loadTodos() {
  loading.value = true
  try {
    const res = await getTodoPage({
      page: page.value,
      size: pageSize,
      categoryId: categoryId.value ?? undefined,
    })
    todos.value = res.data
    todoTotal.value = Number(res.totalNumber)
  } catch (e) {
    message.error('待办列表加载失败')
    console.error('[getTodoPage]', e)
  } finally {
    loading.value = false
  }
}

function onCategoryChange() {
  page.value = 1
  loadTodos()
}

function goAudit(item: TodoItem) {
  router.push(`/project/audit/${item.id}`)
}

onMounted(async () => {
  if (isBuilder.value || isAdmin.value) return
  try {
    await app.loadDict('category')
  } catch (e) {
    message.error('分类字典加载失败')
    console.error('[loadDict]', e)
  }

  await loadStats()
  await loadTrend()
  await loadTodos()
})
</script>

<template>
  <BuilderDashboard v-if="isBuilder" />
  <AdminDashboard v-else-if="isAdmin" />
  <div v-else class="dashboard">
    <!-- 欢迎横幅 -->
    <section class="welcome-banner">
      <div class="welcome-left">
        <div class="avatar">{{ user.profile?.name?.slice(0, 1) || 'U' }}</div>
        <div class="welcome-text">
          <div class="welcome-title">欢迎回来，{{ user.profile?.name || '同学' }}</div>
          <div class="welcome-sub">今天也继续完善你的实训项目吧</div>
        </div>
      </div>
      <div class="welcome-right">
        <span class="role-tag">当前角色：{{ user.roleName }}</span>
        <span class="divider">|</span>
        <n-select v-model:value="term" :options="termOptions" size="small" style="width: 220px" />
      </div>
    </section>

    <!-- 数据统计 + 状态分布 -->
    <section class="panel stats-panel">
      <div class="panel-head">
        <span class="panel-title">项目数据统计</span>
        <n-button size="small" @click="loadStats">刷新</n-button>
      </div>

      <div class="stats-body">
        <div class="cards-grid">
          <div v-for="c in cards" :key="c.label" class="stat-card" :class="`color--${c.color}`">
            <div class="stat-top">
              <span class="stat-label">{{ c.label }}</span>
              <span class="stat-tag">{{ c.tag }}</span>
            </div>
            <div class="stat-value">{{ c.value }}</div>
          </div>
        </div>
        <div class="chart-card">
          <div class="chart-title">项目状态分布</div>
          <div :ref="setBarEl" class="chart-box" />
        </div>
      </div>
    </section>

    <!-- 提交趋势 -->
    <section class="panel">
      <div class="panel-head">
        <span class="panel-title">近 {{ days }} 天提交趋势</span>
        <n-radio-group v-model:value="days" size="small" @update:value="loadTrend">
          <n-radio-button :value="7">7 天</n-radio-button>
          <n-radio-button :value="30">30 天</n-radio-button>
        </n-radio-group>
      </div>
      <div :ref="setLineEl" class="chart-box trend-box" />
    </section>

    <!-- 待办事项 -->
    <section class="panel">
      <div class="panel-head">
        <span class="panel-title">待办事项</span>
        <n-space align="center">
          <n-cascader
            v-model:value="categoryId"
            :options="cascaderOptions"
            check-strategy="child"
            placeholder="按分类筛选"
            clearable
            size="small"
            style="width: 220px"
            @update:value="onCategoryChange"
          />
          <n-button size="small" @click="loadTodos">刷新</n-button>
        </n-space>
      </div>

      <n-spin :show="loading">
        <table v-if="todos.length" class="todo-table">
          <thead>
            <tr>
              <th>项目名称</th>
              <th>当前阶段</th>
              <th>负责人/申请人</th>
              <th>更新时间</th>
              <th v-if="canAudit" class="col-op">操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in todos" :key="item.id">
              <td class="cell-title">{{ item.title }}</td>
              <td>{{ item.categoryName || '—' }}</td>
              <td>{{ item.submitter || '—' }}</td>
              <td>{{ item.createdAt || '—' }}</td>
              <td v-if="canAudit" class="col-op">
                <n-button size="small" type="primary" @click="goAudit(item)">去审核</n-button>
              </td>
            </tr>
          </tbody>
        </table>
        <n-empty v-else description="暂无待办事项" class="todo-empty" />

        <n-pagination
          v-model:page="page"
          class="todo-pager"
          :item-count="todoTotal"
          :page-size="pageSize"
          @update:page="loadTodos"
        />
      </n-spin>
    </section>

    <!-- 项目流程 -->
    <section class="panel">
      <div class="panel-head">
        <span class="panel-title">实战项目流程</span>
      </div>
      <div class="flow-track">
        <template v-for="(step, i) in FLOW_STEPS" :key="step">
          <div class="flow-step">
            <div class="flow-check">✓</div>
            <div class="flow-name">{{ step }}</div>
          </div>
          <span v-if="i < FLOW_STEPS.length - 1" class="flow-arrow">›</span>
        </template>
      </div>
    </section>
  </div>
</template>

<style scoped>
.dashboard {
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
.welcome-sub {
  margin-top: 4px;
  font-size: 13px;
  color: #6b7280;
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

/* 统计区 */
.stats-body {
  display: flex;
  gap: 16px;
}
.cards-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 14px;
  width: 46%;
  flex-shrink: 0;
}
.stat-card {
  border-radius: 12px;
  padding: 16px 18px;
  border: 1px solid;
}
.stat-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 10px;
}
.stat-label {
  font-size: 14px;
  color: #374151;
}
.stat-tag {
  font-size: 12px;
  border-radius: 8px;
  padding: 2px 10px;
}
.stat-value {
  font-size: 30px;
  font-weight: 700;
  line-height: 1;
}

.color--orange {
  background: #fff7ed;
  border-color: #fed7aa;
}
.color--orange .stat-tag {
  background: #ffedd5;
  color: #f58a3d;
}
.color--orange .stat-value {
  color: #f58a3d;
}
.color--purple {
  background: #f5f3ff;
  border-color: #ddd6fe;
}
.color--purple .stat-tag {
  background: #ede9fe;
  color: #7c3aed;
}
.color--purple .stat-value {
  color: #7c3aed;
}
.color--green {
  background: #f0fdf4;
  border-color: #bbf7d0;
}
.color--green .stat-tag {
  background: #dcfce7;
  color: #16a34a;
}
.color--green .stat-value {
  color: #16a34a;
}
.color--blue {
  background: #eff6ff;
  border-color: #bfdbfe;
}
.color--blue .stat-tag {
  background: #dbeafe;
  color: #2563eb;
}
.color--blue .stat-value {
  color: #2563eb;
}

.chart-card {
  flex: 1;
  min-width: 0;
  border: 1px solid #eef2f7;
  border-radius: 12px;
  padding: 16px 18px;
}
.chart-title {
  font-size: 14px;
  font-weight: 600;
  color: #374151;
  margin-bottom: 10px;
}
.chart-box {
  height: 300px;
}
.trend-box {
  height: 280px;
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
  background: #f8fafc;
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
  text-align: center;
  width: 120px;
}
.todo-empty {
  padding: 32px 0;
}
.todo-pager {
  margin-top: 12px;
  justify-content: flex-end;
}

/* 流程步骤 */
.flow-track {
  display: flex;
  align-items: center;
  gap: 10px;
  overflow-x: auto;
  padding-bottom: 4px;
}
.flow-step {
  flex-shrink: 0;
  width: 116px;
  border: 1px solid #e5e7eb;
  border-radius: 12px;
  background: #f8fafc;
  padding: 16px 12px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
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
.flow-name {
  font-size: 13px;
  color: #9ca3af;
  text-align: center;
}
.flow-arrow {
  flex-shrink: 0;
  color: #cbd5e1;
  font-size: 20px;
}
</style>
