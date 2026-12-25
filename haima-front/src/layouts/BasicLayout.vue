<!-- src/layouts/BasicLayout.vue —— 第 2 课时 2.5：侧栏 + 顶栏 + 内容区 -->
<script setup lang="ts">
import { computed, h, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { NBreadcrumb, NBreadcrumbItem, NButton, NIcon, NSelect, useMessage, type MenuOption } from 'naive-ui'
import { useUserStore } from '@/stores/user'
import { buildMenuOptions } from '@/constants/menu'
import { ROLE_TEXT } from '@/constants/project'
import type { RoleCode } from '@/types'

const route = useRoute()
const router = useRouter()
const message = useMessage()
const user = useUserStore()

// 侧栏折叠态：默认展开，收起后只留图标轨道
const collapsed = ref(false)

/** 菜单图标：键为菜单 path，折叠后作为唯一可见标识 */
const ICON_PATHS: Record<string, string> = {
  '/dashboard': 'M4 4h7v7H4zM13 4h7v4h-7zM13 10h7v10h-7zM4 13h7v7H4z',
  '/resource': 'M3 7l9-4 9 4-9 4-9-4Zm0 0v10l9 4 9-4V7',
  '/project/mine': 'M4 21c0-4 4-6 8-6s8 2 8 6M12 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z',
  '/project/square': 'M4 4h16v16H4zM4 12h16M12 4v16',
  '/admin': 'M4 7h10M18 7h2M4 17h4M12 17h8M16 5v4M8 15v4',
  '/admin/users':
    'M4 21c0-3 2-5 5-5s5 2 5 5M9 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8ZM17 21c0-2.5-1-4-3-4.5M16 12a3 3 0 1 0 0-6',
  '/admin/roles': 'M12 3l8 3v6c0 5-3.5 8-8 9-4.5-1-8-4-8-9V6l8-3Z',
  '/admin/orgs': 'M4 21V6l8-3 8 3v15M4 21h16M9 9h.01M15 9h.01M9 13h.01M15 13h.01M10 21v-4h4v4',
  '/dict/list': 'M4 5a2 2 0 0 1 2-2h13v18H6a2 2 0 0 1-2-2V5ZM8 3v18',
}

function renderIcon(key: string) {
  const d = ICON_PATHS[key]
  if (!d) return undefined
  return () =>
    h(NIcon, null, {
      default: () =>
        h(
          'svg',
          {
            viewBox: '0 0 24 24',
            width: 16,
            height: 16,
            fill: 'none',
            stroke: 'currentColor',
            'stroke-width': 2,
            'stroke-linecap': 'round',
            'stroke-linejoin': 'round',
          },
          [h('path', { d })],
        ),
    })
}

/** 菜单项补齐图标（折叠态需要）；已有图标的不覆盖 */
function withIcons(options: MenuOption[]): MenuOption[] {
  return options.map((option) => ({
    ...option,
    icon: option.icon ?? renderIcon(String(option.key)),
    children: option.children ? withIcons(option.children) : undefined,
  }))
}

// 比手册多包一层 computed：手册写成 const，角色变了侧栏不会跟着变
const menuOptions = computed(() => withIcons(buildMenuOptions(user.menus)))
// 当前路由 = 高亮项。用 computed 跟随 route.path，前进/后退/redirect 都能正确高亮
const activeKey = computed(() => route.path)

// 面包屑：上级取自菜单分组，末级取自路由 meta.title
const crumbs = computed(() => {
  const path = route.path
  const title = (route.meta.title as string | undefined) ?? ''
  for (const group of user.menus) {
    if (group.path === path) return [group.title]
    const child = group.children?.find((item) => item.path === path)
    if (child) return title && title !== group.title ? [group.title, title] : [group.title, child.title]
  }
  return title ? [title] : []
})

const roleOptions = (Object.keys(ROLE_TEXT) as RoleCode[]).map((code) => ({
  label: ROLE_TEXT[code],
  value: code,
}))

function handleSelect(key: string) {
  router.push(key) // key 就是路由 path
}

function handleRoleChange(role: RoleCode) {
  // 身份不在站内切换：选择了其他角色时，退出当前登录态并回到登录界面重新进入
  if (role === user.role) return
  user.reset()
  message.success('已退出登录，请重新选择身份进入')
  router.replace('/login')
}

function handleLogout() {
  user.reset()
  message.success('已退出登录')
  router.replace('/login')
}
</script>

<template>
  <n-layout has-sider style="height: 100vh">
    <n-layout-sider
      bordered
      collapse-mode="width"
      :width="240"
      :collapsed-width="64"
      :collapsed="collapsed"
      :show-trigger="false"
      content-style="padding: 12px"
    >
      <div class="logo" :class="{ 'logo--collapsed': collapsed }">
        <span class="logo-mark">海</span>
        <span v-if="!collapsed" class="logo-text">海马智训管理端</span>
      </div>
      <n-menu
        :options="menuOptions"
        :value="activeKey"
        :collapsed="collapsed"
        :collapsed-width="64"
        :collapsed-icon-size="18"
        @update:value="handleSelect"
      />
    </n-layout-sider>

    <n-layout>
      <n-layout-header bordered class="header">
        <div class="header-left">
          <NButton
            quaternary
            size="small"
            class="collapse-btn"
            :title="collapsed ? '展开侧栏' : '收起侧栏'"
            :aria-label="collapsed ? '展开侧栏' : '收起侧栏'"
            @click="collapsed = !collapsed"
          >
            <NIcon size="18">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                <path v-if="collapsed" d="M4 6h16M4 12h16M4 18h16" />
                <path v-else d="M9 6h11M9 12h11M9 18h11M4 6v12" />
              </svg>
            </NIcon>
          </NButton>
          <NBreadcrumb class="crumb">
            <NBreadcrumbItem v-for="(item, index) in crumbs" :key="index">{{ item }}</NBreadcrumbItem>
          </NBreadcrumb>
        </div>

        <div class="header-right">
          <span class="user-name">{{ user.profile?.name || '未登录' }}</span>
          <NSelect
            :value="user.role"
            :options="roleOptions"
            size="small"
            style="width: 150px"
            @update:value="handleRoleChange"
          />
          <n-button quaternary size="small" @click="handleLogout">退出</n-button>
        </div>
      </n-layout-header>

      <n-layout-content content-style="padding: 24px; background: var(--bg-page)">
        <!-- 子页面出口：点菜单切换时，只有这里的内容变，侧栏顶栏不重建；限宽居中避免超宽屏散架 -->
        <div class="content-inner">
          <RouterView />
        </div>
      </n-layout-content>
    </n-layout>
  </n-layout>
</template>

<style scoped>
.logo {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 12px 16px;
  overflow: hidden;
  white-space: nowrap;
}
.logo--collapsed {
  justify-content: center;
  padding: 8px 0 16px;
}
.logo-mark {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 26px;
  height: 26px;
  flex-shrink: 0;
  border-radius: var(--radius-md);
  background: var(--brand-600);
  color: var(--text-inverse);
  font-size: var(--fs-body-sm);
  font-weight: var(--fw-semibold);
}
.logo-text {
  font-size: var(--fs-title);
  font-weight: var(--fw-semibold);
  color: var(--brand-600);
}

.header {
  height: var(--layout-header-height);
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 0 var(--sp-6);
}
.header-left {
  display: flex;
  align-items: center;
  gap: var(--sp-3);
  min-width: 0;
}
.collapse-btn {
  flex-shrink: 0;
}
.crumb {
  color: var(--layout-breadcrumb-color);
  font-size: var(--fs-body);
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.header-right {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-shrink: 0;
}
.user-name {
  font-size: var(--fs-body);
  color: var(--text-1);
}

.content-inner {
  max-width: var(--layout-content-max);
  margin: 0 auto;
}
</style>
