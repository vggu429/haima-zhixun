<!-- 系统管理员首页：平台概览（账号 / 角色 / 学院 / 模板 / 项目统计） + 系统管理快捷入口 -->
<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { NSpin, NEmpty, useMessage } from 'naive-ui'
import { getAdminOverview, type AdminOverview, type AdminOverviewItem } from '@/api/admin'
import { useChart } from '@/composables/useChart'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const message = useMessage()
const user = useUserStore()

const loading = ref(false)
const overview = ref<AdminOverview | null>(null)

// 三张图各自独立实例
const { setEl: setRoleEl, setOption: setRole } = useChart()
const { setEl: setStatusEl, setOption: setStatus } = useChart()
const { setEl: setCategoryEl, setOption: setCategory } = useChart()

const PALETTE = ['#4f7df0', '#7c3aed', '#f58a3d', '#2fc4c9', '#f4568f', '#16a34a', '#2563eb']

const cards = computed(() => {
  const o = overview.value
  return [
    { label: '用户总数', value: o?.userTotal ?? 0, color: 'blue', tag: '全平台' },
    { label: '启用账号', value: o?.userEnabled ?? 0, color: 'green', tag: '启用' },
    { label: '禁用账号', value: o?.userDisabled ?? 0, color: 'gray', tag: '禁用' },
    { label: '角色数量', value: o?.roleCount ?? 0, color: 'purple', tag: '角色' },
    { label: '学院数量', value: o?.orgCount ?? 0, color: 'orange', tag: '学院' },
    { label: '阶段模板', value: o?.templateCount ?? 0, color: 'cyan', tag: '模板' },
    { label: '项目总数', value: o?.projectTotal ?? 0, color: 'blue', tag: '全平台' },
  ]
})

/** 系统管理快捷入口 */
const shortcuts = [
  { title: '用户管理', desc: '账号开户、角色与学院归属、启用禁用', path: '/admin/users', icon: '👤' },
  { title: '角色管理', desc: '角色定义与关联菜单权限', path: '/admin/roles', icon: '🛡️' },
  { title: '学院管理', desc: '学院 / 租户信息与成员规模维护', path: '/admin/orgs', icon: '🏫' },
  { title: '字典管理', desc: '应用领域等基础字典项维护', path: '/dict/list', icon: '📚' },
]

function renderRoleChart(list: AdminOverviewItem[]) {
  setRole({
    tooltip: { trigger: 'item', formatter: '{b}：{c} 人（{d}%）' },
    legend: { bottom: 0, icon: 'circle', itemWidth: 10, textStyle: { fontSize: 12 } },
    color: PALETTE,
    series: [
      {
        type: 'pie',
        radius: ['42%', '66%'],
        center: ['50%', '44%'],
        avoidLabelOverlap: true,
        label: { formatter: '{b}\n{c} 人', fontSize: 12 },
        data: list.map((d) => ({ name: d.name, value: d.count })),
      },
    ],
  })
}

function renderStatusChart(list: AdminOverviewItem[]) {
  setStatus({
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    grid: { left: 40, right: 20, top: 24, bottom: 30 },
    xAxis: { type: 'category', data: list.map((d) => d.name), axisLabel: { interval: 0, rotate: 18, fontSize: 12 } },
    yAxis: { type: 'value', minInterval: 1 },
    series: [
      {
        type: 'bar',
        barWidth: '42%',
        itemStyle: { color: '#4f7df0', borderRadius: [6, 6, 0, 0] },
        data: list.map((d) => d.count),
      },
    ],
  })
}

function renderCategoryChart(list: AdminOverviewItem[]) {
  setCategory({
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' }, formatter: '{b}：{c} 个项目' },
    grid: { left: 110, right: 40, top: 16, bottom: 24 },
    xAxis: { type: 'value', minInterval: 1 },
    yAxis: { type: 'category', data: list.map((d) => d.name), axisLabel: { fontSize: 12 } },
    series: [
      {
        type: 'bar',
        barWidth: '58%',
        itemStyle: {
          borderRadius: [0, 6, 6, 0],
          color: {
            type: 'linear', x: 0, y: 0, x2: 1, y2: 0,
            colorStops: [
              { offset: 0, color: '#7aa7ff' },
              { offset: 1, color: '#4f7df0' },
            ],
          },
        },
        data: list.map((d) => d.count),
      },
    ],
  })
}

async function loadOverview() {
  loading.value = true
  try {
    const res = await getAdminOverview()
    overview.value = res
    if (res.roleDistribution.length) renderRoleChart(res.roleDistribution)
    if (res.statusDistribution.length) renderStatusChart(res.statusDistribution)
    if (res.categoryDistribution.length) renderCategoryChart(res.categoryDistribution)
  } catch (e) {
    message.error('平台概览加载失败')
    console.error('[getAdminOverview]', e)
  } finally {
    loading.value = false
  }
}

function goShortcut(path: string) {
  router.push(path)
}

onMounted(loadOverview)
</script>

<template>
  <div class="admin-dashboard">
    <!-- 欢迎横幅 -->
    <section class="welcome-banner">
      <div class="welcome-left">
        <div class="avatar">{{ user.profile?.name?.slice(0, 1) || 'A' }}</div>
        <div class="welcome-text">
          <div class="welcome-title">欢迎回来，{{ user.profile?.name || '管理员' }}</div>
          <div class="welcome-sub">平台账号、角色与基础数据概览</div>
        </div>
      </div>
      <div class="welcome-right">
        <span class="role-tag">当前角色：{{ user.roleName }}</span>
      </div>
    </section>

    <NSpin :show="loading">
      <!-- 汇总卡片 -->
      <section class="panel">
        <div class="panel-head">
          <span class="panel-title">平台数据概览</span>
        </div>
        <div class="cards-grid">
          <div v-for="c in cards" :key="c.label" class="stat-card" :class="`color--${c.color}`">
            <div class="stat-top">
              <span class="stat-label">{{ c.label }}</span>
              <span class="stat-tag">{{ c.tag }}</span>
            </div>
            <div class="stat-value">{{ c.value }}</div>
          </div>
        </div>
      </section>

      <!-- 角色分布 + 项目状态分布 -->
      <section class="panel chart-row">
        <div class="chart-card">
          <div class="chart-title">用户角色分布</div>
          <div v-if="overview?.roleDistribution.length" :ref="setRoleEl" class="chart-box" />
          <NEmpty v-else description="暂无角色数据" class="chart-empty" />
        </div>
        <div class="chart-card">
          <div class="chart-title">项目状态分布（全平台）</div>
          <div v-if="overview?.statusDistribution.length" :ref="setStatusEl" class="chart-box" />
          <NEmpty v-else description="暂无项目数据" class="chart-empty" />
        </div>
      </section>

      <!-- 领域分布 -->
      <section class="panel">
        <div class="panel-head">
          <span class="panel-title">项目领域分布（全平台）</span>
        </div>
        <div v-if="overview?.categoryDistribution.length" :ref="setCategoryEl" class="chart-box category-box" />
        <NEmpty v-else description="暂无领域数据" class="chart-empty" />
      </section>

      <!-- 系统管理快捷入口 -->
      <section class="panel">
        <div class="panel-head">
          <span class="panel-title">系统管理</span>
        </div>
        <div class="shortcut-grid">
          <button v-for="s in shortcuts" :key="s.path" class="shortcut-card" @click="goShortcut(s.path)">
            <div class="shortcut-icon">{{ s.icon }}</div>
            <div class="shortcut-body">
              <div class="shortcut-title">{{ s.title }}</div>
              <div class="shortcut-desc">{{ s.desc }}</div>
            </div>
          </button>
        </div>
      </section>
    </NSpin>
  </div>
</template>

<style scoped>
.admin-dashboard {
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
  background: linear-gradient(135deg, #eef2ff 0%, #f3f0ff 60%, #f0f7ff 100%);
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

/* 汇总卡片 */
.cards-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 14px;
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

.color--blue { background: #eff6ff; border-color: #bfdbfe; }
.color--blue .stat-tag { background: #dbeafe; color: #2563eb; }
.color--blue .stat-value { color: #2563eb; }
.color--green { background: #f0fdf4; border-color: #bbf7d0; }
.color--green .stat-tag { background: #dcfce7; color: #16a34a; }
.color--green .stat-value { color: #16a34a; }
.color--gray { background: #f8fafc; border-color: #e2e8f0; }
.color--gray .stat-tag { background: #f1f5f9; color: #64748b; }
.color--gray .stat-value { color: #64748b; }
.color--purple { background: #f5f3ff; border-color: #ddd6fe; }
.color--purple .stat-tag { background: #ede9fe; color: #7c3aed; }
.color--purple .stat-value { color: #7c3aed; }
.color--orange { background: #fff7ed; border-color: #fed7aa; }
.color--orange .stat-tag { background: #ffedd5; color: #f58a3d; }
.color--orange .stat-value { color: #f58a3d; }
.color--cyan { background: #ecfeff; border-color: #a5f3fc; }
.color--cyan .stat-tag { background: #cffafe; color: #0891b2; }
.color--cyan .stat-value { color: #0891b2; }

/* 图表区 */
.chart-row {
  display: flex;
  gap: 16px;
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
  color: #1f2937;
  margin-bottom: 10px;
}
.chart-box {
  height: 280px;
}
.category-box {
  height: 320px;
}
.chart-empty {
  padding: 48px 0;
}

/* 快捷入口 */
.shortcut-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 14px;
}
.shortcut-card {
  display: flex;
  align-items: center;
  gap: 14px;
  border: 1px solid #eef2f7;
  border-radius: 12px;
  background: #f8fafc;
  padding: 18px 16px;
  cursor: pointer;
  text-align: left;
  transition: border-color 0.15s, background 0.15s, transform 0.15s;
}
.shortcut-card:hover {
  border-color: #7aa7ff;
  background: #fff;
  transform: translateY(-2px);
}
.shortcut-icon {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  background: #eff6ff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 22px;
  flex-shrink: 0;
}
.shortcut-title {
  font-size: 15px;
  font-weight: 600;
  color: #1f2937;
}
.shortcut-desc {
  margin-top: 4px;
  font-size: 12px;
  color: #6b7280;
  line-height: 1.5;
}

@media (max-width: 1100px) {
  .cards-grid,
  .shortcut-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .chart-row {
    flex-direction: column;
  }
}
</style>
