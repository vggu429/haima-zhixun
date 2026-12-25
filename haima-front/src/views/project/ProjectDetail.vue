<!-- 项目简介 / 详情展示页（只读） -->
<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import {
  NButton,
  NTag,
  NSpin,
  NEmpty,
  NDescriptions,
  NDescriptionsItem,
  NAlert,
  NImage,
  NSpace,
} from 'naive-ui'
import { getProjectById, type ProjectResource } from '@/api/project'
import {
  PROJECT_STATUS_TEXT,
  PROJECT_STATUS_TYPE,
  PRACTICE_MODE_TEXT,
  PRACTICE_ENV_TEXT,
  PUBLIC_SCOPE_TEXT,
  PHASE_STATUS_TEXT,
  PHASE_STATUS_TYPE,
  isUploadedCover,
  resolveCoverBackground,
} from '@/constants/project'

const route = useRoute()
const router = useRouter()

const id = computed(() => String(route.params.id ?? ''))
const detail = ref<ProjectResource | null>(null)
const loading = ref(false)
const errorMsg = ref('')

const statusText = computed(() =>
  detail.value?.projectStatus
    ? PROJECT_STATUS_TEXT[detail.value.projectStatus as keyof typeof PROJECT_STATUS_TEXT] ?? detail.value.projectStatus
    : '',
)

// 已公开项目的分发范围文案（ALL 全域 / SCHOOL 本校）
const scopeText = computed(() =>
  detail.value?.projectStatus === 'APPROVED' && detail.value.publicScope
    ? PUBLIC_SCOPE_TEXT[detail.value.publicScope] ?? ''
    : '',
)

const statusType = computed(() =>
  detail.value?.projectStatus
    ? PROJECT_STATUS_TYPE[detail.value.projectStatus as keyof typeof PROJECT_STATUS_TYPE] ?? 'default'
    : 'default',
)

// 技术标签：后端逗号分隔，前端拆成 chips
const techTagList = computed(() =>
  (detail.value?.techTags ?? '')
    .split(',')
    .map((t) => t.trim())
    .filter(Boolean),
)

// 涉及课程：优先 courses 列表，兜底 courseSummary 冗余字段
const courseList = computed(() => {
  const courses = detail.value?.courses ?? []
  if (courses.length) return courses.map((c) => c.courseName || c.courseCode || c.id)
  return (detail.value?.courseSummary ?? '')
    .split(',')
    .map((t) => t.trim())
    .filter(Boolean)
})

// 阶段任务树（后端返回，两层：阶段 → 子任务）
const phaseList = computed(() => detail.value?.phases ?? [])

// 项目资料（封面 / 说明视频 / 独立附件）
const fileList = computed(() => detail.value?.files ?? [])

function openFile(url?: string) {
  if (url) window.open(url, '_blank')
}

function phaseStatusText(status?: string) {
  return PHASE_STATUS_TEXT[status ?? ''] ?? status ?? '—'
}

function phaseTagType(status?: string) {
  return PHASE_STATUS_TYPE[status ?? ''] ?? 'default'
}

async function load() {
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

onMounted(load)
</script>

<template>
  <NSpin :show="loading">
    <div v-if="errorMsg" class="state-block">
      <NEmpty :description="errorMsg" />
      <NSpace>
        <NButton size="small" @click="router.back()">返回</NButton>
        <NButton size="small" type="primary" @click="load">重试</NButton>
      </NSpace>
    </div>

    <div v-else-if="detail" class="detail-page">
      <div class="head">
        <NButton size="small" @click="router.back()">← 返回广场</NButton>
        <NSpace align="center">
          <span class="title">{{ detail.projectTitle }}</span>
          <NTag v-if="statusText" :type="statusType" size="small">{{ statusText }}</NTag>
          <NTag v-if="scopeText" :type="detail.publicScope === 'ALL' ? 'success' : 'default'" size="small">{{ scopeText }}</NTag>
        </NSpace>
      </div>

      <NAlert
        v-if="detail.projectStatus === 'REJECT' && detail.auditRemark"
        type="error"
        title="审核不通过原因"
        style="margin-bottom: 16px"
      >
        {{ detail.auditRemark }}
      </NAlert>

      <div class="content">
        <div class="cover" :style="{ background: resolveCoverBackground(detail.coverImage, detail.id || detail.projectTitle) }">
          <NImage
            v-if="isUploadedCover(detail.coverImage)"
            :src="detail.coverImage"
            class="cover-img"
            object-fit="cover"
          />
        </div>

        <NDescriptions bordered :column="2" label-placement="left">
          <NDescriptionsItem label="应用领域">{{ detail.fieldCategory ?? '—' }}</NDescriptionsItem>
          <NDescriptionsItem label="实训方式">
            {{ PRACTICE_MODE_TEXT[detail.practiceMode ?? ''] ?? '—' }}
          </NDescriptionsItem>
          <NDescriptionsItem label="实训环境">
            {{ PRACTICE_ENV_TEXT[detail.practiceEnv ?? ''] ?? '—' }}
          </NDescriptionsItem>
          <NDescriptionsItem label="推荐学时">{{ detail.practiceHours ?? '—' }}</NDescriptionsItem>
          <NDescriptionsItem label="教学团队">{{ detail.teamName ?? '—' }}</NDescriptionsItem>
          <NDescriptionsItem label="创建人">{{ detail.creatorName ?? '—' }}</NDescriptionsItem>
          <NDescriptionsItem label="提交次数">{{ detail.submitTimes ?? 0 }}</NDescriptionsItem>
          <NDescriptionsItem label="创建时间">{{ detail.createdDate ?? '—' }}</NDescriptionsItem>
        </NDescriptions>

        <div class="section">
          <h3>项目简介</h3>
          <p class="intro">{{ detail.projectIntro || '暂无简介' }}</p>
        </div>

        <div class="section">
          <h3>技术标签</h3>
          <NSpace>
            <NTag v-for="tag in techTagList" :key="tag" type="info" :bordered="false">{{ tag }}</NTag>
            <span v-if="!techTagList.length" class="muted">暂无标签</span>
          </NSpace>
        </div>

        <div class="section">
          <h3>涉及课程</h3>
          <NSpace>
            <NTag v-for="course in courseList" :key="course">{{ course }}</NTag>
            <span v-if="!courseList.length" class="muted">暂无关联课程</span>
          </NSpace>
        </div>

        <div class="section">
          <h3>项目资料</h3>
          <div v-if="fileList.length" class="file-list">
            <NImage
              v-for="file in fileList.filter((f) => f.fileType === 'IMAGE')"
              :key="file.id"
              :src="file.fileUrl"
              class="file-cover"
              object-fit="cover"
            />
            <NSpace v-for="file in fileList.filter((f) => f.fileType !== 'IMAGE')" :key="file.id" align="center">
              <NButton size="small" @click="openFile(file.fileUrl)">{{ file.fileName }}</NButton>
              <span class="muted">{{ file.fileType === 'VIDEO' ? '说明视频' : '附件' }}</span>
            </NSpace>
          </div>
          <NEmpty v-else description="暂未上传项目资料" />
        </div>

        <div class="section">
          <h3>阶段任务</h3>
          <div v-if="phaseList.length" class="phase-list">
            <div v-for="phase in phaseList" :key="phase.id" class="phase">
              <div class="phase-head">
                <span class="phase-name">{{ phase.name }}</span>
                <NTag size="small" :type="phaseTagType(phase.status)">{{ phaseStatusText(phase.status) }}</NTag>
              </div>
              <div v-for="child in phase.children ?? []" :key="child.id" class="phase-child">
                <span class="dot" />{{ child.name }}
              </div>
            </div>
          </div>
          <NEmpty v-else description="暂未设置阶段任务" />
        </div>
      </div>
    </div>
  </NSpin>
</template>

<style scoped>
.detail-page {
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
.content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}
.cover {
  min-height: 160px;
  max-height: 260px;
  border-radius: 8px;
  overflow: hidden;
}
.cover-img {
  width: 100%;
  height: 100%;
}
.section h3 {
  margin: 0 0 10px;
  font-size: 15px;
  color: #374151;
}
.intro {
  color: #4b5563;
  line-height: 1.7;
  white-space: pre-wrap;
}
.muted {
  color: #9ca3af;
  font-size: 13px;
}
.file-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.file-cover {
  max-width: 320px;
  border-radius: 8px;
}
.phase-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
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
.phase-child {
  display: flex;
  align-items: center;
  gap: 8px;
  padding-left: 18px;
  font-size: 13px;
  color: #4b5563;
}
.dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #94a3b8;
}
.state-block {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  padding: 40px 0;
}
</style>
