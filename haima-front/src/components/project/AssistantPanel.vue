<!-- 新建项目页右侧内嵌的 AI 项目助手面板（可由父级折叠） -->
<script setup lang="ts">
import { nextTick, onMounted, ref, watch } from 'vue'
import { NInput, NButton, NIcon, NSpin, useMessage } from 'naive-ui'
import { sendAssistantMessage, parseAssistantDoc, type AssistantFill } from '@/api/assistant'

interface DocMeta {
  name: string
  ext: string
  size: number
  text?: string
  fileId?: string
}

interface ChatMessage {
  id: number
  role: 'user' | 'assistant'
  content: string
  doc?: DocMeta | null
}

const props = defineProps<{ scene?: string }>()

const emit = defineEmits<{ (e: 'fill', fill: AssistantFill): void }>()

const message = useMessage()

// ===== 会话消息（欢迎语沿用设计稿；回复由后端 /api/assistant/chat 下发） =====
const messages = ref<ChatMessage[]>([
  {
    id: 1,
    role: 'assistant',
    content: '欢迎使用实训项目助手！创建新项目需要 3 步完成。让我们开始第 1 步 -- 了解您的项目概况~',
  },
])

// 各步骤场景的开场白引导：进入 / 切换到该步骤时由助手自动推送
const SCENE_GUIDE: Record<string, string> = {
  BASIC:
    "您想创建什么类型的实训项目呢？可以直接描述项目内容（例如：'开发一个智能垃圾分类小程序'），或者上传项目描述文件（支持.pdf/.docx/.xlsx/.txt格式）让我自动解析。",
  FILE:
    '接下来到第 2 步 - 需要准备项目资料啦～\n根据您的项目类型，建议上传以下文件（资料越丰富越有利于其他人了解你的项目哦）：\n教学大纲\n实训课题资料\n项目说明书\n请依次上传您的资料，上传完成后我们继续下一步～',
  PHASE:
    '接下来到第 3 步 - 拆分阶段与任务啦～\n我会根据项目内容把实训过程拆成若干阶段，每个阶段列出任务、角色与能力要求；您也可以在左侧阶段树手动增删调整。',
}

const input = ref('')
const sending = ref(false)
/** 文档解析中：期间锁定发送，避免解析文本 / 文件 ID 为空时把消息提前发出 */
const parsingDoc = ref(false)
let seq = 1
/** 已推送过引导的场景，避免同一步骤重复推送开场白 */
let guidedScene = ''

/** 按当前步骤场景推送一条开场白引导 */
function pushSceneGuide() {
  const scene = props.scene || 'BASIC'
  if (guidedScene === scene) return
  guidedScene = scene
  const guide = SCENE_GUIDE[scene]
  if (guide) {
    messages.value.push({ id: ++seq, role: 'assistant', content: guide })
  }
}
onMounted(pushSceneGuide)
watch(() => props.scene, pushSceneGuide)

const listEl = ref<HTMLElement | null>(null)
const fileInput = ref<HTMLInputElement | null>(null)
/** 待发送的文档：先挂在输入框上方预览，点击发送后才进入消息流 */
const pendingDoc = ref<DocMeta | null>(null)
/** 智能体给出、等待用户确认后再回填表单的候选结构化建议 */
const pendingFill = ref<AssistantFill | null>(null)
/** 会话期间累计的结构化建议：多轮局部修改时非空字段覆盖，空缺沿用上一轮，避免被清空 */
const currentFill = ref<AssistantFill | null>(null)
/** 会话期间最近一次上传的文档文本 / 文件 ID，后续轮次继续带上，避免第二轮丢失文档上下文 */
const lastDoc = ref<{ text?: string; fileId?: string } | null>(null)

/** 合并两轮候选：next 中非空字段覆盖 base，其余沿用 base */
function mergeFill(base: AssistantFill | null, next?: AssistantFill | null): AssistantFill | null {
  if (!next) return base
  const merged: AssistantFill = { ...(base || {}) }
  ;(Object.keys(next) as (keyof AssistantFill)[]).forEach((k) => {
    const v = next[k]
    if (v !== undefined && v !== null && (typeof v !== 'string' || v.trim() !== '')) {
      ;(merged as Record<string, unknown>)[k] = v
    }
  })
  return merged
}

/** 格式化文件大小 */
function formatSize(bytes: number): string {
  if (!bytes && bytes !== 0) return ''
  if (bytes < 1024) return `${bytes} B`
  if (bytes < 1024 * 1024) return `${(bytes / 1024).toFixed(1)} KB`
  return `${(bytes / 1024 / 1024).toFixed(2)} MB`
}

/** 判断候选建议中是否存在可回填到表单的字段 */
function hasFill(fill?: AssistantFill | null): boolean {
  if (!fill) return false
  return !!(
    fill.projectTitle || fill.projectIntro || fill.fieldCategory || fill.practiceMode ||
    fill.practiceHours || fill.techTags || fill.courseSummary || fill.practiceEnv ||
    fill.teamName || fill.fileDescription || (fill.phases && fill.phases.length)
  )
}

/** 识别用户的确认话术：确认无误后才把候选填入表单 */
function isConfirm(text: string): boolean {
  const t = text.trim()
  if (!t) return false
  if (/^(确认|无误|可以了|没问题|同意|就用这个|就按这个|提交|填写)$/.test(t)) return true
  return /确认/.test(t) && /(使用|填写|信息|无误|这个|内容)/.test(t)
}

async function scrollToBottom() {
  await nextTick()
  if (listEl.value) listEl.value.scrollTop = listEl.value.scrollHeight
}

watch(messages, scrollToBottom, { deep: true })
onMounted(scrollToBottom)

function clearPendingDoc() {
  pendingDoc.value = null
}

async function send() {
  const content = input.value.trim()
  const draft = pendingDoc.value
  if ((!content && !draft) || sending.value || parsingDoc.value) return

  // 确认话术：把上一轮待确认的候选建议回填表单，不再请求智能体
  const candidate = currentFill.value
  if (content && isConfirm(content) && candidate) {
    emit('fill', candidate)
    pendingFill.value = null
    currentFill.value = null
    messages.value.push({
      id: ++seq,
      role: 'assistant',
      content: '已按你确认的信息填入左侧表单，可继续手动微调；需要修改哪一项直接告诉我。',
    })
    input.value = ''
    clearPendingDoc()
    return
  }

  sending.value = true
  // 文档以卡片消息进入消息流，而不是一段文字
  messages.value.push({
    id: ++seq,
    role: 'user',
    content,
    doc: draft ? { name: draft.name, ext: draft.ext, size: draft.size } : null,
  })
  // 本次带了新附件就更新会话文档；后续轮次继续复用，避免第二轮丢失文档上下文
  if (draft) {
    lastDoc.value = { text: draft.text, fileId: draft.fileId }
  }
  input.value = ''

  try {
    const res = await sendAssistantMessage({
      message: content,
      docText: draft?.text || lastDoc.value?.text || undefined,
      difyFileId: draft?.fileId || lastDoc.value?.fileId || undefined,
      scene: props.scene || 'BASIC',
      prevFill: currentFill.value || undefined,
    })
    messages.value.push({
      id: ++seq,
      role: 'assistant',
      content: res.reply || '抱歉，暂时没有获取到回复，请换个说法再试。',
    })
    // 候选建议与累计结果合并：本轮非空字段覆盖，空缺沿用上一轮，再暂存等待确认
    if (res.fill) {
      currentFill.value = mergeFill(currentFill.value, res.fill)
    }
    if (hasFill(currentFill.value)) {
      pendingFill.value = currentFill.value
      messages.value.push({
        id: ++seq,
        role: 'assistant',
        content: '请核对以上信息：确认无误后回复「确认使用此内容填写信息」，我再填入左侧表单；需要调整哪一项直接告诉我。',
      })
    } else {
      pendingFill.value = null
    }
  } catch (e) {
    // 接口不可用时本地兜底，保证会话链路不中断；超时/慢响应与真故障分别提示
    const err = e as { code?: string; message?: string }
    const aborted = err?.code === 'ECONNABORTED' || /timeout|超时/i.test(err?.message || '')
    messages.value.push({
      id: ++seq,
      role: 'assistant',
      content: aborted
        ? '智能体正在解析较大的文档，响应较慢，请稍候重新发送，或先补充简短的项目描述。'
        : 'AI 助手暂不可用，你可以先在左侧表单填写项目信息，稍后再试。',
    })
    console.error('[sendAssistantMessage]', e)
  } finally {
    sending.value = false
    clearPendingDoc()
  }
}

function pickFile() {
  fileInput.value?.click()
}

/** 把选中的文件挂为待发送附件；后端解析文本并上传 Dify 文件库，回传 fileId 供聊天走 files 通道 */
async function onFileChange(e: Event) {
  const inputEl = e.target as HTMLInputElement
  const picked = inputEl.files?.[0]
  inputEl.value = ''
  if (!picked) return

  const ext = picked.name.split('.').pop()?.toLowerCase() || ''
  pendingDoc.value = { name: picked.name, ext, size: picked.size, text: '', fileId: '' }

  if (ext === 'docx' || ext === 'xlsx' || ext === 'pdf' || ext === 'txt') {
    parsingDoc.value = true
    try {
      const res = await parseAssistantDoc(picked)
      if (pendingDoc.value) {
        pendingDoc.value.text = res.docText || ''
        pendingDoc.value.fileId = res.difyFileId || ''
      }
      if (!res.docText) message.warning('未能解析出有效文本，可在消息中补充项目描述')
    } catch (err) {
      console.error('[parseAssistantDoc]', err)
      message.error('文档解析失败，请换 txt 格式或补充文字描述')
      clearPendingDoc()
    } finally {
      parsingDoc.value = false
    }
    return
  }

  message.info(`格式 .${ext} 暂不支持自动解析，可先在消息中补充项目描述`)
}
</script>

<template>
  <aside class="assistant-panel">
    <!-- 头部标题 -->
    <header class="panel-head">
      <NIcon size="22" class="head-icon">
        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <rect x="4" y="8" width="16" height="11" rx="3" />
          <circle cx="9" cy="13.5" r="1.2" fill="currentColor" />
          <circle cx="15" cy="13.5" r="1.2" fill="currentColor" />
          <path d="M12 8V4M9 4h6" />
        </svg>
      </NIcon>
      <span class="head-title">AI 项目助手</span>
    </header>

    <!-- 欢迎气泡 + 头像 -->
    <div class="welcome-row">
      <div class="welcome-bubble">
        <p class="welcome-main">你好，我是你的AI项目助手</p>
        <p class="welcome-sub">帮你快速创建实训项目</p>
      </div>
      <div class="welcome-avatar">
        <span class="welcome-avatar-text">AI</span>
      </div>
    </div>

    <!-- 消息流 -->
    <div ref="listEl" class="msg-list">
      <div v-for="msg in messages" :key="msg.id" class="msg-row" :class="msg.role">
        <div v-if="msg.role === 'assistant'" class="avatar assistant">AI</div>
        <div class="bubble">
          <div v-if="msg.doc" class="doc-card">
            <div class="doc-icon" :data-ext="msg.doc.ext">{{ msg.doc.ext.slice(0, 4).toUpperCase() }}</div>
            <div class="doc-meta">
              <p class="doc-name">{{ msg.doc.name }}</p>
              <p class="doc-sub">{{ msg.doc.ext.toUpperCase() }} · {{ formatSize(msg.doc.size) }}</p>
            </div>
          </div>
          <div v-if="msg.content" class="bubble-text">{{ msg.content }}</div>
        </div>
      </div>
      <NSpin v-if="sending" size="small" class="typing" />
    </div>

    <!-- 底部输入 -->
    <footer class="input-bar">
      <div v-if="pendingDoc" class="draft-doc">
        <div class="doc-card draft">
          <div class="doc-icon" :data-ext="pendingDoc.ext">{{ pendingDoc.ext.slice(0, 4).toUpperCase() }}</div>
          <div class="doc-meta">
            <p class="doc-name">{{ pendingDoc.name }}</p>
            <p class="doc-sub">{{ pendingDoc.ext.toUpperCase() }} · {{ formatSize(pendingDoc.size) }}</p>
            <p v-if="parsingDoc" class="doc-sub parsing">文档解析中，请稍候…</p>
          </div>
        </div>
        <button type="button" class="draft-remove" aria-label="移除附件" @click="clearPendingDoc">×</button>
      </div>
      <NInput
        v-model:value="input"
        type="textarea"
        :rows="3"
        placeholder="请输入内容"
        class="msg-input"
        @keyup.enter="send"
      />
      <div class="input-actions">
        <NIcon class="attach-icon" @click="pickFile">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M21.4 11.05l-9.19 9.19a6 6 0 0 1-8.49-8.49l9.19-9.19a4 4 0 0 1 5.66 5.66l-9.2 9.19a2 2 0 0 1-2.83-2.83l8.49-8.48" />
          </svg>
        </NIcon>
        <input ref="fileInput" type="file" accept=".txt,.pdf,.docx,.xlsx" hidden @change="onFileChange" />
        <NButton type="primary" class="send-btn" :loading="sending" :disabled="parsingDoc" @click="send">发送</NButton>
      </div>
    </footer>
  </aside>
</template>

<style scoped>
.assistant-panel {
  width: 360px;
  flex-shrink: 0;
  height: calc(100vh - 104px);
  display: flex;
  flex-direction: column;
  background: #fff;
  border: 1px solid #eef2f7;
  border-radius: 12px;
  overflow: hidden;
}

/* 头部 */
.panel-head {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 16px 18px 10px;
}
.head-icon {
  color: #7c3aed;
}
.head-title {
  font-size: 16px;
  font-weight: 600;
  color: #7c3aed;
}

/* 欢迎区 */
.welcome-row {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  padding: 4px 18px 14px;
}
.welcome-bubble {
  position: relative;
  flex: 1;
  background: #fff;
  border: 1px solid #eef2f7;
  border-radius: 12px;
  padding: 12px 14px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.06);
}
.welcome-bubble::after {
  content: '';
  position: absolute;
  right: -6px;
  top: 22px;
  border: 6px solid transparent;
  border-left-color: #eef2f7;
}
.welcome-main {
  margin: 0 0 4px;
  font-size: 14px;
  font-weight: 600;
  color: #2563eb;
}
.welcome-sub {
  margin: 0;
  font-size: 13px;
  color: #2563eb;
}
.welcome-avatar {
  width: 56px;
  height: 56px;
  border-radius: 50%;
  flex-shrink: 0;
  background: linear-gradient(135deg, #c4b5fd 0%, #7c3aed 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}
.welcome-avatar-text {
  font-size: 14px;
  font-weight: 600;
  color: #fff;
}

/* 消息流 */
.msg-list {
  flex: 1;
  overflow-y: auto;
  padding: 4px 18px 12px;
  display: flex;
  flex-direction: column;
  gap: 14px;
}
.msg-row {
  display: flex;
  gap: 10px;
  align-items: flex-start;
}
.msg-row.user {
  flex-direction: row-reverse;
}
.avatar {
  width: 34px;
  height: 34px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  flex-shrink: 0;
  background: #ede9fe;
  color: #7c3aed;
  font-weight: 600;
}
.bubble {
  max-width: 74%;
  padding: 10px 14px;
  border-radius: 12px;
  font-size: 13px;
  line-height: 1.6;
  color: #1f2937;
  background: #f3f4f6;
  white-space: pre-line;
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.bubble-text {
  white-space: pre-line;
}
.msg-row.user .bubble {
  background: #2563eb;
  color: #fff;
}

/* 文档卡片 */
.doc-card {
  display: flex;
  align-items: center;
  gap: 10px;
  width: 220px;
  padding: 10px 12px;
  border-radius: 10px;
  background: #fff;
  border: 1px solid #e5e7eb;
}
.doc-icon {
  width: 34px;
  height: 34px;
  border-radius: 8px;
  flex-shrink: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
  font-weight: 700;
  color: #fff;
  background: #3b82f6;
}
.doc-icon[data-ext='pdf'] { background: #ef4444; }
.doc-icon[data-ext='xlsx'], .doc-icon[data-ext='xls'] { background: #16a34a; }
.doc-icon[data-ext='txt'] { background: #64748b; }
.doc-meta {
  min-width: 0;
  display: flex;
  flex-direction: column;
  gap: 3px;
}
.doc-name {
  margin: 0;
  font-size: 12px;
  font-weight: 600;
  color: #1f2937;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.doc-sub {
  margin: 0;
  font-size: 11px;
  color: #64748b;
}
.doc-sub.parsing {
  color: #2563eb;
}

/* 待发送附件预览条 */
.draft-doc {
  display: flex;
  align-items: center;
  gap: 8px;
}
.draft-doc .doc-card {
  width: auto;
  flex: 1;
  background: #f8fafc;
}
.draft-remove {
  width: 24px;
  height: 24px;
  border: none;
  border-radius: 50%;
  background: #eef2f7;
  color: #64748b;
  font-size: 15px;
  line-height: 1;
  cursor: pointer;
  flex-shrink: 0;
}
.draft-remove:hover {
  background: #fee2e2;
  color: #dc2626;
}
.typing {
  align-self: flex-start;
}

/* 输入栏 */
.input-bar {
  padding: 12px 16px 14px;
  border-top: 1px solid #eef2f7;
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.msg-input :deep(.n-textarea) {
  background: #f8fafc;
}
.input-actions {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.attach-icon {
  font-size: 18px;
  color: #6b7280;
  cursor: pointer;
}
.attach-icon:hover {
  color: #2563eb;
}
.send-btn {
  background: linear-gradient(135deg, #7c3aed 0%, #a855f7 100%);
  border: none;
  border-radius: 999px;
  padding: 0 22px;
}
</style>
