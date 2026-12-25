<!-- 系统管理员 - 学院（租户）管理：对接后端 /api/admin/orgs，查看与编辑学院信息 -->
<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { h } from 'vue'
import {
  NCard,
  NDataTable,
  NButton,
  NTag,
  NSpace,
  NModal,
  NForm,
  NFormItem,
  NInput,
  NInputNumber,
  useMessage,
} from 'naive-ui'
import { getAdminOrgs, updateAdminOrg, type AdminOrg } from '@/api/admin'

const message = useMessage()

const orgs = ref<AdminOrg[]>([])
const loading = ref(false)

async function load() {
  loading.value = true
  try {
    orgs.value = await getAdminOrgs()
  } catch (e) {
    console.error('[getAdminOrgs]', e)
  } finally {
    loading.value = false
  }
}

onMounted(load)

// ===== 编辑弹窗 =====
const showModal = ref(false)
const editingCode = ref('')
const form = ref({ orgName: '', contact: '', memberCount: 0, status: 'ENABLED' as 'ENABLED' | 'DISABLED' })

function openEdit(row: AdminOrg) {
  editingCode.value = row.orgCode
  form.value = { orgName: row.orgName, contact: row.contact, memberCount: row.memberCount ?? 0, status: row.status }
  showModal.value = true
}

async function submit() {
  if (!editingCode.value) return
  try {
    await updateAdminOrg(editingCode.value, form.value)
    message.success('学院信息已更新')
    showModal.value = false
    load()
  } catch (e) {
    console.error('[updateAdminOrg]', e)
  }
}

const columns = [
  { title: '学院编码', key: 'orgCode', width: 120 },
  { title: '学院名称', key: 'orgName' },
  { title: '联系人', key: 'contact', width: 120 },
  { title: '成员数', key: 'memberCount', width: 100 },
  {
    title: '状态',
    key: 'status',
    width: 100,
    render: (row: AdminOrg) =>
      h(
        NTag,
        { size: 'small', type: row.status === 'ENABLED' ? 'success' : 'error' },
        { default: () => (row.status === 'ENABLED' ? '启用' : '禁用') },
      ),
  },
  {
    title: '操作',
    key: 'actions',
    width: 120,
    render: (row: AdminOrg) =>
      h(NSpace, { size: 6 }, {
        default: () => [
          h(NButton, { size: 'small', text: true, type: 'primary', onClick: () => openEdit(row) }, { default: () => '编辑' }),
        ],
      }),
  },
]
</script>

<template>
  <NCard title="学院（租户）管理">
    <NDataTable :columns="columns" :data="orgs" :loading="loading" :row-key="(row: AdminOrg) => row.orgCode" />

    <NModal v-model:show="showModal" title="编辑学院" preset="card" style="max-width: 480px">
      <NForm label-placement="left" :label-width="80">
        <NFormItem label="学院名称">
          <NInput v-model:value="form.orgName" placeholder="请输入学院名称" />
        </NFormItem>
        <NFormItem label="联系人">
          <NInput v-model:value="form.contact" placeholder="请输入联系人" />
        </NFormItem>
        <NFormItem label="成员数">
          <NInputNumber v-model:value="form.memberCount" :min="0" />
        </NFormItem>
      </NForm>
      <NSpace justify="end">
        <NButton @click="showModal = false">取消</NButton>
        <NButton type="primary" @click="submit">保存</NButton>
      </NSpace>
    </NModal>
  </NCard>
</template>
