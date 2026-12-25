import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import { useUserStore } from '@/stores/user'

// 外层是 BasicLayout，业务页面全是它的 children——切换页面时侧栏顶栏不重建
const routes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'login',
    component: () => import('@/views/Login.vue'), // 登录页不带布局
  },
  {
    path: '/',
    component: () => import('@/layouts/BasicLayout.vue'),
    children: [
      { path: '', redirect: '/dashboard' },
      {
        path: 'dashboard',
        name: 'dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: { title: '首页看板', roles: ['BUILDER', 'MANAGER', 'ADMIN'] },
      },
      {
        // 项目广场：公开浏览，登录即可访问
        path: 'project/square',
        name: 'projectSquare',
        component: () => import('@/views/project/Square.vue'),
        meta: { title: '项目广场' },
      },
      {
        // 项目简介 / 详情展示页
        path: 'project/detail/:id',
        name: 'projectDetail',
        component: () => import('@/views/project/ProjectDetail.vue'),
        meta: { title: '项目详情' },
      },
      {
        // 个人项目（综合开发范围，本期占位列表）
        path: 'project/mine',
        name: 'projectMine',
        component: () => import('@/views/project/Mine.vue'),
        meta: { title: '个人项目', roles: ['BUILDER', 'MANAGER', 'ADMIN'] },
      },
      {
        // 待审核列表（仅院级管理者视角，从项目广场「项目审核」按钮进入）
        path: 'project/audit',
        name: 'projectAuditList',
        component: () => import('@/views/project/AuditList.vue'),
        meta: { title: '项目审核', roles: ['MANAGER'] },
      },
      {
        // 审核详情 + 审核操作 + 审核历史（仅院级管理者）
        path: 'project/audit/:id',
        name: 'projectAuditDetail',
        component: () => import('@/views/project/AuditDetail.vue'),
        meta: { title: '审核详情', roles: ['MANAGER'] },
      },
      {
        // 新建项目（三步曲为综合开发范围，本期保留雏形表单）
        path: 'project/create',
        name: 'projectCreate',
        component: () => import('@/views/project/create.vue'),
        meta: { title: '新建项目', roles: ['BUILDER', 'MANAGER', 'ADMIN'] },
      },
      {
        path: 'dict/list',
        name: 'dictList',
        component: () => import('@/views/dict/index.vue'),
        meta: { title: '字典管理', roles: ['ADMIN'] },
      },
      {
        // 用户管理（仅系统管理员）
        path: 'admin/users',
        name: 'adminUsers',
        component: () => import('@/views/admin/Users.vue'),
        meta: { title: '用户管理', roles: ['ADMIN'] },
      },
      {
        // 角色管理（仅系统管理员）
        path: 'admin/roles',
        name: 'adminRoles',
        component: () => import('@/views/admin/Roles.vue'),
        meta: { title: '角色管理', roles: ['ADMIN'] },
      },
      {
        // 学院（租户）管理（仅系统管理员）
        path: 'admin/orgs',
        name: 'adminOrgs',
        component: () => import('@/views/admin/Orgs.vue'),
        meta: { title: '学院管理', roles: ['ADMIN'] },
      },
    ],
  },
  {
    path: '/403',
    name: 'forbidden',
    component: () => import('@/views/Forbidden.vue'),
  },
  {
    // 兜底：地址写错时不要白屏
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard',
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

// 完整版守卫：先"有没有登录"，再"这个角色能不能进"
router.beforeEach((to) => {
  const user = useUserStore() // 必须写在守卫内部，顶层调用会报 no active Pinia

  if (to.path === '/login') return true
  if (to.path === '/403') return true

  // 第一道：没登录
  if (!user.token) {
    return { path: '/login', query: { redirect: to.fullPath } }
  }

  // 第二道：角色校验（没写 meta.roles 的页面 roles 是 undefined，直接放行）
  const roles = to.meta.roles as string[] | undefined
  if (roles && !roles.includes(user.role)) {
    return { path: '/403' }
  }

  return true
})

export default router
