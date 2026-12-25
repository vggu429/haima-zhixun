<!-- 待审核列表（院级管理者视角） -->
<script setup lang="ts">
import { h, onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import {
  NButton,
  NInput,
  NDataTable,
  NSpin,
  NEmpty,
  NSpace,
  NTag,
  NModal,
  NRadioGroup,
  NRadioButton,
  useMessage,
  type DataTableColumns,
} from 'naive-ui'
import {
  getAuditPage,
  getAuditLogPage,
  disableProject,
  enableProject,
  type ProjectResource,
  type ProjectPageQuery,
  type AuditLogItem,
} from '@/api/project'
import { PRACTICE_MODE_TEXT, PRACTICE_ENV_TEXT, AUDIT_RESULT_TEXT, PROJECT_STATUS_TEXT, PROJECT_STATUS_TYPE, PROJECT_STATUS } from '@/constants/project'

const router = useRouter()
const message = useMessage()

const filters = reactive({ projectTitle: '', creatorName: '' })
const activeStatus = ref<'' | string>('')
const page = ref(1)
const pageSize = 10
const list = ref<ProjectResource[]>([])
const total = ref(0)
const loading = ref(false)
const errorMsg = ref('')

const statusTabs = [
  { label: '全部', value: '' },
  { label: '全域公开', value: 'GLOBAL' },
  { label: '本校公开', value: PROJECT_STATUS.APPROVED },
  { label: '待审核', value: PROJECT_STATUS.REVIEW },
  { label: '审核不通过', value: PROJECT_STATUS.REJECT },
  { label: '禁用', value: 'DISABLED' },
]

// ===== 审核记录弹窗 =====
const historyVisible = ref(false)
const historyLoading = ref(false)
const historyList = ref<AuditLogItem[]>([])
const currentProject = ref<ProjectResource | null>(null)

function historyStatus(log: AuditLogItem) {
  if (log.auditResult === 'APPROVED') {
    return { text: AUDIT_RESULT_TEXT[log.auditResult] ?? '审核通过', type: 'success' as const }
  }
  if (log.auditResult === 'REJECTED') {
    return { text: AUDIT_RESULT_TEXT[log.auditResult] ?? '审核不通过', type: 'error' as const }
  }
  return { text: '发起审核', type: 'default' as const }
}

function historyOperator(log: AuditLogItem) {
  return log.operatorName?.trim() || currentProject.value?.creatorName || '—'
}

async function openHistory(row: ProjectResource) {
  currentProject.value = row
  historyVisible.value = true
  historyLoading.value = true
  historyList.value = []
  try {
    const res = await getAuditLogPage({ projectId: row.id, page: 1, pageSize: 50 })
    historyList.value = res.data
  } catch (e) {
    console.error('[getAuditLogPage]', e)
  } finally {
    historyLoading.value = false
  }
}

// ===== 禁用 / 恢复启用 =====
const visibleBusy = ref(false)

async function handleVisible(row: ProjectResource, disable: boolean) {
  visibleBusy.value = true
  try {
    if (disable) {
      await disableProject(row.id)
      message.success('项目已禁用，不再展示在项目广场')
    } else {
      await enableProject(row.id)
      message.success('项目已恢复为本校公开')
    }
    load()
  } catch (e) {
    message.error((e as Error)?.message || '操作失败')
  } finally {
    visibleBusy.value = false
  }
}

const historyColumns: DataTableColumns<AuditLogItem> = [
  { title: '审核人', key: 'operatorName', width: 160, render: (row) => historyOperator(row) },
  { title: '审核时间', key: 'createdDate', width: 180, render: (row) => row.createdDate ?? '—' },
  {
    title: '状态',
    key: 'auditResult',
    width: 120,
    render: (row) => {
      const s = historyStatus(row)
      return h(NTag, { type: s.type, size: 'small' }, { default: () => s.text })
    },
  },
  { title: '审核意见', key: 'auditComment', ellipsis: { tooltip: true }, render: (row) => row.auditComment || '—' },
]

const columns: DataTableColumns<ProjectResource> = [
  { title: '项目名称', key: 'projectTitle', ellipsis: { tooltip: true } },
  { title: '应用领域', key: 'fieldCategory', render: (row) => row.fieldCategory ?? '—' },
  {
    title: '实训方式',
    key: 'practiceMode',
    render: (row) => PRACTICE_MODE_TEXT[row.practiceMode ?? ''] ?? '—',
  },
  {
    title: '实训环境',
    key: 'practiceEnv',
    render: (row) => PRACTICE_ENV_TEXT[row.practiceEnv ?? ''] ?? '—',
  },
  { title: '推荐学时', key: 'practiceHours', width: 90, render: (row) => row.practiceHours ?? '—' },
  { title: '引用次数', key: 'citeCount', width: 90, render: (row) => row.citeCount ?? 0 },
  { title: '提交次数', key: 'submitTimes', width: 90 },
  { title: '创建人', key: 'creatorName', width: 120 },
  { title: '创建时间', key: 'createdDate', width: 180 },
  {
    title: '状态',
    key: 'projectStatus',
    width: 110,
    render: (row) => {
      const status = row.projectStatus ?? ''
      const type = PROJECT_STATUS_TYPE[status as keyof typeof PROJECT_STATUS_TYPE] ?? 'default'
      return h(NTag, { type, size: 'small' }, { default: () => PROJECT_STATUS_TEXT[status as keyof typeof PROJECT_STATUS_TEXT] ?? '—' })
    },
  },
  {
    title: '操作',
    key: 'actions',
    width: 230,
    render: (row) =>
      h(NSpace, { size: 8 }, {
        default: () => {
          const btns = []
          if (row.projectStatus === PROJECT_STATUS.REVIEW) {
            btns.push(
              h(
                NButton,
                { size: 'small', type: 'primary', onClick: () => router.push(`/project/audit/${row.id}`) },
                { default: () => '去审核' },
              ),
            )
          }
          if (row.projectStatus === PROJECT_STATUS.APPROVED) {
            btns.push(
              h(
                NButton,
                { size: 'small', link: true, type: 'error', disabled: visibleBusy.value, onClick: () => handleVisible(row, true) },
                { default: () => '禁用' },
              ),
            )
          }
          if (row.projectStatus === PROJECT_STATUS.DISABLED) {
            btns.push(
              h(
                NButton,
                { size: 'small', link: true, type: 'success', disabled: visibleBusy.value, onClick: () => handleVisible(row, false) },
                { default: () => '启用' },
              ),
            )
          }
          btns.push(
            h(
              NButton,
              { link: true, size: 'small', type: 'primary', onClick: () => openHistory(row) },
              { default: () => '审核记录' },
            ),
          )
          return btns
        },
      }),
  },
]

async function load() {
  loading.value = true
  errorMsg.value = ''
  try {
    // 页签映射：GLOBAL 复用已公开状态并按全域范围查询；DISABLED 为预留，后端禁用状态接口就绪后接入
    const statusMap: Record<string, string> = { GLOBAL: PROJECT_STATUS.APPROVED }
    const params: ProjectPageQuery = {
      page: page.value,
      pageSize,
      projectTitle: filters.projectTitle || undefined,
      creatorName: filters.creatorName || undefined,
      projectStatus: statusMap[activeStatus.value] ?? (activeStatus.value || undefined),
      scope: activeStatus.value === 'GLOBAL' ? 'global' : undefined,
    }
    const res = await getAuditPage(params)
    list.value = res.data
    total.value = Number(res.totalNumber)
  } catch (e) {
    errorMsg.value = e instanceof Error ? e.message : '网络异常，请稍后重试'
    console.error('[getAuditPage]', e)
  } finally {
    loading.value = false
  }
}

function search() {
  page.value = 1
  load()
}

function switchStatus(value: string) {
  activeStatus.value = value
  page.value = 1
  load()
}

function reset() {
  filters.projectTitle = ''
  filters.creatorName = ''
  activeStatus.value = ''
  page.value = 1
  load()
}

function prevPage() {
  if (page.value > 1) {
    page.value--
    load()
  }
}

function nextPage() {
  if (page.value * pageSize < total.value) {
    page.value++
    load()
  }
}

onMounted(load)
</script>

<template>
  <div class="audit-list">
    <div class="toolbar">
      <NInput
        v-model:value="filters.projectTitle"
        placeholder="项目名称"
        clearable
        style="width: 180px"
        @keyup.enter="search"
      />
      <NInput
        v-model:value="filters.creatorName"
        placeholder="创建人名称"
        clearable
        style="width: 180px"
        @keyup.enter="search"
      />
      <NButton type="primary" @click="search">查询</NButton>
      <NButton @click="reset">重 置</NButton>
    </div>

    <div class="status-tabs">
      <NRadioGroup v-model:value="activeStatus" type="button" size="small" @update:value="switchStatus">
        <NRadioButton v-for="tab in statusTabs" :key="tab.value" :value="tab.value">
          {{ tab.label }}
        </NRadioButton>
      </NRadioGroup>
    </div>

    <NSpin :show="loading">
      <div v-if="errorMsg" class="state-block">
        <NEmpty :description="errorMsg" />
        <NButton size="small" @click="load">重试</NButton>
      </div>

      <NDataTable
        v-else
        :columns="columns"
        :data="list"
        :row-key="(row) => row.id"
        :bordered="false"
      />

      <NEmpty v-if="!loading && !errorMsg && !list.length" description="暂无项目" />
    </NSpin>

    <div class="pager">
      <NSpace justify="end">
        <NTag size="small">共 {{ total }} 条</NTag>
        <NButton size="small" :disabled="page <= 1" @click="prevPage">上一页</NButton>
        <NButton size="small" :disabled="page * pageSize >= total" @click="nextPage">下一页</NButton>
      </NSpace>
    </div>

    <NModal
      v-model:show="historyVisible"
      :title="`审核历史${currentProject?.projectTitle ? ' - ' + currentProject.projectTitle : ''}`"
      preset="card"
      style="max-width: 760px"
    >
      <NSpin :show="historyLoading">
        <NDataTable
          :columns="historyColumns"
          :data="historyList"
          :row-key="(row) => row.id"
          :bordered="false"
        />
        <NEmpty v-if="!historyLoading && !historyList.length" description="暂无审核记录" />
      </NSpin>
      <template #footer>
        <NSpace justify="end">
          <NButton @click="historyVisible = false">关闭</NButton>
        </NSpace>
      </template>
    </NModal>
  </div>
</template>

<style scoped>
.audit-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}
.toolbar {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px;
}
.status-tabs {
  display: flex;
  gap: 8px;
}
.state-block {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  padding: 40px 0;
}
.pager {
  display: flex;
  justify-content: flex-end;
}
</style>
