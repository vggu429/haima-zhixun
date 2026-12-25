<!-- 系统管理员 - 角色管理：对接后端 /api/admin/roles，查看角色并配置关联菜单 -->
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
  NSelect,
  useMessage,
} from 'naive-ui'
import { getAdminRoles, updateAdminRoleMenus, type AdminRole } from '@/api/admin'

const message = useMessage()

const roles = ref<AdminRole[]>([])
const loading = ref(false)

const MENU_OPTIONS = [
  { label: '看板', value: '/dashboard' },
  { label: '项目广场', value: '/project/square' },
  { label: '项目审核', value: '/project/audit' },
  { label: '我的项目', value: '/project/mine' },
  { label: '新增项目', value: '/project/create' },
  { label: '用户管理', value: '/admin/users' },
  { label: '角色管理', value: '/admin/roles' },
  { label: '学院管理', value: '/admin/orgs' },
]

async function load() {
  loading.value = true
  try {
    roles.value = await getAdminRoles()
  } catch (e) {
    console.error('[getAdminRoles]', e)
  } finally {
    loading.value = false
  }
}

onMounted(load)

// ===== 权限配置弹窗 =====
const showModal = ref(false)
const current = ref<AdminRole | null>(null)
const selectedMenus = ref<string[]>([])

function openConfig(role: AdminRole) {
  current.value = role
  selectedMenus.value = [...(role.menus || [])]
  showModal.value = true
}

async function submit() {
  if (!current.value) return
  try {
    await updateAdminRoleMenus(current.value.roleCode, selectedMenus.value)
    message.success('权限已保存')
    showModal.value = false
    load()
  } catch (e) {
    console.error('[updateRoleMenus]', e)
  }
}

const columns = [
  { title: '角色码', key: 'roleCode', width: 130 },
  { title: '角色名称', key: 'roleName', width: 130 },
  { title: '职责描述', key: 'description' },
  {
    title: '关联菜单',
    key: 'menus',
    render: (row: AdminRole) =>
      h(NSpace, { size: 4 }, {
        default: () => (row.menus || []).map((m) => h(NTag, { key: m, size: 'small', bordered: false }, { default: () => m })),
      }),
  },
  {
    title: '类型',
    key: 'builtin',
    width: 90,
    render: (row: AdminRole) =>
      h(NTag, { size: 'small', type: row.builtin ? 'warning' : 'info' }, { default: () => (row.builtin ? '内置' : '自定义') }),
  },
  {
    title: '操作',
    key: 'actions',
    width: 160,
    render: (row: AdminRole) =>
      h(NSpace, { size: 6 }, {
        default: () => [
          h(NButton, { size: 'small', text: true, type: 'primary', onClick: () => openConfig(row) }, { default: () => '权限配置' }),
        ],
      }),
  },
]
</script>

<template>
  <NCard title="角色管理">
    <NDataTable :columns="columns" :data="roles" :loading="loading" :row-key="(row: AdminRole) => row.roleCode" />

    <NModal v-model:show="showModal" title="配置角色权限" preset="card" style="max-width: 520px">
      <p style="margin: 0 0 12px; color: #6b7280; font-size: 13px">
        角色「{{ current?.roleName }}」可访问的菜单：
      </p>
      <NSelect
        v-model:value="selectedMenus"
        multiple
        tag
        :options="MENU_OPTIONS"
        placeholder="选择关联菜单"
      />
      <NSpace style="margin-top: 16px" justify="end">
        <NButton @click="showModal = false">取消</NButton>
        <NButton type="primary" @click="submit">保存</NButton>
      </NSpace>
    </NModal>
  </NCard>
</template>
