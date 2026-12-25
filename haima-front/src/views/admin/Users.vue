<!-- 系统管理员 - 用户管理：对接后端 /api/admin/users，支持查询、新增、编辑、启停、删除 -->
<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { h } from 'vue'
import {
  NCard,
  NDataTable,
  NInput,
  NSelect,
  NButton,
  NTag,
  NSpace,
  NModal,
  NForm,
  NFormItem,
  useMessage,
} from 'naive-ui'
import { ROLE_TEXT } from '@/constants/project'
import {
  getAdminUsers,
  createAdminUser,
  updateAdminUser,
  deleteAdminUser,
  getAdminOrgs,
  type AdminUser,
  type AdminOrg,
} from '@/api/admin'

const message = useMessage()

const keyword = ref('')
const roleFilter = ref<string | null>(null)
const users = ref<AdminUser[]>([])
const orgs = ref<AdminOrg[]>([])
const loading = ref(false)

const roleOptions = Object.entries(ROLE_TEXT).map(([value, label]) => ({ label, value }))
const orgOptions = computed(() => orgs.value.map((o) => ({ label: o.orgName, value: o.orgCode })))

async function load() {
  loading.value = true
  try {
    users.value = await getAdminUsers({ keyword: keyword.value || undefined, roleCode: roleFilter.value || undefined })
  } catch (e) {
    console.error('[getAdminUsers]', e)
  } finally {
    loading.value = false
  }
}

async function loadOrgs() {
  try {
    orgs.value = await getAdminOrgs()
  } catch (e) {
    console.error('[getAdminOrgs]', e)
  }
}

onMounted(() => {
  load()
  loadOrgs()
})

const filtered = computed(() =>
  users.value.filter((u) => {
    const hitKeyword = !keyword.value || u.name?.includes(keyword.value) || u.username?.includes(keyword.value)
    const hitRole = !roleFilter.value || u.roleCode === roleFilter.value
    return hitKeyword && hitRole
  }),
)

// ===== 新增 / 编辑弹窗 =====
const showModal = ref(false)
const editingId = ref<string>('')
const form = ref({ username: '', name: '', orgCode: '', roleCode: 'BUILDER' })

function openCreate() {
  editingId.value = ''
  form.value = { username: '', name: '', orgCode: orgs.value[0]?.orgCode ?? '', roleCode: 'BUILDER' }
  showModal.value = true
}

function openEdit(row: AdminUser) {
  editingId.value = row.id
  form.value = { username: row.username, name: row.name, orgCode: row.orgCode, roleCode: row.roleCode }
  showModal.value = true
}

async function submit() {
  if (!form.value.username.trim()) {
    message.warning('请输入工号')
    return
  }
  const payload = {
    ...form.value,
    orgName: orgs.value.find((o) => o.orgCode === form.value.orgCode)?.orgName,
  }
  try {
    if (editingId.value) {
      await updateAdminUser(editingId.value, payload)
      message.success('用户已更新')
    } else {
      await createAdminUser(payload)
      message.success('用户已新增')
    }
    showModal.value = false
    load()
  } catch (e) {
    console.error('[saveAdminUser]', e)
  }
}

async function toggleStatus(row: AdminUser) {
  const next = row.status === 'ENABLED' ? 'DISABLED' : 'ENABLED'
  try {
    await updateAdminUser(row.id, { status: next })
    message.success(next === 'ENABLED' ? '已启用' : '已禁用')
    load()
  } catch (e) {
    console.error('[toggleUserStatus]', e)
  }
}

async function remove(row: AdminUser) {
  try {
    await deleteAdminUser(row.id)
    message.success('用户已删除')
    load()
  } catch (e) {
    console.error('[deleteAdminUser]', e)
  }
}

const columns = [
  { title: '工号', key: 'username', width: 110 },
  { title: '姓名', key: 'name', width: 100 },
  { title: '所属学院', key: 'orgName' },
  {
    title: '角色',
    key: 'roleCode',
    width: 120,
    render: (row: AdminUser) => h(NTag, { size: 'small', type: 'info' }, { default: () => row.roleName || ROLE_TEXT[row.roleCode] }),
  },
  {
    title: '状态',
    key: 'status',
    width: 100,
    render: (row: AdminUser) =>
      h(
        NTag,
        { size: 'small', type: row.status === 'ENABLED' ? 'success' : 'error' },
        { default: () => (row.status === 'ENABLED' ? '启用' : '禁用') },
      ),
  },
  { title: '创建时间', key: 'createdAt', width: 120 },
  {
    title: '操作',
    key: 'actions',
    width: 240,
    render: (row: AdminUser) =>
      h(NSpace, { size: 6 }, {
        default: () => [
          h(NButton, { size: 'small', text: true, type: 'primary', onClick: () => openEdit(row) }, { default: () => '编辑' }),
          h(
            NButton,
            {
              size: 'small',
              text: true,
              type: row.status === 'ENABLED' ? 'error' : 'success',
              onClick: () => toggleStatus(row),
            },
            { default: () => (row.status === 'ENABLED' ? '禁用' : '启用') },
          ),
          h(NButton, { size: 'small', text: true, type: 'error', onClick: () => remove(row) }, { default: () => '删除' }),
        ],
      }),
  },
]
</script>

<template>
  <NCard title="用户管理">
    <NSpace style="margin-bottom: 16px" align="center">
      <NInput v-model:value="keyword" placeholder="搜索工号 / 姓名" clearable style="width: 220px" @keyup.enter="load" />
      <NSelect v-model:value="roleFilter" :options="roleOptions" placeholder="角色" clearable style="width: 160px" @update:value="load" />
      <NButton type="primary" @click="openCreate">新增用户</NButton>
    </NSpace>
    <NDataTable :columns="columns" :data="filtered" :loading="loading" :row-key="(row: AdminUser) => row.id" />

    <NModal v-model:show="showModal" :title="editingId ? '编辑用户' : '新增用户'" preset="card" style="max-width: 480px">
      <NForm label-placement="left" :label-width="80">
        <NFormItem label="工号">
          <NInput v-model:value="form.username" placeholder="请输入工号" :disabled="!!editingId" />
        </NFormItem>
        <NFormItem label="姓名">
          <NInput v-model:value="form.name" placeholder="请输入姓名" />
        </NFormItem>
        <NFormItem label="所属学院">
          <NSelect v-model:value="form.orgCode" :options="orgOptions" placeholder="请选择学院" />
        </NFormItem>
        <NFormItem label="角色">
          <NSelect v-model:value="form.roleCode" :options="roleOptions" placeholder="请选择角色" />
        </NFormItem>
      </NForm>
      <NSpace justify="end">
        <NButton @click="showModal = false">取消</NButton>
        <NButton type="primary" @click="submit">保存</NButton>
      </NSpace>
    </NModal>
  </NCard>
</template>
