<!-- 个人项目：本人创建的项目列表（三步曲新建流程属综合开发范围，本期占位） -->
<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useMessage, NButton, NInput, NSelect, NGrid, NGi, NSpin, NEmpty, NPagination, NModal, NSpace, NTag } from 'naive-ui'
import {
  getMyProjectPage,
  submitProjectAudit,
  copyProject,
  removeProject,
  type ProjectResource,
  type ProjectPageQuery,
} from '@/api/project'
import { PRACTICE_ENV_OPTIONS, PRACTICE_MODE_OPTIONS, FIELD_CATEGORY_OPTIONS } from '@/constants/project'
import ProjectCard from '@/components/project/ProjectCard.vue'

const router = useRouter()
const message = useMessage()

const filters = reactive({
  projectTitle: '',
  practiceEnv: null as string | null,
  practiceMode: null as string | null,
  fieldCategory: [] as string[],
  sortBy: 'latest' as 'latest' | 'cite',
})
const page = ref(1)
const pageSize = 12
const list = ref<ProjectResource[]>([])
const total = ref(0)
const loading = ref(false)
const errorMsg = ref('')

async function load() {
  loading.value = true
  errorMsg.value = ''
  try {
    const params: ProjectPageQuery = {
      page: page.value,
      pageSize,
      projectTitle: filters.projectTitle || undefined,
      practiceEnv: filters.practiceEnv || undefined,
      practiceMode: filters.practiceMode || undefined,
      fieldCategoryList: filters.fieldCategory.length ? filters.fieldCategory : undefined,
      sortBy: filters.sortBy,
    }
    const res = await getMyProjectPage(params)
    list.value = res.data
    total.value = Number(res.totalNumber)
  } catch (e) {
    errorMsg.value = e instanceof Error ? e.message : '网络异常，请稍后重试'
    console.error('[getMyProjectPage]', e)
  } finally {
    loading.value = false
  }
}

function search() {
  page.value = 1
  load()
}

function reset() {
  filters.projectTitle = ''
  filters.practiceEnv = null
  filters.practiceMode = null
  filters.fieldCategory = []
  filters.sortBy = 'latest'
  page.value = 1
  load()
}

function toggleCategory(category: string) {
  const idx = filters.fieldCategory.indexOf(category)
  if (idx >= 0) filters.fieldCategory.splice(idx, 1)
  else filters.fieldCategory.push(category)
  search()
}

function openDetail(project: ProjectResource) {
  router.push(`/project/detail/${project.id}`)
}

// ===== 删除确认 =====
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
    load()
  } catch (e) {
    message.error((e as Error)?.message || '删除失败')
  } finally {
    deleting.value = false
  }
}

// ===== 提交审核确认 =====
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
    load()
  } catch (e) {
    message.error((e as Error)?.message || '提交审核失败')
  } finally {
    submitting.value = false
  }
}

// ===== 复制项目（填写新项目名称） =====
const copyVisible = ref(false)
const copying = ref(false)
const pendingCopy = ref<ProjectResource | null>(null)
const copyTitle = ref('')

function askCopy(project: ProjectResource) {
  pendingCopy.value = project
  copyTitle.value = `${project.projectTitle}（副本）`
  copyVisible.value = true
}

async function confirmCopy() {
  if (!pendingCopy.value) return
  const title = copyTitle.value.trim()
  if (!title) {
    message.warning('请填写新项目名称')
    return
  }
  copying.value = true
  try {
    await copyProject(pendingCopy.value.id, title)
    message.success('已创建副本')
    copyVisible.value = false
    pendingCopy.value = null
    load()
  } catch (e) {
    message.error((e as Error)?.message || '复制失败')
  } finally {
    copying.value = false
  }
}

async function handleAction(action: string, project: ProjectResource) {
  switch (action) {
    case 'submit':
      askSubmit(project)
      break
    case 'edit':
      router.push(`/project/create?id=${project.id}`)
      break
    case 'copy':
      askCopy(project)
      break
    case 'delete':
      askDelete(project)
      break
  }
}

onMounted(load)
</script>

<template>
  <div class="mine-page">
    <div class="toolbar">
      <NInput v-model:value="filters.projectTitle" placeholder="项目名称" clearable style="width: 180px" @keyup.enter="search" />
      <NSelect v-model:value="filters.practiceEnv" placeholder="实训环境" clearable :options="PRACTICE_ENV_OPTIONS" style="width: 160px" />
      <NSelect v-model:value="filters.practiceMode" placeholder="实训方式" clearable :options="PRACTICE_MODE_OPTIONS" style="width: 160px" />
      <NSelect
        v-model:value="filters.sortBy"
        :options="[
          { label: '最新发布', value: 'latest' },
          { label: '引用最多', value: 'cite' },
        ]"
        style="width: 130px"
        @update:value="search"
      />
      <NButton type="primary" @click="search">查询</NButton>
      <NButton @click="reset">重 置</NButton>
    </div>

    <div class="filter-line">
      <span class="filter-label">应用领域：</span>
      <NTag
        :type="!filters.fieldCategory.length ? 'primary' : 'default'"
        :bordered="false"
        class="category-tag"
        @click="filters.fieldCategory = []; search()"
      >
        全部
      </NTag>
      <NTag
        v-for="cat in FIELD_CATEGORY_OPTIONS"
        :key="cat"
        :type="filters.fieldCategory.includes(cat) ? 'primary' : 'default'"
        :bordered="false"
        class="category-tag"
        @click="toggleCategory(cat)"
      >
        {{ cat }}
      </NTag>
    </div>

    <NSpin :show="loading">
      <div v-if="errorMsg" class="state-block">
        <NEmpty :description="errorMsg" />
        <NButton size="small" @click="load">重试</NButton>
      </div>

      <NGrid v-else :cols="4" :x-gap="16" :y-gap="16">
        <NGi>
          <div class="add-card" @click="router.push('/project/create')">
            <span class="add-icon">+</span>
            <span>新增项目资源</span>
          </div>
        </NGi>
        <NGi v-for="project in list" :key="project.id">
          <ProjectCard :project="project" :show-actions="true" @select="openDetail" @action="handleAction" />
        </NGi>
      </NGrid>

      <NEmpty v-if="!loading && !errorMsg && !list.length" description="还没有创建项目" />
    </NSpin>

    <div class="pager">
      <NPagination v-model:page="page" :item-count="total" :page-size="pageSize" @update:page="load" />
    </div>

    <NModal v-model:show="deleteVisible" title="删除项目" preset="card" style="max-width: 420px">
      <div>确认删除项目「{{ pendingDelete?.projectTitle }}」吗？删除后不可恢复。</div>
      <template #footer>
        <NSpace justify="end">
          <NButton @click="deleteVisible = false">取消</NButton>
          <NButton type="error" :loading="deleting" @click="confirmDelete">确认删除</NButton>
        </NSpace>
      </template>
    </NModal>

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

    <NModal v-model:show="copyVisible" title="复制项目" preset="card" style="max-width: 420px">
      <div class="field">
        <label class="copy-label">新项目名称</label>
        <NInput v-model:value="copyTitle" maxlength="64" show-count placeholder="请输入新项目名称" />
        <p class="copy-tip">将复制源项目的基础信息、涉及课程、项目资料与阶段任务，生成一个建设中的新项目。</p>
      </div>
      <template #footer>
        <NSpace justify="end">
          <NButton @click="copyVisible = false">取消</NButton>
          <NButton type="primary" :loading="copying" @click="confirmCopy">确认复制</NButton>
        </NSpace>
      </template>
    </NModal>
  </div>
</template>

<style scoped>
.mine-page {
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
.filter-line {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 8px;
}
.filter-label {
  font-size: 13px;
  color: #6b7280;
}
.category-tag {
  cursor: pointer;
}
.add-card {
  height: 220px;
  border: 1px dashed #c7d2fe;
  border-radius: 10px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 10px;
  color: #6366f1;
  cursor: pointer;
  transition: background 0.2s;
}
.add-card:hover {
  background: #eef2ff;
}
.add-icon {
  font-size: 28px;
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
.confirm-text {
  font-size: 14px;
  color: #374151;
  line-height: 1.7;
}
.field {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.copy-label {
  font-size: 14px;
  color: #374151;
}
.copy-tip {
  margin: 0;
  font-size: 12px;
  color: #6b7280;
  line-height: 1.6;
}
</style>
