<!-- 项目广场：公开项目卡片墙 + 范围切换 / 多选筛选 / 分页（含每页条数） -->
<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import {
  NButton,
  NInput,
  NInputNumber,
  NSelect,
  NTag,
  NGrid,
  NGi,
  NPagination,
  NSpin,
  NEmpty,
  NSpace,
  NRadioGroup,
  NRadioButton,
} from 'naive-ui'
import { getSquarePage, type ProjectResource, type ProjectPageQuery } from '@/api/project'
import {
  FIELD_CATEGORY_OPTIONS,
  PRACTICE_ENV_OPTIONS,
  PRACTICE_MODE_OPTIONS,
} from '@/constants/project'
import { useUserStore } from '@/stores/user'
import ProjectCard from '@/components/project/ProjectCard.vue'
import { useSquareState, resetSquareState } from './squareState'

const router = useRouter()
const user = useUserStore()

// 是否显示「项目审核」入口（仅院级管理者）
const canAudit = user.role === 'MANAGER'

// 共享状态：从详情返回时恢复上次的筛选与分页
const { filters, page, pageSize } = useSquareState()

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
      pageSize: pageSize.value,
      projectTitle: filters.projectTitle || undefined,
      creatorName: filters.creatorName || undefined,
      scope: filters.scope,
      fieldCategoryList: filters.fieldCategory.length ? filters.fieldCategory : undefined,
      practiceModeList: filters.practiceMode.length ? filters.practiceMode : undefined,
      practiceEnvList: filters.practiceEnv.length ? filters.practiceEnv : undefined,
      hoursMin: filters.hoursMin ?? undefined,
      hoursMax: filters.hoursMax ?? undefined,
      sortBy: filters.sortBy,
    }
    const res = await getSquarePage(params)
    list.value = res.data
    total.value = Number(res.totalNumber)
  } catch (e) {
    errorMsg.value = e instanceof Error ? e.message : '网络异常，请稍后重试'
    console.error('[getSquarePage]', e)
  } finally {
    loading.value = false
  }
}

/** 重新查询：回到第一页 */
function search() {
  page.value = 1
  load()
}

function reset() {
  resetSquareState()
  load()
}

/** 清空领域多选（「全部」） */
function clearCategory() {
  filters.fieldCategory = []
  search()
}

/** 领域标签多选切换 */
function toggleCategory(category: string) {
  const idx = filters.fieldCategory.indexOf(category)
  if (idx >= 0) {
    filters.fieldCategory.splice(idx, 1)
  } else {
    filters.fieldCategory.push(category)
  }
  search()
}

/** 每页条数变化：回到第一页重新查询 */
function onPageSizeChange(size: number) {
  pageSize.value = size
  page.value = 1
  load()
}

function openDetail(project: ProjectResource) {
  router.push(`/project/detail/${project.id}`)
}

onMounted(load)
</script>

<template>
  <div class="square-page">
    <div class="toolbar">
      <!-- 公开范围切换：本校 / 全域 -->
      <NRadioGroup v-model:value="filters.scope" size="small" @update:value="search">
        <NRadioButton value="self">本校公开</NRadioButton>
        <NRadioButton value="global">全域</NRadioButton>
      </NRadioGroup>

      <NInput
        v-model:value="filters.projectTitle"
        placeholder="项目名称"
        clearable
        style="width: 170px"
        @keyup.enter="search"
      />
      <NInput
        v-model:value="filters.creatorName"
        placeholder="创建人名称"
        clearable
        style="width: 160px"
        @keyup.enter="search"
      />
      <span class="hours-label">学时</span>
      <NInputNumber
        v-model:value="filters.hoursMin"
        :min="0"
        placeholder="下限"
        clearable
        style="width: 110px"
        @update:value="search"
      />
      <span class="hours-sep">-</span>
      <NInputNumber
        v-model:value="filters.hoursMax"
        :min="0"
        placeholder="上限"
        clearable
        style="width: 110px"
        @update:value="search"
      />
      <NSelect
        v-model:value="filters.practiceMode"
        multiple
        clearable
        placeholder="项目类型（个人/团队）"
        :options="PRACTICE_MODE_OPTIONS"
        style="width: 190px"
        @update:value="search"
      />
      <NSelect
        v-model:value="filters.practiceEnv"
        multiple
        clearable
        placeholder="实训环境（多选）"
        :options="PRACTICE_ENV_OPTIONS"
        style="width: 190px"
        @update:value="search"
      />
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

      <NButton v-if="canAudit" type="primary" class="audit-entry" @click="router.push('/project/audit')">
        项目审核
      </NButton>
    </div>

    <!-- 应用领域标签多选 -->
    <div class="filter-line">
      <span class="filter-label">应用领域：</span>
      <NTag
        :type="!filters.fieldCategory.length ? 'primary' : 'default'"
        :bordered="false"
        class="category-tag"
        @click="clearCategory()"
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

      <NGrid v-else-if="list.length" :cols="4" :x-gap="16" :y-gap="16">
        <NGi v-for="project in list" :key="project.id">
          <ProjectCard :project="project" @select="openDetail" />
        </NGi>
      </NGrid>

      <NEmpty v-else-if="!loading" description="暂无公开项目" />
    </NSpin>

    <div class="pager">
      <NSpace align="center">
        <NSelect
          :value="pageSize"
          size="small"
          :options="[
            { label: '12 条/页', value: 12 },
            { label: '24 条/页', value: 24 },
            { label: '36 条/页', value: 36 },
          ]"
          style="width: 120px"
          @update:value="onPageSizeChange"
        />
        <NPagination
          v-model:page="page"
          :item-count="total"
          :page-size="pageSize"
          @update:page="load"
        />
      </NSpace>
    </div>
  </div>
</template>

<style scoped>
.square-page {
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
.audit-entry {
  margin-left: auto;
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
.hours-label {
  font-size: 13px;
  color: #6b7280;
}
.hours-sep {
  color: #9ca3af;
}
.category-tag {
  cursor: pointer;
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
