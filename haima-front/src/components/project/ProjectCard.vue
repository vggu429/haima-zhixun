<!-- 项目卡片：项目广场 / 个人项目列表复用 -->
<script setup lang="ts">
import { computed } from 'vue'
import {
  PROJECT_STATUS_TEXT,
  PROJECT_STATUS_TYPE,
  PRACTICE_MODE_TEXT,
  PRACTICE_ENV_TEXT,
  PUBLIC_SCOPE_TEXT,
  isUploadedCover,
  resolveCoverBackground,
} from '@/constants/project'
import type { ProjectResource } from '@/types/project'

const props = withDefaults(
  defineProps<{
    project: ProjectResource
    showStatus?: boolean
    /** 是否展示右下角更多操作菜单（个人项目列表） */
    showActions?: boolean
  }>(),
  { showStatus: true, showActions: false },
)

const emit = defineEmits<{
  (e: 'select', project: ProjectResource): void
  (e: 'action', action: string, project: ProjectResource): void
}>()

const coverStyle = computed(() => {
  if (isUploadedCover(props.project.coverImage)) return {}
  const seed = props.project.id || props.project.projectTitle || ''
  return { background: resolveCoverBackground(props.project.coverImage, seed) }
})

const statusText = computed(() =>
  props.project.projectStatus ? PROJECT_STATUS_TEXT[props.project.projectStatus as keyof typeof PROJECT_STATUS_TEXT] ?? props.project.projectStatus : '',
)

const statusType = computed(() =>
  props.project.projectStatus
    ? PROJECT_STATUS_TYPE[props.project.projectStatus as keyof typeof PROJECT_STATUS_TYPE] ?? 'default'
    : 'default',
)

// 状态徽章实心配色类名，避免浅底标签压在封面图上看不清
const statusClass = computed(() => `status-${props.project.projectStatus?.toLowerCase() || 'default'}`)

const modeText = computed(() => PRACTICE_MODE_TEXT[props.project.practiceMode ?? ''] ?? '—')
const envText = computed(() => PRACTICE_ENV_TEXT[props.project.practiceEnv ?? ''] ?? '—')
// 仅审核通过（已公开）的项目展示分发范围，建设中/审核中不展示“公开”标签
const scopeText = computed(() =>
  props.project.projectStatus === 'APPROVED' && props.project.publicScope
    ? PUBLIC_SCOPE_TEXT[props.project.publicScope] ?? ''
    : '',
)

const actionOptions = [
  { label: '提交审核', key: 'submit' },
  { label: '编辑', key: 'edit' },
  { label: '复制', key: 'copy' },
  { label: '删除', key: 'delete', danger: true },
]

function onClick() {
  emit('select', props.project)
}

function onAction(key: string) {
  emit('action', key, props.project)
}
</script>

<template>
  <n-card class="project-card" :bordered="false" @click="onClick">
    <div class="cover" :style="coverStyle">
      <n-image v-if="isUploadedCover(project.coverImage)" :src="project.coverImage" object-fit="cover" class="cover-img" />
      <n-tag v-if="showStatus && statusText" :class="['status-tag', statusClass]" :type="statusType" size="small" :bordered="false">
        {{ statusText }}
      </n-tag>
    </div>

    <div class="body">
      <div class="title" :title="project.projectTitle">{{ project.projectTitle }}</div>

      <div class="row">
        <n-tag v-if="project.fieldCategory" size="small" :bordered="false" type="info">
          {{ project.fieldCategory }}
        </n-tag>
        <n-tag
          v-if="scopeText"
          size="small"
          :bordered="false"
          :type="project.publicScope === 'ALL' ? 'success' : 'default'"
        >
          {{ scopeText }}
        </n-tag>
        <span class="meta">推荐学时：{{ project.practiceHours ?? '—' }}</span>
      </div>

      <div class="row">
        <span class="meta">实训方式：{{ modeText }}</span>
        <span class="meta">引用次数：{{ project.citeCount ?? 0 }}</span>
      </div>

      <div class="row">
        <span class="meta">创建人：{{ project.creatorName ?? '—' }}</span>
        <span class="meta">实训环境：{{ envText }}</span>
      </div>

      <div class="row">
        <span class="meta time">{{ project.createdDate ?? '—' }}</span>
        <span class="row-right">
          <n-dropdown v-if="showActions" :options="actionOptions" trigger="click" @select="onAction">
            <n-button text size="tiny" class="more-btn" @click.stop>···</n-button>
          </n-dropdown>
        </span>
      </div>
    </div>
  </n-card>
</template>

<style scoped>
.project-card {
  cursor: pointer;
  transition: box-shadow 0.2s, transform 0.2s;
}
.project-card:hover {
  box-shadow: 0 6px 18px rgba(37, 99, 235, 0.14);
  transform: translateY(-2px);
}
.cover {
  position: relative;
  height: 150px;
  border-radius: 8px;
  overflow: hidden;
  margin-bottom: 12px;
}
.cover-img {
  width: 100%;
  height: 100%;
}
.status-tag {
  position: absolute;
  top: 10px;
  left: 10px;
  z-index: 2;
  border: none;
  border-radius: 8px;
  padding: 3px 10px;
  font-weight: 600;
  font-size: 12px;
  color: #fff !important;
  box-shadow: 0 2px 6px rgba(15, 23, 42, 0.32);
}
.status-tag :deep(.n-tag__content) {
  color: #fff;
}
.status-draft {
  background: #64748b !important;
}
.status-review {
  background: #f59e0b !important;
}
.status-reject {
  background: #ef4444 !important;
}
.status-approved {
  background: #16a34a !important;
}
.status-disabled {
  background: #4b5563 !important;
}
.body {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2937;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
  font-size: 13px;
  color: #6b7280;
}
.row-right {
  display: flex;
  align-items: center;
  gap: 6px;
}
.meta {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.time {
  color: #9ca3af;
}
.more-btn {
  color: #9ca3af;
  padding: 0 4px;
}
</style>
